package com.test.pageLocator;

import org.openqa.selenium.By;

/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//16 17:26
 **/

public class vtyPCTopupLocator {
    public static final By TOPUP_BUTTON_LOCATOR = By.cssSelector(".chrage");
    public static final By USDT_CHARGE_BUTTON_LOCATOR = By.cssSelector(".tunel-box:nth-child(5) img");

    public static final By USDT_CHARGE_AMOUNT_LOCATOR = By.cssSelector(".amount-input");

    public static final By CHARGE_SUBMMIT_BUTTON_LOCATOR = By.cssSelector( ".el-button" );
    public static final By CANCEL_BUTTON_LOCATOR= By.cssSelector( ".cancel-btn" );

    public static final By CONFIRM_NOCHARGE_CHECK_LOCATOR = By.cssSelector(".el-checkbox__inner");
    public static final By CANCEL_CONFIRM_BTN_LOCATOR = By.cssSelector(".dialong-footer-btns");
    public static final By CANCEL_FINAL_CONFIRM_BTN_LOCATOR = By.cssSelector(".el-button--primary > span");
    public static final By NAMEMOUSE_LOCATOR = By.cssSelector(".imgAvatar");
    public static final By FUND_ENTRANCE_BTN_LOCATOR = By.cssSelector(".opt:nth-child(3)");
    public static final By LATEST_ODERNO_COPY_BTN_LOCATOR = By.cssSelector(".el-table__row:nth-child(1) .order-text");

    public static final By ORDER_AMOUNT_LOCATOR = By.cssSelector(".el-table__row:nth-child(1) .amount");
}
