package com.test.pageLocator;

import org.openqa.selenium.By;

/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/4/25 23:03
 **/

public class HrmsLoginLocator {
    public static final By USERNAME_LOCATOR = By.id("username");
    public static final By PASSWORD_LOCATOR = By.id("password");
    public static final By SUBMIT_BTN_LOCATOR = By.name("submit");
    public static final By EMPLOYEE_NAME_LOCATOR = By.xpath("//span[contains(@class,\"title-message-username\")]");
}
