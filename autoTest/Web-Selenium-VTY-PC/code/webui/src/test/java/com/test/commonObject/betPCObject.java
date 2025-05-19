package com.test.commonObject;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;


/**
 * @author ： kingsvey
 * Created by  E-mail: kingsvey@kunpeng.family
 * Created  Date : 2025/5//16 17:56
 **/

@Slf4j
public class betPCObject extends ElementObject {
    // 选择第1个直播tab 点击投注
    // 登录
    public void logined(String username, String password, By usernameLocator, By passwordLocator,  By rememberTickLocator,By btnLocator) throws Exception {
        sendKeysToInputbox( usernameLocator, username );
        sendKeysToInputbox( passwordLocator, password );
        click(rememberTickLocator);
        click(btnLocator);

//        滑块验证码模拟操作
        log.info( "开始进入滑块验证码操作窗口" );
        SliderCaptcha.SliderPass();
        log.info( "PC 登录操作成功完成" );
    }
}
