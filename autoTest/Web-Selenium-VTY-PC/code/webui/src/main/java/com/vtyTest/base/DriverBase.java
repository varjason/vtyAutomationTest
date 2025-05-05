package com.vtyTest.base;
import java.io.*;

import bsh.EvalError;
import com.vty.constant.BaseConstant;
import com.vty.utils.PropertyReader;
import com.vty.utils.ThreadLocalUtil;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

import io.github.bonigarcia.wdm.WebDriverManager;


/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/4//24 15:42
 **/


@Slf4j
public class DriverBase {
    // webdriver相关变量
    private WebDriver driver;
    private String browseName;
    private String chromeDriverPath;
    private String firefoxDriverPath;
    private String ieDriverPath;
    private String edgeDriverPath;
    private String chromeDriverKey = "driver.chromeDriver";
    private String firefoxDriverKey = "driver.firefoxDriver";
    private String ieDriverKey = "driver.ieDriver";
    private String edgeDriverKey = "driver.edgeDriver";
    private static ThreadLocalUtil<WebDriver> driverThreadLocalUtil = new ThreadLocalUtil<WebDriver>();
    private static ThreadLocalUtil<String> browseNameThreadLocalUtil = new ThreadLocalUtil<String>();
    private static ThreadLocalUtil<String> browsePlatformNameThreadLocalUtil = new ThreadLocalUtil<String>();
    private static ThreadLocalUtil<String> browseVersionThreadLocalUtil = new ThreadLocalUtil<String>();
    private static ThreadLocalUtil<String> browseSizeThreadLocalUtil = new ThreadLocalUtil<String>();
    private static ThreadLocalUtil<String> browseInfobarsThreadLocalUtil = new ThreadLocalUtil<String>();

    private static ThreadLocal<WebDriver> threadDriver = new ThreadLocal<WebDriver>();
    private static ThreadLocal<String> threadBrowseName = new ThreadLocal<String>();
    private static ThreadLocal<String> threadPlatformName = new ThreadLocal<String>();
    private static ThreadLocal<String> threadBrowseVersion = new ThreadLocal<String>();
    private static ThreadLocal<String> addArguments = new ThreadLocal<String>();
    private EvalError e;

    // 根据读取的配置文件，给变量赋值
    public void setValue() throws IOException {
        this.chromeDriverPath = PropertyReader.getValue(chromeDriverKey);
        this.firefoxDriverPath = PropertyReader.getValue(firefoxDriverKey);
        this.ieDriverPath = PropertyReader.getValue(ieDriverKey);
        this.edgeDriverPath = PropertyReader.getValue(edgeDriverKey);
    }

