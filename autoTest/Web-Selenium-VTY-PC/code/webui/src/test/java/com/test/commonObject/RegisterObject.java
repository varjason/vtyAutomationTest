package com.test.commonObject;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;

import java.util.concurrent.TimeUnit;

import static com.vtyTest.constant.BaseConstant.TEN;

/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//16 17:56
 **/

@Slf4j
public class RegisterObject extends ElementObject {
    // 访问PC首页
    public Boolean openRegisterPage(String vtyUrl, String vtyPagename, String vtyTitle){
        log.info( "PC 首页打开访问成功");
        return openPage( vtyUrl, vtyPagename, vtyTitle);
    }

    // 关闭广告进入登录窗口页面
    public void openRegisterIput(By vtyADClosed,By vtyRegisterButton) {
        try {
            click(vtyADClosed);
            log.info("PC 广告窗口关闭成功");
            driver.manage().timeouts().implicitlyWait(TEN, TimeUnit.SECONDS);
            Thread.sleep(5000L);
            click(vtyRegisterButton);
            log.info("PC 注册按钮点击弹出注册输入窗口");
        }
        catch (Exception e){
                e.printStackTrace();
            }
        }

    // 注册登录操作完成
    public void Register(String RegisterUsername, String RegisterPassword, By vtyRegisterUsernameText, By vtyRegisterPasswordText,By vtyRegisterSubmmitButton) throws Exception {
        sendKeysToInputbox( vtyRegisterUsernameText, RegisterUsername );
        sendKeysToInputbox( vtyRegisterPasswordText, RegisterPassword );
        click(vtyRegisterSubmmitButton);

//        滑块验证码模拟操作
        log.info( "开始进入滑块验证码操作窗口" );
        SliderCaptcha.SliderPass();
        log.info( "PC 新用户注册操作成功完成" );
        log.info("新用户用户名为：{}新用户密码为：{}", RegisterUsername, RegisterPassword);
    }

    // 关闭广告进入登录窗口页面
    public void RegistedADClosed(By vtyADClosed){
        try{
            log.info( "注册登录成功後ad廣告再次開始操作PC 广告窗口关闭start" );
            driver.manage().timeouts().implicitlyWait(TEN, TimeUnit.SECONDS);
            Thread.sleep(5000L);
            click(vtyADClosed);
            log.info( "注册登錄成功後再次操作PC 广告窗口关闭成功" );
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    // 验证登录
    public void validRegister(By customerNameLocator, String customerName) {
        String pageUsername = getText( customerNameLocator );
        if (pageUsername.equals( customerName )) {
            log.info( "当前注册登录用户名正确为：", pageUsername  );
            log.info("用户{}注册登录成功", customerName);

        } else {
            log.info( "当前注册登录用户名错误为：", pageUsername );
            log.info("用户{}注册登录失败", customerName);
        }
    }

    // 登录成功测试完成后退出
    public void userLogOut(By vtyNameOver, By vtyPCLogout, String customerName) throws InterruptedException {
        Thread.sleep(5000L);
        mouseOver(vtyNameOver);
        click(vtyPCLogout);
        log.info("pc用户注册场景测试完成，用户{}退出成功", customerName);
    }
}
