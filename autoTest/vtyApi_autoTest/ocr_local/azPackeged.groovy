// 全局变量
def APK_NAME = ''
def BRANCH = ''
def REPO_URL = ''
def BUILD_CONFIG = [:]

pipeline {
    agent any

    environment {
        S3_BUCKET_NAME = "superandriod.vtydgp.com"
        AWS_REGION = "ap-east-1"
        LARK_WEBHOOK_URL = "https://open.larksuite.com/open-apis/bot/v2/hook/2c1d0fd5-b3d8-4cb6-a3f1-54fdb7b956e4"
    }

    tools {
        gradle 'GRADLE_HOME'
        jdk 'JDK_17'
    }

    parameters {
        choice(
            name: 'BRANCH',
            choices: ['dev-ch', 'dev-vnm', 'test-pt8'],
            description: '选择要构建的分支'
        )
    }

    triggers {
        cron('0,5 9,12,15,18 * * *')  // 仅在 9:00,9:05,12:00,12:05,15:00,15:05,18:00,18:05 触发
    }

    stages {
        stage('验证触发时间') {
            steps {
                script {
                    def currentHour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
                    def currentMinute = Calendar.getInstance().get(Calendar.MINUTE)
                    def isManual = currentBuild.getBuildCauses().any { it.toString().contains('UserIdCause') }

                    // 手动触发时跳过时间验证
                    if (isManual) {
                        BRANCH = params.BRANCH
                        echo "🔧 手动触发，构建分支: ${BRANCH}"
                    } 
                    // 定时触发时检查时间是否匹配
                    else {
                        def allowedHours = [9, 12, 15, 18]
                        def allowedMinutes = [0, 5]

                        if (!(allowedHours.contains(currentHour) && allowedMinutes.contains(currentMinute))) {
                            currentBuild.result = 'NOT_BUILT'
                            error("⏸️ 非预设触发时间（${currentHour}:${currentMinute}），跳过构建")
                        }

                        // 分配分支（00分 -> dev-ch，05分 -> dev-vnm）
                        BRANCH = (currentMinute == 0) ? 'dev-ch' : 'dev-vnm'
                        echo "⏰ 定时触发，构建分支: ${BRANCH}"
                    }

                    // 初始化仓库和构建配置
                    REPO_URL = getRepoUrlByBranch(BRANCH)
                    BUILD_CONFIG = getBuildConfigByBranch(BRANCH)
                    APK_NAME = BUILD_CONFIG.outputName

                    echo "📦 仓库: ${REPO_URL}"
                    echo "🔧 构建配置: ${BUILD_CONFIG}"
                }
            }
        }

        stage('拉取代码') {
            steps {
                script {
                    checkout([
                        $class: 'GitSCM',
                        branches: [[name: "${BRANCH}"]],
                        extensions: [[
                            $class: 'CloneOption',
                            timeout: 30,
                            depth: 1,
                            noTags: true
                        ]],
                        userRemoteConfigs: [[
                            credentialsId: 'GITLAB_USER',
                            url: REPO_URL
                        ]]
                    ])
                }
            }
        }


        stage('代码gradle代码质量检测构建') {
            steps {
                // 执行 Gradle 构建、测试并生成 Jacoco 报告
                dir('.') {
                sh 'pwd && ls -l'
                sh 'chmod +x gradlew'
                sh './gradlew clean testDebugUnitTest jacocoTestReport compileCNDebugJavaWithJavac'
                sh 'ls -R app/build/intermediates/javac/CNDebug'
                }
            }
            }
        
        stage('SonarQube 代码扫描') {
            steps {
                script {
                def scannerHome = tool 'myscanner' // 在 “Global Tool Configuration” 中定义的工具名
                withSonarQubeEnv('SonarQubeservers') {
                    sh """
                    ${scannerHome}/bin/sonar-scanner \
                        -Dsonar.projectKey=${JOB_NAME}-${BRANCH}-${BUILD_CONFIG.sonarTestName} \
                        -Dsonar.projectName=${JOB_NAME}-${BRANCH}-${BUILD_CONFIG.sonarTestName} \
                        -Dsonar.host.url=https://sonarqube.da999.cc/sonarqube \
                        -Dsonar.login=sqa_b81d0d6696511f6affc9a2c8f3bf260a40107b85 \
                        -Dsonar.sources=app/src/main,app/src/CN,app/src/VN \
                        -Dsonar.tests=app/src/test,app/src/androidTest \
                        -Dsonar.java.binaries=${BUILD_CONFIG.sonarBinaries} \
                        -Dsonar.java.coveragePlugin=jacoco \
                        -Dsonar.coverage.jacoco.xmlReportPaths=app/build/reports/jacoco/testDebugUnitTest/jacocoTestReport.xml \
                        -Dsonar.language=java,kt \
                        -Dsonar.sourceEncoding=UTF-8
                    """
                }
                }
            }
            }

        // stage('质量门检查') {
        //     steps {
        //         timeout(time: 1, unit: 'HOURS') {
        //         waitForQualityGate abortPipeline: true
        //         }
        //     }
        //     }


        stage('构建并签名 APK') {
            steps {
                script {
                    try {
                        sh "gradle ${BUILD_CONFIG.assembleCmd}"
                        sh "mkdir -p build"
                        sh "/opt/android-sdk/build-tools/34.0.0/apksigner sign --ks vsports.jks --ks-pass pass:vsports --key-pass pass:vsports --out build/${APK_NAME} ${BUILD_CONFIG.apkPath}"

                        sh """
                            aws s3 cp build/${APK_NAME} \
                            s3://${S3_BUCKET_NAME}/${APK_NAME} \
                            --region ${AWS_REGION}
                        """
                    } catch (Exception e) {
                        currentBuild.result = 'FAILURE'
                        error "❌ 构建失败: ${e.getMessage()}"
                    }
                }
            }
        }
    }

    post {
        always {
            script {
                if (currentBuild.result == 'NOT_BUILT') {
                    echo "🔄 构建已跳过（非触发时间）"
                    return
                }

                def commitId = sh(script: 'git rev-parse --short HEAD', returnStdout: true).trim()
                def s3BaseUrl = "https://s3.${AWS_REGION}.amazonaws.com/${S3_BUCKET_NAME}"
                def buildResult = currentBuild.result ?: 'SUCCESS'
                def apkUrl = "${s3BaseUrl}/${APK_NAME}"

                def messageText = buildResult == 'SUCCESS' ?
                    "✅ Android构建成功！\n分支: ${BRANCH}\n提交ID: ${commitId}\n下载地址：${apkUrl}\n<at user_id=\"all\">所有人</at>" :
                    "❌ Android构建失败！\n分支: ${BRANCH}\n提交ID: ${commitId}\n状态: ${buildResult}\n<at user_id=\"all\">所有人</at>"

                sendLarkNotification(messageText)
            }
        }
    }
}

