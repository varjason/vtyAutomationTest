package com.test.commonObject;

import com.vtyTest.constant.BaseConstant;
import com.test.BaseTest;
import lombok.extern.slf4j.Slf4j;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;


/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//16 17:43
 **/

@Slf4j
public class ElementObject extends BaseTest {
    // 访问页面-通过页面标题是否包含给定值验证
    public Boolean openPage(String pageUrl, String pageName, String pageTitle){
        driver.get( pageUrl );
        Boolean flag = ifTitleContains(pageTitle);
        openPageLog(flag, pageName);
        return flag;
    }

    // 访问页面-通过页面元素text是否与给定值一致验证
    public Boolean openPage(String pageUrl, String pageName, By locator, String text){
        driver.get( pageUrl );
        Boolean flag = ifTextExists(locator, text );
        openPageLog(flag, pageName);
        return flag;
    }

    // 访问页面的日志信息
    public void openPageLog(Boolean flag, String pageName){
        if (flag){
            log.info( String.format( "访问%s页面成功！" , pageName) );
        }else{
            log.info( String.format( "访问%s页面失败！", pageName ));
        }
    }

    // 输入框内输入内容
    public WebElement sendKeysToInputbox(By locator, String content){
        WebElement inputElement = locatedElement( locator );
        inputElement.clear();
        inputElement.sendKeys(content);
        return inputElement;
    }

    // 输入框输入内容后等待
    public WebElement sendKeysToInputbox(By locator, String content, long waitTime) throws InterruptedException {
        WebElement inputElement = locatedElement( locator );
        inputElement.clear();
        inputElement.sendKeys(content);
        Thread.sleep( waitTime );
        return inputElement;
    }

    // 输入框内输入金额内容后等待
//    public WebElement sendKeysToInputbox(By locator, Long content, long waitTime) throws InterruptedException {
//        WebElement inputElement = locatedElement( locator );
//        inputElement.clear();
//        inputElement.sendKeys(content);
//        Thread.sleep( waitTime );
//        return inputElement;
//    }

    // 点击
    public void click(By locator){
        locatedElement( locator ).click();
    }

    // 鼠標懸停
    public void mouseOver(By locator){
        WebElement mouseToHover = driver.findElement(locator);
        Actions actions = new Actions(driver);
        actions.moveToElement(mouseToHover).perform();
    }

    // 点击后等待
    public void click(By locator, long waitTime) throws InterruptedException {
        locatedElement( locator ).click();
        Thread.sleep( waitTime );
    }

    // 根据指定locator返回WebElement对象
    public WebElement locatedElement(By locator){
        return wait.until( ExpectedConditions.presenceOfElementLocated( locator ));
    }

    // 获得元素的text值
    public String getText(By locator){
        return locatedElement( locator ).getText();
    }

    // 获得元素的value值
    public String getValue(By locator){
        return locatedElement( locator ).getAttribute( "value" );
    }


    // 判断当前页面标题是否包含
    public Boolean ifTitleContains(String titleContent){
        return wait.until( ExpectedConditions.titleContains( titleContent ) );
    }

    // 标题当前页面标题是否精确等于预期值
    public Boolean ifTitleIs(String title){
        return wait.until( ExpectedConditions.titleIs( title ) );
    }

    // 判断当前页面的某个元素的text是否为预期值
    public Boolean ifTextExists(By locator, String text){
        return wait.until( ExpectedConditions.textToBePresentInElementLocated( locator, text ) );
    }

    // 判断当前页面的某个元素的value值是否包含预期值
    public Boolean ifValueContains(By locator, String value){
        return wait.until( ExpectedConditions.textToBePresentInElementValue( locator, value ) );
    }

    // 滑动到元素上
    public void swipeToElement(By locator){
        WebElement webElement = locatedElement( locator );
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoViewIfNeeded(true);", webElement);    //滑动到上面定位到的元素的位置
    }

    // 滑到元素后等待
    public void swipeToElement(By locator, long waitTime) throws InterruptedException {
        WebElement webElement = locatedElement( locator );
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoViewIfNeeded(true);", webElement);    //滑动到上面定位到的元素的位置
        Thread.sleep( waitTime );
    }

    // 上传文件
    public void uploadFile(String filePath, By locator){
        File file = new File(filePath);
        locatedElement( locator ).sendKeys( file.getPath() );
    }

    // 上传文件后等待
    public void uploadFile(String filePath, By locator, long waitTime) throws InterruptedException {
        File file = new File(filePath);
        locatedElement( locator ).sendKeys( file.getPath() );
        Thread.sleep( waitTime );
    }
}
