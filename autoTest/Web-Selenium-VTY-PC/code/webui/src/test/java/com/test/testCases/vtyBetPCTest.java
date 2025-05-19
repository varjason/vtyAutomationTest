package com.test.testCases;

import com.test.pageObject.vtyPCLoginedPageObject;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;

/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//14 17:16
 **/

@Slf4j
public class vtyBetPCTest extends vtyPCLoginedPageObject {
    @BeforeClass(alwaysRun = true)
    public void setValue() throws IOException {
        super.setValue();
    }

    @Test(groups = {"vtyBet"}, alwaysRun = true,  description = "vty PC投注 单关注单")
    public void userLogined() throws Exception{
        Boolean success = super.openLoginedPage();
        if (success){
            //            第二步关闭广告弹窗进入用户名密码输入页面
            super.openLoginedIput();
//            用户名密码输入并登录成功校验
//            用户名密码输入
            super.logined();
//            滑块图片输入
            super.SliderCaptcha();
//            登录成功后广告弹窗关闭
            super.loginedADClosed();
//            用户登录成功nickname验证
            super.validLogined();
//            redis记录登录成功用户名及昵称
            jedisBase.setKey( "userName", super.username );
            jedisBase.setKey( "customer_name", super.customerName );
        }
//        PC投注 -单关注单-V体育

    }
}
