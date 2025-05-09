#!/usr/bin/env bash

# 参数 1 脚本名
script=$1
# 参数 2 并发数
threadNum=$2
# 参数 3 次数
count=$3
########################################
# jmeter_test_home=D:\workspace\B Sport\V Sprot\project\vtytest\Loadtest_Redis2in1
jmeter_test_home=/home/ecs-user/workspace/vtyLoadTest_autoTest/Loadtest_Redis2in1
jmeter_home=/usr/local/apache-jmeter-5.6.3/bin/

DATE=`date +%F | sed 's/-//g'``date +%T | sed 's/://g'` 
DATE_DAY=$(date +%Y%m%d)
echo "当前日期（YYMMDD 格式）为：$DATE_DAY":contentReference[oaicite:6]{index=6}

script_name=.jmx
JVM_ARGS="-Xms1G -Xmx2G" $jmeter_home/jmeter -JthreadNum=$threadNum -JloopNum=$count  -n -t $jmeter_test_home/script/${script}.jmx -l $jmeter_test_home/result/$script-$threadNum-$count-$DATE.jtl   -e -o  $jmeter_test_home/result/$script-$threadNum-$count-$DATE

cd /$jmeter_test_home/result
ls -l
zip -r -q -o $script-$threadNum-$count-${DATE}.zip $script-$threadNum-$count-${DATE}/

cp -r $script-$threadNum-$count-${DATE} $script-$threadNum-$count-${DATE_DAY}