    //随机启动四种浏览器
    public void randomOpenBrowse(int browseNumber, Object webDriverManager) throws IOException {
        setValue();
        // 驱动路径前缀
        String driverBasePath = this.getClass().getResource("/").getPath();
        // 处理Windows路径问题（兼容Jenkins等环境）
        if (driverBasePath.startsWith("/") && System.getProperty("os.name").contains("LINUX")) {
            driverBasePath = driverBasePath.substring(1);
        }
        ArrayList<Integer> number = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4));
        if (!number.contains(browseNumber)) {
            Random random = new Random();
            browseNumber = random.nextInt(4) + 1;
        }
        try {

            switch (browseNumber) {
                case 1:   //谷歌
                    // 设置 Chrome 选项
                    WebDriverManager.chromedriver().setup();
                    System.setProperty(BaseConstant.CHROME_DRIVER_NAME, driverBasePath + chromeDriverPath);
                    driverThreadLocalUtil.setThreadValue(threadDriver, new ChromeDriver());
                    browseNameThreadLocalUtil.setThreadValue(threadBrowseName, "谷歌");
                    browseVersionThreadLocalUtil.setThreadValue(threadBrowseVersion, "latest");
                    browsePlatformNameThreadLocalUtil.setThreadValue(threadPlatformName, "LINUX");

                    // 其他可选配置
                    browseSizeThreadLocalUtil.setThreadValue(addArguments, "--start-maximized");
                    browseInfobarsThreadLocalUtil.setThreadValue(addArguments, "--disable-infobars");

                    log.info("成功启动谷歌浏览器");
                    if (e.getMessage().contains("Timed out waiting for driver server to start")) {
                        System.err.println("驱动启动超时，请检查：");
                        System.err.println("1. chromedriver是否在PATH中");
                        System.err.println("2. 端口是否被占用");
                        System.err.println("3. 浏览器版本是否匹配");
                    }
                    log.info("谷歌浏览器启动失败，请确认chromedriver是否存在且与谷歌浏览器版本是否匹配");
                    break;
                case 2: //火狐
                    WebDriverManager.firefoxdriver().setup();
                    System.setProperty(BaseConstant.FIREFOX_DRIVER_NAME, driverBasePath + firefoxDriverPath);
                    driverThreadLocalUtil.setThreadValue(threadDriver, new FirefoxDriver());
                    browseNameThreadLocalUtil.setThreadValue(threadBrowseName, "火狐");

                    browseVersionThreadLocalUtil.setThreadValue(threadBrowseVersion, "latest");
                    browsePlatformNameThreadLocalUtil.setThreadValue(threadPlatformName, "LINUX");

                    // 其他可选配置
                    browseSizeThreadLocalUtil.setThreadValue(addArguments, "--start-maximized");

                    log.info("成功启动火狐浏览器");

                    if (e.getMessage().contains("Timed out waiting for driver server to start")) {
                        System.err.println("驱动启动超时，请检查：");
                        System.err.println("1. firefoxdriver是否在PATH中");
                        System.err.println("2. 端口是否被占用");
                        System.err.println("3. 浏览器版本是否匹配");
                    }
                    log.info("火狐浏览器启动失败，请确认geckodriver是否存在且与火狐浏览器版本是否匹配");
                    break;

                case 3:  //Edge
                    WebDriverManager.edgedriver().setup();

                    System.setProperty(BaseConstant.EDGE_DRIVER_NAME, driverBasePath + edgeDriverPath);
                    driverThreadLocalUtil.setThreadValue(threadDriver, new EdgeDriver());
                    browseNameThreadLocalUtil.setThreadValue(threadBrowseName, "Edge");

                    browseVersionThreadLocalUtil.setThreadValue(threadBrowseVersion, "latest");
                    browsePlatformNameThreadLocalUtil.setThreadValue(threadPlatformName, "LINUX");

                    // 其他可选配置
                    browseSizeThreadLocalUtil.setThreadValue(addArguments, "--start-maximized");
                    log.info("成功启动Edge浏览器");
                    if (e.getMessage().contains("Timed out waiting for driver server to start")) {
                        System.err.println("驱动启动超时，请检查：");
                        System.err.println("1. edgedriver是否在PATH中");
                        System.err.println("2. 端口是否被占用");
                        System.err.println("3. 浏览器版本是否匹配");
                    }
                    log.info("Edge浏览器启动失败，请确认MicrosoftWebDriver是否存在且与Edge浏览器版本是否匹配");
                    break;

                case 4: //IE
                    WebDriverManager.iedriver().setup();
                    System.setProperty(BaseConstant.IE_DRIVER_NAME, driverBasePath + ieDriverPath);
                    // ie浏览器安全设置
                    DesiredCapabilities ieCapabilities = DesiredCapabilities.internetExplorer();
                    ieCapabilities.setCapability(InternetExplorerDriver.INTRODUCE_FLAKINESS_BY_IGNORING_SECURITY_DOMAINS, true);
                    InternetExplorerOptions option = new InternetExplorerOptions(ieCapabilities);
                    driverThreadLocalUtil.setThreadValue(threadDriver, new InternetExplorerDriver(option));
                    browseNameThreadLocalUtil.setThreadValue(threadBrowseName, "IE");
                    log.info("成功启动IE浏览器");
                    if (e.getMessage().contains("Timed out waiting for driver server to start")) {
                        System.err.println("驱动启动超时，请检查：");
                        System.err.println("1. ieexploredriver是否在PATH中");
                        System.err.println("2. 端口是否被占用");
                        System.err.println("3. 浏览器版本是否匹配");
                    }
                    log.info("IE浏览器启动失败，请确认MicrosoftWebDriver是否存在且与IE浏览器版本是否匹配");
                    break;
            }
        } catch (Exception e) {
            log.error("浏览器启动失败，类型: {}", browseNumber, e);
            throw e;
        }
    }

    // 获得driver
    public WebDriver getDriver() {
        return driverThreadLocalUtil.getThreadValue(threadDriver);
    }

    // 设置driver
    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    // 获得BrowseName
    public String getBrowseName() {
        return browseNameThreadLocalUtil.getThreadValue(threadBrowseName);
    }

    // 设置BrowseName
    public void setBrowseName(String browseName) {
        this.browseName = browseName;
    }

    // 关闭driver
    public void stopDriver() {
        setDriver(getDriver());
        setBrowseName(getBrowseName());
        if (driver != null) {
            driver.quit();
            log.info("成功关闭" + browseName + "浏览器");
            threadDriver.remove();
            threadBrowseName.remove();
        }
    }

//    public void getDriver() {
//        return driver;
//    }
}