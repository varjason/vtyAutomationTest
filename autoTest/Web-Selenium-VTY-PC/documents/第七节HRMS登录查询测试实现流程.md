&emsp;&emsp;HRMS查询case主要实现了在HRMS网页版上的信息查询菜单下的员工查询菜单下，根据配置的员工姓名参数，找到指定配置的的员工姓名及工号的记录，并将该条记录标红。具体登录查询测试实现的流程如下：
1. 在BaseTest做初始化以及或后续处理工作。测试开始前读取配置文件，获取driver,jedis等对象，测试结束后释放资源，关闭driver,返回jedis对象等。
2. 将登录和查询所需要的配置写入到src/test/resources/config/config.properties文件中，比如用户名，密码，访问路径等。
3. 分别定义登录和查询的元素定位类  
   登录元素定位类在src/test/java/com/test/pageObject/HrmsLoginPageObject.java文件下。  
   查询元素定位类在src/test/java/com/test/pageObject/HrmsQueryPageObject.java文件下。
4. 封装通用的登录方法  
   具体代码可参考test/java/com/test/commonObject/LoginObject.java文件，主要包括openLoginPage()访问登录页面，login()进行登录，validLogin()校验登录。
5. 分别定义登录和查询的PageObject类  
   登录PageObject类中定义了登录所需的变量和方法，在src/test/java/com/test/pageObject/HrmsLoginPageObject.java文件中，该类继承了通用的登录类LoginObject。
   查询PageObject类中定义了查询所需的变量和方法，在src/test/java/com/test/pageObject/HrmsQueryPageObject.java文件中。
6. 编写登录和查询测试Case  
   登录测试case继承了HrmsLoginPageObject类，在src/test/java/com/test/testCases/HrmsLoginTest.java文件中。  
   查询测试case继承了HrmsQueryPageObject类，在src/test/java/com/test/testCases/HrmsQueryTest.java文件中。  
   分别调用了各自继承类中的变量和方法，可清楚的看到实现逻辑，代码简短清晰。  
7. testng执行测试用例  
   7.1 可实现多线程，为了便于多线程测试，在testCases文件下创建了一个访问百度的测试case,BaiduTest。HRMS登录和查询在<test name="HrmsTest">中，访问百度在<test name="baiduTest">中。  
   7.2 查询case依赖于登录，因此在testng中定义了依赖关系。  
   7.3 配置监听，包括日志监听以及生成html测试报告  
   7.4 具体的testng.xml文件内容如下：  
    ```
    <?xml version="1.0" encoding="UTF-8"?>
    <!DOCTYPE suite SYSTEM "http://testng.org/testng-1.0.dtd">
    <suite name="All Test Suite"  parallel="tests" thread-count="2" >
        <parameter name="propertiesUrl" value="src/test/resources/config/config.properties"/>
        <test verbose="10" preserve-order="true" name="HrmsTest">
            <parameter name="browseNumber" value="1"/>
            <parameter name="testName" value="HrmsQueryTest"/>
            <groups>
                <dependencies>
                    <group name="hrmsQuery" depends-on="hrmsLogin"/>
                </dependencies>
            </groups>
            <classes>
                <class name="com.test.testCases.HrmsLoginTest"/>
                <class name="com.test.testCases.HrmsQueryTest"/>
            </classes>
        </test>
        <test verbose="10" preserve-order="true" name=" baiduTest">
            <parameter name="browseNumber" value="2"/>
            <groups>
                <run>
                    <include name="baiduTest"/>
                </run>
            </groups>
            <classes>
                <class name="com.test.testCases.BaiduTest"/>
            </classes>
        </test>
        <listeners>
            <listener class-name="com.test.testListener.TestLogListener"/>
            <listener class-name="com.test.testListener.TestReportListener"/>
        </listeners>
    </suite>
    ```
<div style="width:300px;heidht:300px;float:right;color:#ADADAD;margin-left:65%;">
    <p>作者：卢玲</p>
    <p>邮箱：kingsvey@kunpeng.family</p>
    <p>日期：2025/04//26</p>
</div>    
       