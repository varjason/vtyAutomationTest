package com.test.pageLocator;

import org.openqa.selenium.By;

/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/4/25 23:03
 **/

public class vtyPCLoginLocator {
    public static final By AD_CLOSE_LOCATOR = By.cssSelector(".close");
    public static final By AD_LOGINEDCLOSE_LOCATOR = By.cssSelector(".close");
    public static final By LOGIN_BUTTON_LOCATOR = By.xpath("//button[contains(.,'登录')]");

    public static final By USERNAME_LOCATOR = By.cssSelector(".username-box > .input");
    public static final By PASSWORD_LOCATOR = By.xpath("//div[4]/input");
    public static final By REMEMBER_TICK_LOCATOR = By.xpath("//p[contains(.,'记住密码')]");
    public static final By SUBMIT_BTN_LOCATOR = By.cssSelector(".el-button");

    public static final By SLICE_BG_LOCATOR = By.xpath("//div[5]/div/div/div[2]/div/div/div/div/div");
    public static final By BG_LOCATOR = By.xpath("/html/body/div[5]/div[1]/div[1]/div[2]/div/div/div[1]/div[2]");
    public static final By SLICE_BT_LOCATOR = By.xpath("/html/body/div[5]/div[1]/div[1]/div[2]/div/div/div[2]/div/div[3]/div");
    public static final By SLICE_TEXT_LOCATOR = By.xpath("//div[2]/div/div/div/div/div/div[2]/div");


//    public static final By CUSTORMER_NAME_LOCATOR = By.xpath("/html/body/div[1]/div[1]/section/section/header/div/div/div/div[2]/div/div[1]/div[1]/span");
    public static final By CUSTORMER_NAME_LOCATOR = By.xpath("//*[@id=\"app\"]/div[1]/section/section/header/div/div/div/div[2]/div/div[1]/div[1]/span");
    public static final By NAMEMOUSE_LOCATOR = By.xpath("//*[@id=\"app\"]/div[1]/section/section/header/div/div/div/div[2]/div/div[2]/img");
    public static final By LOGOUT_QUIT_LOCATOR = By.xpath("//div[@id='app']/div/section/section/header/div/div/div/div[2]/div/div[2]/div/div/div/div[10]");

}
