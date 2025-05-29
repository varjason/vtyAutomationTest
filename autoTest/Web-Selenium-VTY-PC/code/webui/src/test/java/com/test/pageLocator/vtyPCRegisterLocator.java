package com.test.pageLocator;

import org.openqa.selenium.By;

/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/4/25 23:03
 **/

public class vtyPCRegisterLocator {
    public static final By AD_CLOSE_LOCATOR = By.cssSelector(".close");
    public static final By REGISTER_BUTTON_LOCATOR = By.cssSelector(".register");
    public static final By USERNAME_LOCATOR = By.cssSelector(".username-box > .input");
    public static final By PASSWORD_LOCATOR = By.xpath("//div[2]/input");
    public static final By REGISTER_SUBMMIT_LOCATOR = By.cssSelector(".el-button > span");

    public static final By SLICE_BG_LOCATOR = By.xpath("//div[5]/div/div/div[2]/div/div/div/div/div");
    public static final By BG_LOCATOR = By.xpath("//div[5]/div/div/div[2]/div/div/div/div[2]");
    public static final By SLICE_BT_LOCATOR = By.xpath("//div[5]/div/div/div[2]/div/div/div[2]/div/div[3]");
    public static final By SLICE_TEXT_LOCATOR = By.xpath("//body/div[5]/div/div/div/div/div");

//    public static final By SLICE_TEXT_LOCATOR = By.xpath("/html/body/div[5]/div[1]/div[1]/div[1]/div[1]/div[1]");

    public static final By CUSTORMER_NAME_LOCATOR = By.cssSelector(".account-name > span");
    public static final By NAMEMOUSE_LOCATOR = By.cssSelector(".imgAvatar");
    public static final By LOGOUT_QUIT_LOCATOR = By.xpath("//div[@id='app']/div/section/section/header/div/div/div/div[2]/div/div[2]/div/div/div/div[10]");
}
