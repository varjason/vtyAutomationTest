package com.vtyTest.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;


/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//18 17:18
 **/

//@Attachment("添加附件，如截图或日志文件")
public class ScreenShot{
    private static String screenShotDirPath = System.getProperty("user.dir") + File.separator +"target" + File.separator + "test-output" + File.separator + "errorScreenShot";

    public static void takeScreenShot(WebDriver driver) {
        File screenShotDir = new File(screenShotDirPath);
        if (!screenShotDir.exists() && !screenShotDir.isDirectory()) {
            screenShotDir.mkdirs();
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年-MM月-dd日-HH时-mm分-ss秒SSS");
        String time = simpleDateFormat.format(new Date());
        try {
            File source_file = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);                              // 屏幕截图
            FileUtils.copyFile(source_file, new File(screenShotDirPath + File.separator + time + ".png"));  // 另存截图
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
