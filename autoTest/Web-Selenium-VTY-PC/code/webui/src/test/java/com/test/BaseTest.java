package com.test;

import com.hand.base.DriverBase;
import com.hand.base.JedisBase;
import com.hand.utils.PropertyReader;
import com.test.commonObject.ElementObject;
import com.test.commonObject.TimeObject;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import redis.clients.jedis.Jedis;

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
    public WebDriver driver;
    public WebDriverWait wait;
    public static ElementObject elementPage = new ElementObject();
    public static TimeObject timePage = new TimeObject();
    // 需要用到redis则定义
    public static JedisBase jedisBase = new JedisBase();
    public Jedis jedis;


    @BeforeTest(alwaysRun = true)
    @Parameters({"propertiesUrl", "browseNumber"})
    public void setUp(@Optional("src/test/resources/config/config.properties") String propertiesUrl,
                      @Optional("1") int browseNumber){
        try {
            properties = PropertyReader.getProperties( propertiesUrl );   // 读取配置文件
            driverBase.randomOpenBrowse( browseNumber );
            // 需要用到redis时调用
            jedisBase.getJedisPool();
            jedisBase.setJedisThread();
//            System.out.print( "threadId:" + Thread.currentThread().getId() + "\n");
//            System.out.print( "threadName:" + Thread.currentThread().getName() + "\n");
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @BeforeClass(alwaysRun = true)
    public void beforeClassInit() throws Exception{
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
