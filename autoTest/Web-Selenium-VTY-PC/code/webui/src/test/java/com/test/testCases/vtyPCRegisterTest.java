package com.test.testCases;

import com.test.pageObject.vtyPCLoginPageObject;
import com.test.pageObject.vtyPCRegisterPageObject;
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
public class vtyPCRegisterTest extends vtyPCRegisterPageObject {
    @BeforeClass(alwaysRun = true)
    public void setValue() throws IOException {
        super.setValue();
    }

    @Test(groups = {"vtyPCRegisterTest"}, alwaysRun = true, description = "vty PC注册用户测试场景")
    public void userRegister() throws Exception{
//        首先打开PC首页
        Boolean success = super.openRegisterPage();

        if (success) {
//            第二步关闭广告弹窗进入用户名密码输入页面
            super.openRegisterIput();
//            用户名密码输入并登录成功校验
//            用户名密码输入
            super.Register();
//            滑块图片输入
            super.SliderCaptcha();
//            注册登录成功后广告弹窗关闭
            super.RegistedADClosed();
//            用户注册登录成功nickname验证
            super.validRegister();
//            redis记录注册成功用户名及昵称
            jedisBase.setKey( "NewusrName", super.RegisterUsername );
            jedisBase.setKey( "NewusrPwd", super.RegisterPassword );

//            用户注册成功测试完成后完成用户退出
            super.userLogOut();

        }
    }
}