// 辅助方法：发送飞书通知
def sendLarkNotification(String messageText) {
    def messageContent = [
        msg_type: "text",
        content: [ text: messageText ]
    ]
    sh """
        curl -X POST -H 'Content-Type: application/json' \
        -d '${groovy.json.JsonOutput.toJson(messageContent)}' \
        ${LARK_WEBHOOK_URL}
    """
}

// 辅助方法：根据分支获取仓库URL
def getRepoUrlByBranch(branch) {
    switch(branch) {
        case 'dev-ch':
            return 'http://gitlab.da999.cc/android/sports.git'
        case 'dev-vnm':
            return 'http://gitlab.da999.cc/android/sportsvn.git'
        case 'test-pt8':
            return 'http://gitlab.da999.cc/android/sportspt.git'
        default:
            error "未知分支: ${branch}"
    }
}

// 辅助方法：根据分支获取构建配置
def getBuildConfigByBranch(branch) {
    switch(branch) {
        case 'dev-ch':
            return [
                assembleCmd: 'assembleCNRelease',
                sonarTestName: 'TestCNNativeApp',
                sonarBinaries: 'app/build/intermediates/javac/CNDebug/classes',
                apkPath: 'app/build/outputs/apk/CN/release/app-CN-release.apk',
                outputName: 'testcn.apk'
            ]
        case 'dev-vnm':
            return [
                assembleCmd: 'assembleVNRelease',
                sonarTestName: 'TestVNMNativeApp',
                sonarBinaries: 'app/build/intermediates/javac/VNDebug/classes',
                apkPath: 'app/build/outputs/apk/VN/release/app-VN-release.apk',
                outputName: 'testvnm.apk'
            ]
        case 'test-pt8':
            return [
                assembleCmd: 'assembleVNRelease',
                apkPath: 'app/build/outputs/apk/VN/release/app-VN-release.apk',
                outputName: 'testpt8.apk'
            ]
        default:
            error "未知分支: ${branch}"
    }
}