package com.test.commonObject;

import com.vty.constant.BaseConstant;
import com.vty.utils.ThreadLocalUtil;
import com.test.BaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.concurrent.TimeUnit;

/**
 * @author ： kingsvey
 * Created by  E-mail: kingsvey@kunpeng.family
 * Created  Date : 2025/5//18 11:43
 **/

public class TimeObject extends BaseTest {
    private static ThreadLocalUtil<WebDriverWait> waitThreadLocalUtil = new ThreadLocalUtil<WebDriverWait>();
    private static ThreadLocal<WebDriverWait> threadWait = new ThreadLocal<WebDriverWait>();

    public void setWait(WebDriver webDriver){
        waitThreadLocalUtil.setThreadValue( threadWait,  new WebDriverWait( webDriver, BaseConstant.EIGHT ));
    }

    public WebDriverWait getWait(){
        return threadWait.get();
    }

    // 移除threadWait中的值
    public void releaseWait(){
        threadWait.remove();
    }

    // 超时设置
    public void setTimeouts(WebDriver webDriver) {
        if(webDriver != null){
            setWait( webDriver );
            webDriver.manage().window().maximize();
            webDriver.manage().timeouts().implicitlyWait( BaseConstant.TEN, TimeUnit.SECONDS);
            webDriver.manage().timeouts().pageLoadTimeout(BaseConstant.TEN, TimeUnit.SECONDS);
//            webDriver.manage().timeouts().setScriptTimeout( BaseConstant.TEN, TimeUnit.SECONDS );
        }
    }
}
