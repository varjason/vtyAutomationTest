package com.test.pageLocator;

import org.openqa.selenium.By;

/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//16 17:26
 **/

public class vtyPCBetLocator {
    public static final By LIVE_FOOTBALL_LOCATOR = By.xpath("/html/body/div[1]/div[1]/section/section/div/main/div/div[2]/div/div[1]/div[2]");
    public static final By LIVECHAT_BET_LOCATOR = By.xpath("/html/body/div[1]/div[1]/section/section/div/main/div/div[4]/div[1]/div[2]/div[1]/div[2]");

    public static final By SWIPE_LIVE_LOCATOR = By.xpath("/html/body/div[5]/div[1]/div[1]/div[1]/div[1]/div[1]");

    public static final By INDEX_ODD_LOCATOR = By.className( "odds-item" );
    public static final By BET_JUMP_CONFIRM_LOCATOR= By.xpath( "//span[contains(.,'立即投注')]" );

    public static final By FBODD_BET_LOCATOR = By.xpath("/html/body/div[1]/div/div/div[2]/div[2]/div[2]/div[1]/div/div/div/div[1]/div[3]/div[1]/div[1]/div[2]/div/div/div[2]/div[1]/div/div[3]/div/div[1]/div/div/div/div[1]/div/div/div/p[1]");
    public static final By BET_AMOUNT_INPUT_LOCATOR = By.cssSelector(".input-value");
    public static final By BET_CONFIRM_LOCATOR = By.cssSelector(".submit-btn > span:nth-child(2) > span:nth-child(1)");
    public static final By BET_RESULT_LOCATOR = By.cssSelector("div.title-type:nth-child(1) > div:nth-child(1) > div:nth-child(1) > p:nth-child(1) > span:nth-child(1)\n");

}
