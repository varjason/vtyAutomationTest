package com.test.pageObject;

import com.test.commonObject.RegisterObject;
import com.test.pageLocator.vtyPCLoginLocator;
import com.test.pageLocator.vtyPCRegisterLocator;
import com.vtyTest.utils.PropertyReader;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;

import java.io.IOException;


/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//16 0:08
 **/

@Slf4j
public class vtyPCRegisterPageObject extends RegisterObject {
    protected String vtyUrl;
    protected String vtyPagename;
    protected String vtyTitle;
    protected String vtyUrlKey = "vty.vtyUrl";
    protected String vtyPagenameKey = "vty.pageName";
    protected String vtyTitleKey = "vty.title";
    protected String RegisterUsername;
    protected String RegisterPassword;
    protected String customerName;

    protected By vtyADClosed;
    protected By vtyRegisterButton;
    protected By vtyRegisterUsernameText;
    protected By vtyRegisterPasswordText;
    protected By vtyRegisterSubmmitButton;

    protected By vtyNameOver;
    protected By customerNameLocator;
    protected By vtyPCLogout;

    // 变量赋值
    public void setValue() throws IOException {
        this.vtyUrl = PropertyReader.getValue( vtyUrlKey );
        this.vtyPagename = PropertyReader.getValue( vtyPagenameKey );
        this.vtyTitle = PropertyReader.getValue( vtyTitleKey );

        // 生成长度为10的随机字母和数字组合字符串
//        String randomStr = RandomStringUtils.randomAlphanumeric(10);

        String randomNumeric = RandomStringUtils.randomNumeric(6); // 生成8位随机数字字符串

        this.RegisterUsername = String.format("newusr%s", randomNumeric);
        this.RegisterPassword = String.format("newpwd%s", randomNumeric);

        this.vtyADClosed =  vtyPCRegisterLocator.AD_CLOSE_LOCATOR;
        this.vtyRegisterButton =  vtyPCRegisterLocator.REGISTER_BUTTON_LOCATOR;
        this.vtyRegisterUsernameText =  vtyPCRegisterLocator.USERNAME_LOCATOR;
        this.vtyRegisterPasswordText =  vtyPCRegisterLocator.PASSWORD_LOCATOR;
        this.vtyRegisterSubmmitButton =  vtyPCRegisterLocator.REGISTER_SUBMMIT_LOCATOR;

        this.vtyNameOver = vtyPCRegisterLocator.NAMEMOUSE_LOCATOR;
        this.customerNameLocator = vtyPCRegisterLocator.CUSTORMER_NAME_LOCATOR;
        this.customerName = RegisterUsername;
        this.vtyPCLogout = vtyPCRegisterLocator.LOGOUT_QUIT_LOCATOR;
    }

    // 打开PC首页
    public Boolean openRegisterPage(){
        return super.openRegisterPage( vtyUrl, vtyPagename, vtyTitle );
    }

    // 关闭广告进入注册窗口页面
    public void openRegisterIput(){
        super.openRegisterIput( vtyADClosed, vtyRegisterButton );
    }

    // 注册新账号输入
    public void Register() throws Exception {
        super.Register( RegisterUsername, RegisterPassword, vtyRegisterUsernameText, vtyRegisterPasswordText, vtyRegisterSubmmitButton );
    }

    //滑块图片验证码模拟验证通过
    public void SliderCaptcha () throws Exception {
        log.info("注册操作已完成准备进行登录正确性验证");
    }

    // 登录成功后再次关闭广告弹窗页面
    public void RegistedADClosed(){
        super.RegistedADClosed( vtyADClosed );
    }

    // 验证注册登录
    public void validRegister(){
        super.validRegister( customerNameLocator, customerName );
    }

    // 用户退出
    public void userLogOut() throws InterruptedException {
        super.userLogOut( vtyNameOver,vtyPCLogout, RegisterUsername  );
    }
}
