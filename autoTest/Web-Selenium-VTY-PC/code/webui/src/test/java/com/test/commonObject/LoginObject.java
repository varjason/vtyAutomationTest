package com.test.commonObject;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;

/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//16 17:56
 **/

@Slf4j
public class LoginObject extends ElementObject {
    // 访问登录页面
    public Boolean openLoginPage(String loginUrl, String pageName, String pageTitle){
        return openPage( loginUrl, pageName, pageTitle);
    }

    // 登录
    public void login(String username, String password, By usernameLocator, By passwordLocator, By btnLocator) {
        sendKeysToInputbox( usernameLocator, username );
        sendKeysToInputbox( passwordLocator, password );
        click(btnLocator);
    }

    // 验证登录
    public void validLogin(By userNameLocator, String username) {
        String pageUsername = locatedElement( userNameLocator ).getText();
        if (pageUsername.equals( username )) {
            log.info( String.format( "用户%s登录成功", username ) );
        } else {
            log.info( String.format( "用户%s登录失败", username ) );
        }
    }
}
