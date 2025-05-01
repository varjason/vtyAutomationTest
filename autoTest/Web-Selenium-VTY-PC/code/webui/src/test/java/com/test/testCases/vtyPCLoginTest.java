package com.test.testCases;

import com.test.commonObject.SliderCaptcha;
import com.test.pageObject.vtyPCLoginPageObject;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;


/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/4/25 10:48
 **/

@Slf4j
public class vtyPCLoginTest extends vtyPCLoginPageObject {
    @BeforeClass(alwaysRun = true)
    public void setValue() throws IOException {
        super.setValue();
    }

    @Test(groups = {"vtyPCLogin"}, alwaysRun = true, description = "vty PC登录")
    public void userLogin() throws Exception{
//        首先打开PC首页
        Boolean success = super.openLoginPage();

        if (success) {
//            第二步关闭广告弹窗进入用户名密码输入页面
            super.openLoginIput();
//            用户名密码输入并登录成功校验
//            用户名密码输入
            super.login();
//            滑块图片输入
            super.SliderCaptcha();
//            登錄成功再次關閉廣告窗口
            super.loginedADClosed();

//            用户登录成功nickname验证
            super.validLogin();
//            redis记录登录成功用户名及昵称
//            jedisBase.setKey( "userName", super.username );
//            jedisBase.setKey( "customerName", super.customerName );

//            用户登录成功测试完成后完成用户退出
            super.userLogOut();

        }
    }
}
