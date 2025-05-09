package com.test.pageObject;

import com.test.commonObject.SliderCaptcha;
import com.vty.utils.PropertyReader;
import com.test.commonObject.LoginObject;
import com.test.pageLocator.vtyPCLoginLocator;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;


/**
 * @author ： kingsvey
 * Created by  E-mail: kingsvey@kunpeng.family
 * Created  Date : 2025/5//16 0:08
 **/

@Slf4j
public class vtyPCLoginPageObject extends LoginObject {
    protected String vtyUrl;
    protected String vtyPagename;
    protected String vtyTitle;
    protected String vtyADClosed;
    protected String vtyPCLoginPageInput;
    protected String username;
    protected String password;

    protected String vtySliceBg;
    protected String vtySBg;
    protected String vtySBt;
    protected String vtyStext;

    protected String customerName;
    protected String vtyPCLogout;
    protected String vtyPCRememberTick;
    protected String vtyUrlKey = "vty.vtyUrl";
    protected String vtyPagenameKey = "vty.pageName";
    protected String vtyTitleKey = "vty.title";
    protected String usernameKey = "vty.username";
    protected String passwordKey = "vty.password";
    protected String customerNameKey = "vty.customerName";
    private String logoutQuitLocator;
    private String loginButtonLocator;
    private String adClosedLocator;
    private String rememberTickLocator;
    private String sliceBgLocator;
    private String sBgLocator;
    private String sBTLocator;
    private String sTextLocator;

    // 变量赋值
    public void setValue() throws IOException {
        this.vtyUrl = PropertyReader.getValue( vtyUrlKey );
        this.vtyPagename = PropertyReader.getValue( vtyPagenameKey );
        this.vtyTitle = PropertyReader.getValue( vtyTitleKey );
        this.vtyADClosed = adClosedLocator;
        this.vtyPCLoginPageInput = loginButtonLocator;
        this.vtyPCRememberTick = rememberTickLocator;
        this.vtySliceBg = sliceBgLocator;
        this.vtySBg = sBgLocator;
        this.vtySBt = sBTLocator;
        this.vtyStext = sTextLocator;
        this.vtyPCLogout = logoutQuitLocator;

        this.username = PropertyReader.getValue( usernameKey );
        this.password = PropertyReader.getValue( passwordKey );
        this.customerName = PropertyReader.getValue( customerNameKey );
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
        super.SliderCaptcha();
    }

    // 登錄成功再次关闭广告窗口页面
    public void loginedADClosed(){
        super.loginedADClosed( vtyPCLoginLocator.AD_LOGINEDCLOSE_LOCATOR );
    }

    // 验证登录
    public void validLogin(){
        super.validLogin( vtyPCLoginLocator.CUSTORMER_NAME_LOCATOR, customerName );
    }

    // 用户退出
    public void userLogOut(){
        super.userLogOut( vtyPCLoginLocator.NAME_OVER_LOCATOR,vtyPCLoginLocator.LOGOUT_QUIT_LOCATOR, username  );
    }
}
