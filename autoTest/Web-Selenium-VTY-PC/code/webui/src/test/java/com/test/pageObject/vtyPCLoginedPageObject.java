package com.test.pageObject;

import com.test.commonObject.LoginedObject;
import com.test.pageLocator.vtyPCLoginLocator;
import com.vtyTest.utils.PropertyReader;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;

import java.io.IOException;


/**
 * @author ： kingsvey
 * Created by  E-mail: kingsvey@kunpeng.family
 * Created  Date : 2025/5//16 0:08
 **/

@Slf4j
public class vtyPCLoginedPageObject extends LoginedObject {
    protected String vtyUrl;
    protected String vtyPagename;
    protected String vtyTitle;
    protected By vtyADClosed;
    protected By vtyADLoginedClosed;

    protected By vtyPCLoginPageInput;

    protected String usernameTest;
    protected String passwordTest;

    protected String vtySliceBg;
    protected String vtySBg;
    protected String vtySBt;
    protected String vtyStext;

    protected String customerNameTest;
    protected By vtyPCLogout;
    protected String vtyPCRememberTick;
    protected String vtyUrlKey = "vty.vtyUrl";
    protected String vtyPagenameKey = "vty.pageName";
    protected String vtyTitleKey = "vty.title";
    protected String usernameTestKey = "vty.usernametest";
    protected String passwordTestKey = "vty.passwordtest";
    protected String customerNameTestKey = "vty.customerNametest";

    private String loginButtonLocator;
    private String adClosedLocator;
    private String rememberTickLocator;
    private String sliceBgLocator;
    private String sBgLocator;
    private String sBTLocator;
    private String sTextLocator;
    private By vtyNameOver;
    protected By customerNameLocator;

    // 变量赋值
    public void setValue() throws IOException {
        this.vtyUrl = PropertyReader.getValue( vtyUrlKey );
        this.vtyPagename = PropertyReader.getValue( vtyPagenameKey );
        this.vtyTitle = PropertyReader.getValue( vtyTitleKey );
        this.vtyADClosed = vtyPCLoginLocator.AD_CLOSE_LOCATOR;
        this.vtyADLoginedClosed = vtyPCLoginLocator.AD_LOGINEDCLOSE_LOCATOR;

        this.vtyPCLoginPageInput = vtyPCLoginLocator.LOGIN_BUTTON_LOCATOR;
        this.vtyPCRememberTick = rememberTickLocator;
        this.vtySliceBg = sliceBgLocator;
        this.vtySBg = sBgLocator;
        this.vtySBt = sBTLocator;
        this.vtyStext = sTextLocator;

        this.vtyNameOver = vtyPCLoginLocator.NAMEMOUSE_LOCATOR;
        this.vtyPCLogout = vtyPCLoginLocator.LOGOUT_QUIT_LOCATOR;

        this.usernameTest = PropertyReader.getValue( usernameTestKey );
        this.passwordTest = PropertyReader.getValue( passwordTestKey );
        this.customerNameTest = PropertyReader.getValue( customerNameTestKey );

        this.customerNameLocator = vtyPCLoginLocator.CUSTORMER_NAME_LOCATOR;
    }

    // 打开PC首页
    public Boolean openLoginedPage(){
        return super.openLoginedPage( vtyUrl, vtyPagename, vtyTitle );
    }

    // 关闭广告进入登录窗口页面
    public void openLoginedIput(){
        super.openLoginedIput( vtyADClosed, vtyPCLoginPageInput );
    }

    // 登录
    public void logined() throws Exception {
//        super.logined( usernameTest, passwordTest, vtyPCLoginLocator.USERNAME_LOCATOR, vtyPCLoginLocator.PASSWORD_LOCATOR, vtyPCLoginLocator.REMEMBER_TICK_LOCATOR,vtyPCLoginLocator.SUBMIT_BTN_LOCATOR );
        super.logined(vtyPCLoginLocator.SUBMIT_BTN_LOCATOR );
    }

    //滑块图片验证码模拟验证通过
    public void SliderCaptcha () throws Exception {
        log.info("登录操作已完成准备进行登录正确性验证");
    }

    // 登录成功后再次关闭广告弹窗页面
    public void loginedADClosed(){
        super.loginedADClosed( vtyADLoginedClosed );
    }

    // 验证登录
    public void validLogined() throws InterruptedException {
        super.validLogined( customerNameLocator, customerNameTest );
    }
}
