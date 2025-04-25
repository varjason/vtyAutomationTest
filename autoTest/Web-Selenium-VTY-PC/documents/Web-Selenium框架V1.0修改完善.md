+ 新增通用方法   
  详情请参考：[第五节常用方法封装](https://note.youdao.com/ynoteshare1/index.html?id=a54b134acc04a818412adfd22be407e6&type=note)
+ 显示等待超时时间设置有问题，需调整为合适的时间  
    + 解决：修改commonObject/TimeObject类下setWait方法，将超时时间由BASE.EIGHT_THOUSANG改为BASE.EIGHT，否则等待的就是8000s,而不是8s。详情如下图：
![](https://note.youdao.com/yws/public/resource/2282fde1188ef7084bf41543ca8a2bd4/xmlnote/0AF3CCB6343D4D349DC573BC151E04D4/7758)
+ 目前报告只会通过，不会体现失败，成功失败的校验逻辑待优化  
   + 解决：在测试方法上写上throws Exception抛出异常，而不用try..catch捕捉异常。用try...catch，即便有异常，也会通过。在非测试方法上尽量不要写异常处理，放到测试方法中写。  
+ maven执行须修改编码为GBK才能不乱码，testng执行须修改编码为UTF-8才能不乱码 
   + 解决：指定maven plugin编码方式：  
     ```<argLine>-Dfile.encoding=UTF-8</argLine>```
   ![maven执行报告乱码问题解决图](https://note.youdao.com/yws/public/resource/2282fde1188ef7084bf41543ca8a2bd4/xmlnote/18A5DE72D71040F6A506644D746EBB2F/7662)  
   [参考链接](https://blog.csdn.net/iteye_14605/article/details/82484778)
+ 浏览器版本与driver不匹配时建议优化增加对应日志打印 
   + 解决：在DriverBase类下的randomOpenBrowse方法中，当浏览器启动报异常时，添加driver相关日志打印，如下图：
   ![浏览器启动异常时日志输出图](https://note.youdao.com/yws/public/resource/2282fde1188ef7084bf41543ca8a2bd4/xmlnote/DCDB360E36A64F3BB856BE9DA699F805/7688)
+ 测试报告开始时间格式需调整，报告上的table下的日志和结果列位置互换  
   + 解决：修改TestReportListener类下的outputResult方法，将开始时间格式改为yyyy-MM-dd HH:mm:ss:SSS;
   调整report/template.html table显示样式
