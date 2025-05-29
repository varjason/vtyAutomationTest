package com.test.commonObject;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Set;

import static com.vtyTest.constant.BaseConstant.*;


/**
 * @author ： kingsvey
 * Created by  E-mail: kingsvey@kunpeng.family
 * Created  Date : 2025/5//16 17:56
 **/

@Slf4j
public class betPCObject extends ElementObject {
    // 选择第1个默认直播tab 第1个赛事赔率点击投注
    public void betJumpPageOne(By liveTabfootballLocator,By liveChatBetLocator,By indexOddLocator) throws Exception {
        click(liveTabfootballLocator);
        click(liveChatBetLocator);
        click(indexOddLocator);
        log.info( "PC 首页赔率点击操作成功完成" );
    }
    // 弹窗跳转确认点击立即投注
    public void betJumpPageTwo(By swipeLiveLocator,By alertConfirmJumpLocator) throws Exception {
        //向下滚动指定像素：
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500);"); // 向下滚动 500 像素
        swipeToElement(swipeLiveLocator);

        // 获取当前窗口句柄
        String originalHandle = driver.getWindowHandle();


        click(alertConfirmJumpLocator);
        log.info( "立即投注弹窗页确认操作成功完成" );
        // 等待新窗口打开
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(driver -> driver.getWindowHandles().size() > 1);

        // 获取所有窗口句柄
        Set<String> allHandles = driver.getWindowHandles();

        // 切换到新窗口
        for (String handle : allHandles) {
            if (!handle.equals(originalHandle)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        log.info( "完成切换跳转新FB投注标签页操作" );
    }
    //跳转新FB投注标签页操作
    public void betJumpPageThree(By betFB_ODDLocator,By betFB_amountIput_Locator,By betFB_Submmit_Locator) throws Exception {
        // 加载新窗口页面赔率选择点击投注
        click(betFB_ODDLocator);
        sendKeysToInputbox(betFB_amountIput_Locator,TENYUAN,THREE);
        click(betFB_Submmit_Locator);
        Thread.sleep(TEN);
    }
    // 验证单关投注结果
    public void validBet(By betFB_Result_Locator, String BET_SUCCESS) {
        String pageResult = getValue(betFB_Result_Locator);

        if (pageResult.equals( BET_SUCCESS )) {
            log.info( "当前单关投注结果正确为：", pageResult  );
            log.info( String.format( "单关投注结果%s", pageResult ) );

        } else {
            log.info( "当前单关投注结果正确为：", pageResult  );
            log.info( String.format( "单关投注结果%s", pageResult ) );
        }
    }
}
