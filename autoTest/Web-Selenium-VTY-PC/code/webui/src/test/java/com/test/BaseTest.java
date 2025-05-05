package com.test;

import com.vtyTest.base.DriverBase;
import com.vty.base.JedisBase;
import com.vty.utils.PropertyReader;
import com.test.commonObject.ElementObject;
import com.test.commonObject.TimeObject;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import redis.clients.jedis.Jedis;

import java.net.URL;
import java.util.Properties;

/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//5 16:32
 **/
@Slf4j
public class BaseTest{
    public static Properties properties;
    public static DriverBase driverBase = new DriverBase();
    public static WebDriver driver;
    public WebDriverWait wait;
    public static ElementObject elementPage = new ElementObject();
    public static TimeObject timePage = new TimeObject();
    // 需要用到redis则定义
    public static JedisBase jedisBase = new JedisBase();
    public Jedis jedis;
    public void SliderCaptcha() throws Exception {
        log.info("slidercaptcha處理已完成");
    }

    @BeforeTest(alwaysRun = true)
    @Parameters({"propertiesUrl", "browseNumber"})
    public void setUp(@Optional("src/test/resources/config/config-test.properties") String propertiesUrl,
                      @Optional("1") int browseNumber, Object WebDriverManager){
        try {

            properties = PropertyReader.getProperties( propertiesUrl );   // 读取配置文件
            driverBase.randomOpenBrowse( browseNumber, WebDriverManager);
            // 需要用到redis时调用
            jedisBase.getJedisPool();
            jedisBase.setJedisThread();
            System.out.print( "threadId:" + Thread.currentThread().getId() + "\n");
            System.out.print( "threadName:" + Thread.currentThread().getName() + "\n");
        }catch (Exception e){
            e.printStackTrace();
        }
    }

//    @BeforeClass(alwaysRun = true)
//    public  void SeleniumTest (String[] args) throws Exception {
//        DesiredCapabilities capabilities = DesiredCapabilities.chrome();
//        WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capabilities);
////        WebDriver driver = new RemoteWebDriver(new URL("http://47.239.197.4:4444/wd/hub"), capabilities);
//        driver.get("https://www.baidu.com");
//        System.out.println("Title: " + driver.getTitle());
//        driver.quit();
//    }

    public void beforeClassInit() throws Exception{
        // 设置远程节点的 URL
        URL gridUrl  = new URL("http://localhost:4444/wd/hub");
//        URL gridUrl  = new URL("http://47.239.197.4:4444/wd/hub");

        // 设置浏览器的 DesiredCapabilities
        DesiredCapabilities capabilities = new DesiredCapabilities();
//        capabilities.setBrowserName("chrome");
        capabilities.setPlatform(Platform.LINUX);
//        capabilities.setPlatform(org.openqa.selenium.Platform.WINDOWS);

        // 初始化 RemoteWebDriver
        new RemoteWebDriver(gridUrl , capabilities);
        WebDriver driver;

        driver = driverBase.getDriver();
        timePage.setTimeouts( driver );
        wait = timePage.getWait();
        // 需要用到redis时调用
        jedis = jedisBase.getJedis();
    }

    @AfterTest(alwaysRun = true)
    public void stop(){
        driverBase.stopDriver();
        timePage.releaseWait();
        // 需要用到redis时调用
        jedisBase.returnJedis();
    }
}
