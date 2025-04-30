package com.test.commonObject;

import lombok.extern.slf4j.Slf4j;
import lombok.var;
import org.opencv.core.Mat;
import org.opencv.core.Point;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.openqa.selenium.By;
import nu.pattern.OpenCV;
import org.opencv.core.Core;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import sun.security.mscapi.CPublicKey;

import java.util.concurrent.TimeUnit;

import static com.vty.constant.BaseConstant.TEN;

/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//16 17:56
 **/

@Slf4j
public class LoginObject extends ElementObject {
    protected String customerName;
    // 访问PC首页
    public Boolean openLoginPage(String loginUrl, String pageName, String pageTitle){
        log.info( "PC 首页打开访问成功");
        return openPage( loginUrl, pageName, pageTitle);
    }

    // 关闭广告进入登录窗口页面
    public void openLoginIput(By adClosedLocator,By loginButtonLocator){
        click(adClosedLocator);
        click(loginButtonLocator);
        log.info( "PC 广告窗口关闭成功" );
    }

    // 登录
    public void login(String username, String password, By usernameLocator, By passwordLocator,  By rememberTickLocator,By btnLocator) throws Exception {
        sendKeysToInputbox( usernameLocator, username );
        sendKeysToInputbox( passwordLocator, password );
        click(rememberTickLocator);
        click(btnLocator);

//        滑块验证码模拟操作
//        SliderCaptcha.SliderPass( By sliceBgLocator,By sBgLocator,By sBTLocator,By sTextLocator);
        log.info( "开始进入滑块验证码操作窗口" );
        SliderCaptcha.SliderPass();
        log.info( "PC 登录操作成功完成" );
    }

    // 关闭广告进入登录窗口页面
    public void loginedADClosed(By adLoginedClosedLocator){
        try{
            log.info( "登錄成功後ad廣告再次開始操作PC 广告窗口关闭start" );
            driver.manage().timeouts().implicitlyWait(TEN, TimeUnit.SECONDS);
            Thread.sleep(5000L);
            click(adLoginedClosedLocator);
            log.info( "登錄成功後再次操作PC 广告窗口关闭成功" );
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    // 验证登录
    public void validLogin(By userNameLocator, String username) {
        String pageUsername = locatedElement( userNameLocator ).getText();
        if (pageUsername.equals( username )) {
            log.info( String.format( "用户%s登录成功", username ) );

        } else {
            log.info( String.format( "用户%s登录失败", username ) );
        }
    }

    // 登录成功测试完成后退出
    public void userLogOut(By nameOverLocator,By logoutQuitLocator, String username) {
        mouseOver(nameOverLocator);
        click(logoutQuitLocator);
        log.info( String.format( "用户%s退出成功", username ) );
    }


}
