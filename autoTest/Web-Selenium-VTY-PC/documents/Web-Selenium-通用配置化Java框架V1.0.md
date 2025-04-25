+ **总体介绍**  
 &emsp;&emsp;1.0版本主要从slf4j+log4j2日志配置、java结合testng多线程实现、随机打开四大浏览器、redjs数据存取、常用方法封装、监听配置、HRMS登录查询测试实现流程七大部分着手。采用PageObject的设计模式，搭建一个符合项目需要且合理的基于java selenium的自动化测试框架。以HRMS上的登录查询作为测试，资历尚浅，如有纰漏还望各位及时指出，不吝赐教。后续有更多发现会及时补充完善，更新版本。
+ **PageObject设计模式介绍**  
    + PageObject设计模式：将某个页面元素属性及操作方法封装在一个类中，把页面作为对象，在使用中传递页面对象，来使用页面对象中相应的成员或方法。
    + 优点：页面分层，代码复用性高。测试页面与测试代码分离，当页面元素变化时，只需修改对应页面封装的方法，无需修改测试代码，降低因页面变化带来的维护成本。
+ **目录介绍**   
  ![总体目录图1-1](https://note.youdao.com/yws/public/resource/44404251232cfcc86e1386eac63dcba8/xmlnote/F7DD33C82B4149F0B8351D053E7ADCFA/5352)
  + logs：日志文件
  + src.main
    + java.com.hand：
        + base：通用类
            + DriverBase.java： 随机打开四大浏览、获取浏览器driver等WebDriver相关操作
            + JedisBase.java： 连接redis、获取jedis对象等jedis相关操作
        + constant：通用静态变量
            + BaseConstant：存放字符编码、webdriver、时间等相关静态变量 
        + utils: 常用方法
            + PropertyReader.java：读取配置文件
            + ScreenShot.java： 屏幕截图
            + ThreadLocalUtil： 保存、获取当前线程变量等线程相关操作
    + resource：
        + log4j2.xml：日志配置文件
   + src.test
        + java.com.test: 
            + commonObject：公共类
                + ElementObject：页面元素常用方法封装
                + LoginObject：通用登录方法封装 
                + TimeObject：处理WebDriverWait及超时设置等时间相关方法封装
            + pageLocator：存放页面对象元素定位的静态变量
                + HrmsLoginLocator：  定义hrms登录所需页面元素定位的静态变量
                + HrmsQueryLocator：定义hrms员工信息查询所需页面元素定位的静态变量
            + pageObject： 被测页面对象（pageObject设计模式的核心）
                + HrmsLoginPageObject： hrms登录页面对象，包括登录所需的元素变量及操作方法
                + HrmsQueryPageObject：hrms查询页面对象，包括查询所需的元素变量及操作方
            + testCases：测试用例
            + testListener：测试监听
                + TestListener.java： 继承日志监听器TestListenerAdapter，将监听结果写入到日志
                + TestReportListener.java： 继承IReporter，将监听结果以html格式的测试报告形式展示
            + BaseTest.java： 测试用例基类，测试用例执行前置及后续处理
        + resources:
            + config：存放通用配置文件
                + config.properties：通用配置文件
            + drivers：存放浏览器驱动
                + chromedriver.exe：谷歌浏览器驱动
                + geckodriver.exe： 火狐浏览器驱动
                + IEDriverServer.exe：IE浏览器驱动
                + MicrosoftWebDriver.exe：Edge浏览器驱动
            + report: 存放测试报告html模板文件
                + template.html：测试报告html模板
 + **七大主体**
    + [第一节slf4j+log4j2日志配置](http://note.youdao.com/noteshare?id=252e136566534683961f38597b5b2dc2&sub=9349B948E4C8463BB59D566C926BDECC)
    + [第二节ThreadLocal结合testng多线程实现](http://note.youdao.com/noteshare?id=97fa37a7cd70cdb568a78ae7f6f14964&sub=998881C542DF4905B07A28E326AC0DD0)
    + [第三节随机打开四大浏览器](http://note.youdao.com/noteshare?id=e6eb8391864f45f669cdb4619873f172&sub=D5F8FA5333D040B29226DC6ADDAB4F9D)
    + [第四节redis数据存取](http://note.youdao.com/noteshare?id=135ede6af056e85d5f7c611662676b93&sub=3E24EB712A8441B2AA6DAB86A0766801)
    + [第五节常用方法封装](http://note.youdao.com/noteshare?id=a54b134acc04a818412adfd22be407e6&sub=D02FA9E118E94C7C8AAB0979391363A1)
    + [第六节监听配置](http://note.youdao.com/noteshare?id=2b8f23ab3372c2dc6d993652fca2940c&sub=74EECF62A02D4A4F8AFE00EFD11D1532)
    + [第七节HRMS登录查询测试实现流程](https://note.youdao.com/ynoteshare1/index.html?id=6d1aa01ec228a895ef8980a1a9064136&type=note)
 + **整体代码**  
   + [Web-Selenium1.0框架代码](http://note.youdao.com/noteshare?id=5576cc0728131acdb76ab37d2a965e4b)
<div style="width:300px;heidht:300px;float:right;color:#ADADAD;margin-left:65%;">
    <p>作者：卢玲</p>
    <p>邮箱：kingsvey@kunpeng.family</p>
    <p>日期：2025/04//25</p>
</div>
