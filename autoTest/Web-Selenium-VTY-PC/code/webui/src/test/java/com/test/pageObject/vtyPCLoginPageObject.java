package com.test.pageObject;

import com.hand.utils.PropertyReader;
import com.test.commonObject.LoginObject;
import com.test.pageLocator.HrmsLoginLocator;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;


/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//16 0:08
 **/

@Slf4j
public class HrmsLoginPageObject extends LoginObject {
    protected String hrmsUrl;
    protected String hrmsPagename;
    protected String hrmsTitle;
    protected String username;
    protected String password;
    protected String employeeName;
    protected String hrmsUrlKey = "hrms.hrmsUrl";
    protected String hrmsPagenameKey = "hrms.pageName";
    protected String hrmsTitleKey = "hrms.title";
    protected String usernameKey = "hrms.username";
    protected String passwordKey = "hrms.password";
    protected String employeeNameKey = "hrms.employeeName";

    // 变量赋值
    public void setValue() throws IOException {
        this.hrmsUrl = PropertyReader.getValue( hrmsUrlKey );
        this.hrmsPagename = PropertyReader.getValue( hrmsPagenameKey );
        this.hrmsTitle = PropertyReader.getValue( hrmsTitleKey );
        this.username = PropertyReader.getValue( usernameKey );
        this.password = PropertyReader.getValue( passwordKey );
        this.employeeName = PropertyReader.getValue( employeeNameKey );
    }

    // 打开登录页面
    public Boolean openLoginPage(){
        return super.openLoginPage( hrmsUrl, hrmsPagename, hrmsTitle );
    }

    // 登录
    public void login(){
        super.login( username, password, HrmsLoginLocator.USERNAME_LOCATOR, HrmsLoginLocator.PASSWORD_LOCATOR, HrmsLoginLocator.SUBMIT_BTN_LOCATOR );
    }

    // 验证登录
    public void validLogin(){
        super.validLogin( HrmsLoginLocator.EMPLOYEE_NAME_LOCATOR, employeeName );
    }
}
