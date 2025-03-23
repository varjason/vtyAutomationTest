# V体育会员 资金调整充值到会员账号

##* 1，使用的技术介绍
####jmeter工具脚本执行，实现V体育会员-资金调整充值自动余额到会员账号
     
##* 2，主要功能
####2.1	 Jmeter_accontBalanceModify/script/Jmeter_accountBalance_add_TEST.jmx 实现测试环境test-cn V体育会员-资金调整充值自动到会员账号
####2.2  Jmeter_accontBalanceModify/script/Jmeter_accountBalance_add_UAT.jmx 实现测试环境uat-cn V体育会员-资金调整充值自动到会员账号
		 
##* 3，配置信息
####3.1	Jmeter_accontBalanceModify/data/account_id.txt 为要充值的 V体育会员账号id
####3.2	Jmeter_accontBalanceModify/data/request_common_test.txt 为测试环境test-cn环境域名信息
####3.3	Jmeter_accontBalanceModify/data/request_common_uatt.txt 为测试环境uat-cn环境域名信息
####3.4	因为暂未实现admin后台登录uuid & code的一一对应自动化登录，故Jmeter_accountBalance_add_TEST.jmx脚本中全局变量中，需动态修改access_token使用脚本， access_token == 资金调整发起账号1的登录token，access_token1 == 资金调整一审账号的登录token，access_token2 == 资金调整二审账号的登录token

##* 4，jmeter命令行执行方法：
####4.1 jmeter -n -t script/Jmeter_Balance_inoutApis_TEST.jmx -JthreadNum=10  -JloopNum=1   -l  result/$script-$threadNum-$count-$DATE.jtl  -e  -o $script-$threadNum-$count-${DATE}/
sh test.sh Jmeter_Balance_inoutApis_TEST  1   10   1

##* 5，future feature version：
####5.1 后期再酌情实现admin后台登录uuid & code的一一对应自动化登录，以便完整实现自动化资金调整功能
####5.2 后期再酌情集成脚本至Jenkins并实现参数化测试账号的对应自动化会员资金调整功能

