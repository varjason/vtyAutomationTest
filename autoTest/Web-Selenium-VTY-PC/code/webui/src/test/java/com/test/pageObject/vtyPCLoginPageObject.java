package com.test.pageObject;

import com.test.commonObject.SliderCaptcha;
import com.vtyTest.utils.PropertyReader;
import com.test.commonObject.LoginObject;
import com.test.pageLocator.vtyPCLoginLocator;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;

import java.io.IOException;


/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//16 0:08
 **/

@Slf4j
public class vtyPCLoginPageObject extends LoginObject {
    protected String vtyUrl;
    protected String vtyPagename;
    protected String vtyTitle;
    protected String vtyADClosed;
    protected By vtyADLoginedClosed;

    protected String vtyPCLoginPageInput;

    protected String username;
    protected String password;

    protected String vtySliceBg;
    protected String vtySBg;
    protected String vtySBt;
    protected String vtyStext;

    protected String customerName;
    protected By vtyPCLogout;
    protected String vtyPCRememberTick;
    protected String vtyUrlKey = "vty.vtyUrl";
    protected String vtyPagenameKey = "vty.pageName";
    protected String vtyTitleKey = "vty.title";
    protected String usernameKey = "vty.username";
    protected String passwordKey = "vty.password";
    protected String customerNameKey = "vty.customerName";

    private String loginButtonLocator;
    private String adClosedLocator;
    private String rememberTickLocator;
    private String sliceBgLocator;
    private String sBgLocator;
    private String sBTLocator;
    private String sTextLocator;
    protected By vtyNameOver;
    protected By customerNameLocator;

    // 变量赋值
    public void setValue() throws IOException {
        this.vtyUrl = PropertyReader.getValue( vtyUrlKey );
        this.vtyPagename = PropertyReader.getValue( vtyPagenameKey );
        this.vtyTitle = PropertyReader.getValue( vtyTitleKey );
        this.vtyADClosed = adClosedLocator;
        this.vtyADLoginedClosed = vtyPCLoginLocator.AD_LOGINEDCLOSE_LOCATOR;

        this.vtyPCLoginPageInput = loginButtonLocator;
        this.vtyPCRememberTick = rememberTickLocator;
        this.vtySliceBg = sliceBgLocator;
        this.vtySBg = sBgLocator;
        this.vtySBt = sBTLocator;
        this.vtyStext = sTextLocator;

        this.vtyNameOver = vtyPCLoginLocator.NAMEMOUSE_LOCATOR;
        this.vtyPCLogout = vtyPCLoginLocator.LOGOUT_QUIT_LOCATOR;

        this.username = PropertyReader.getValue( usernameKey );
        this.password = PropertyReader.getValue( passwordKey );
        this.customerName = PropertyReader.getValue( customerNameKey );

        this.customerNameLocator = vtyPCLoginLocator.CUSTORMER_NAME_LOCATOR;
    }

    // 打开PC首页
    public Boolean openLoginPage(){
        return super.openLoginPage( vtyUrl, vtyPagename, vtyTitle );
    }

    // 关闭广告进入登录窗口页面
    public void openLoginIput(){
        super.openLoginIput( vtyPCLoginLocator.AD_CLOSE_LOCATOR, vtyPCLoginLocator.LOGIN_BUTTON_LOCATOR );
    }

    // 登录
    public void login() throws Exception {
        super.login( username, password, vtyPCLoginLocator.USERNAME_LOCATOR, vtyPCLoginLocator.PASSWORD_LOCATOR, vtyPCLoginLocator.REMEMBER_TICK_LOCATOR,vtyPCLoginLocator.SUBMIT_BTN_LOCATOR );
    }

    //滑块图片验证码模拟验证通过
    public void SliderCaptcha () throws Exception {
//        super.SliderCaptcha();
//        SliderCaptcha.SliderPass();
        log.info("登录操作已完成准备进行登录正确性验证");
    }

    // 登录成功后再次关闭广告弹窗页面
    public void loginedADClosed(){
        super.loginedADClosed( vtyADLoginedClosed );
    }

    // 验证登录
    public void validLogin(){
        super.validLogin( customerNameLocator, customerName );
    }

    // 用户退出
    public void userLogOut() throws InterruptedException {
        super.userLogOut( vtyNameOver,vtyPCLogout, username  );
    }
}
