package com.test.testCases;

import com.vty.constant.BaseConstant;
import com.test.commonObject.ElementObject;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;


/**
 * @author ： kingsvey
 * Created by  E-mail: kingsvey@kunpeng.family
 * Created  Date : 2025/4/25 19:56
 **/
@Slf4j
public class BaiduTest extends ElementObject {
    @Test(groups = "baiduTest", description = "访问百度")
    public void  openBaidu() throws Exception {
        super.openPage( "https://www.baidu.com", "百度", "百度一下，你就知道" );
        By id = By.id( "kw" );
        sendKeysToInputbox( id, "selenium" );
        Thread.sleep( BaseConstant.THREE_THOUSANG );
    }
}
