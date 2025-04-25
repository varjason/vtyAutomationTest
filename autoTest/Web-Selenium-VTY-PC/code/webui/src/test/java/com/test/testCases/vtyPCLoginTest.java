package com.test.testCases;

import com.test.pageObject.HrmsLoginPageObject;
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
public class HrmsLoginTest extends HrmsLoginPageObject {
    @BeforeClass(alwaysRun = true)
    public void setValue() throws IOException {
        super.setValue();
    }

    @Test(groups = {"vtyPCLogin"}, alwaysRun = true, description = "vty PC登录")
    public void userLogin() throws Exception{
        Boolean success = super.openLoginPage();
        if (success) {
            super.login();
            super.validLogin();
            jedisBase.setKey( "employee_number", super.username );
            jedisBase.setKey( "employee_name", super.employeeName );
        }
    }
}
