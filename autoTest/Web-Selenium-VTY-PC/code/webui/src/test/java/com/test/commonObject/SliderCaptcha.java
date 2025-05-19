package com.test.commonObject;
import com.aventstack.extentreports.ExtentTest;
import com.test.BaseTest;
import com.test.pageLocator.vtyPCLoginLocator;
import nu.pattern.OpenCV;
import org.opencv.core.*;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.chrome.ChromeDriver;
import lombok.extern.slf4j.Slf4j;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.awt.Color;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.io.IOUtils;

import static com.vtyTest.constant.BaseConstant.TEN;
import static org.opencv.imgcodecs.Imgcodecs.imread;


public class SliderCaptcha extends LoginObject {
    static {
        OpenCV.loadLocally();
    }
    public static  void  SliderPass()  throws Exception {
        driver.manage().timeouts().implicitlyWait(TEN, TimeUnit.SECONDS);
        // Simulate sleep
        Thread.sleep(10000);
        int retryCount = 0;
        int maxRetries = 5;
        while (retryCount < maxRetries) {
            retryCount++;
            // Get two images
            // 定位目标元素slice bg图片
            WebElement element_s = driver.findElement(vtyPCLoginLocator.SLICE_BG_LOCATOR);
            // 获取 background-image 属性值
            String backgroundImage_s = element_s.getCssValue("background-image");
            // 提取 URL 地址
            Pattern pattern_s = Pattern.compile("url\\(\"(.*?)\"\\)");
            Matcher matcher_s = pattern_s.matcher(backgroundImage_s);
            String url_s = "";
            if (matcher_s.find()) {
                url_s = matcher_s.group(1);
            }
            // 输出结果
            System.out.println("Background image URL_s: " + url_s);

            // 定位目标元素slice bg图片
            WebElement element_b = driver.findElement(vtyPCLoginLocator.BG_LOCATOR);
            // 获取 background-image _b属性值
            String backgroundImage_b = element_b.getCssValue("background-image");
            // 提取 URL 地址
            Pattern pattern_b = Pattern.compile("url\\(\"(.*?)\"\\)");
            Matcher matcher_b = pattern_b.matcher(backgroundImage_b);
            String url_b = "";
            if (matcher_b.find()) {
                url_b = matcher_b.group(1);
            }
            // 输出结果
            System.out.println("Background image URL_b: " + url_b);

            // 设置 User-Agent 请求头，确保没有非法字符
            String userAgent = "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) " +
                    "AppleWebKit/605.1.15 (KHTML, like Gecko) " +
                    "Version/16.6 Mobile/15E148 Safari/604.1";
            // 移除控制字符
            userAgent = userAgent.replaceAll("[\\r\\n]", "");
//            connection.setRequestProperty("User-Agent", userAgent);
//            String userAgent = "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1\n";

            byte[] data_s = downloadImage(url_s, userAgent);
            byte[] data_b = downloadImage(url_b, userAgent);

            // Save images
            try (FileOutputStream fos = new FileOutputStream("pic_s.png")) {
                fos.write(data_s);
            }
            try (FileOutputStream fos = new FileOutputStream("pic_b.png")) {
                fos.write(data_b);
            }

            // Read images using ImageIO

//            BufferedImage simg = ImageIO.read(Files.newInputStream(Paths.get("pic_s.png")));
//            BufferedImage bimg = ImageIO.read(Files.newInputStream(Paths.get("pic_b.png")));

            // Convert to grayscale
//            BufferedImage s_img = new BufferedImage(simg.getWidth(), simg.getHeight(), BufferedImage.TYPE_BYTE_GRAY);
//            for (int x = 0; x < simg.getWidth(); x++) {
//                for (int y = 0; y < simg.getHeight(); y++) {
//                    Color color = new Color(simg.getRGB(x, y));
//                    int gray = (int)(color.getRed() * 0.299 + color.getGreen() * 0.587 + color.getBlue() * 0.114);
//                    s_img.setRGB(x, y, new Color(gray, gray, gray).getRGB());
//                }
//            }
//
//            BufferedImage b_img = new BufferedImage(bimg.getWidth(), bimg.getHeight(), BufferedImage.TYPE_BYTE_GRAY);
//            for (int x = 0; x < bimg.getWidth(); x++) {
//                for (int y = 0; y < bimg.getHeight(); y++) {
//                    Color color = new Color(bimg.getRGB(x, y));
//                    int gray = (int)(color.getRed() * 0.299 + color.getGreen() * 0.587 + color.getBlue() * 0.114);
//                    b_img.setRGB(x, y, new Color(gray, gray, gray).getRGB());
//                }
//            }
//
//            // Save grayscale images
//            ImageIO.write(s_img, "png", new File("hui_simg.png"));
//            ImageIO.write(b_img, "png", new File("hui_bimg.png"));

            // 读取背景图和滑块图
//            Mat background = Imgcodecs.imread("hui_bimg.png", Imgcodecs.IMREAD_GRAYSCALE);
//            Mat slider = Imgcodecs.imread("hui_simg.png", Imgcodecs.IMREAD_GRAYSCALE);

            Mat background = Imgcodecs.imread("pic_b.png");
            Mat slider = Imgcodecs.imread("pic_s.png");
            // 检查图像是否成功加载
                if (background.empty() || slider.empty()) {
                    System.out.println("无法加载图像，请检查文件路径。");
                    return;
                }

                // 转换为灰度图
                Mat bgGray = new Mat();
                Mat sliderGray = new Mat();
                Imgproc.cvtColor(background, bgGray, Imgproc.COLOR_BGR2GRAY);
                Imgproc.cvtColor(slider, sliderGray, Imgproc.COLOR_BGR2GRAY);

// 应用高斯模糊
                Imgproc.GaussianBlur(bgGray, bgGray, new Size(3, 3), 0);
                Imgproc.GaussianBlur(sliderGray, sliderGray, new Size(3, 3), 0);

// 应用Canny边缘检测
                Mat bgEdge = new Mat();
                Mat sliderEdge = new Mat();
                Imgproc.Canny(bgGray, bgEdge, 50, 150);
                Imgproc.Canny(sliderGray, sliderEdge, 50, 150);

                // 创建结果矩阵
                int resultCols = background.cols() - slider.cols() + 1;
                int resultRows = background.rows() - slider.rows() + 1;
//            Mat result = new Mat(resultRows, resultCols, CvType.CV_32FC1);

                // 执行模板匹配
//            Imgproc.matchTemplate(background, slider, result, Imgproc.TM_CCOEFF_NORMED);
                Mat result = new Mat();
                int matchMethod = Imgproc.TM_CCOEFF_NORMED;
                Imgproc.matchTemplate(bgEdge, sliderEdge, result, matchMethod);
//            Imgproc.Canny(bgEdge, sliderEdge, result, matchMethod);

                // 归一化结果
//            Core.normalize(result, result, 0, 1, Core.NORM_MINMAX, -1, new Mat());

                // 找到最佳匹配位置
                Core.MinMaxLocResult mmr = Core.minMaxLoc(result);
                Point matchLoc = mmr.maxLoc;

//            double moveDistance = matchLoc.x;

                // 输出匹配位置的 x  y坐标
                int x = (int) matchLoc.x;
                int y = (int) matchLoc.y;

//            System.out.println("滑块需要移动的距离 x：" + x);

                System.out.println("匹配位置：x = " + matchLoc.x + ", y = " + matchLoc.y);

//            绘制匹配结果
                Imgproc.rectangle(background, matchLoc, new Point(matchLoc.x + slider.cols(), matchLoc.y + slider.rows()), new Scalar(0, 255, 0), 2);
                Imgcodecs.imwrite("match_result.png", background);
                // 滑块移动操作（示例，需根据实际情况调整）
//            int sliderWidth = slider.cols();
                // 计算滑块需要移动的距离
                int moveDistance = (int) matchLoc.x;
//            根据需要调整 moveDistance，例如加上滑块宽度3/4
//            moveDistance += (int) (sliderWidth / 1.2);
//            moveDistance += (int) (sliderWidth * 0.8);
                WebElement ele = driver.findElement(vtyPCLoginLocator.SLICE_BT_LOCATOR);
                // Instantiate Actions
                Actions action = new Actions(driver);
                // Drag the slider
                Thread.sleep(1000);
//            action.dragAndDropBy(ele, x, 0).perform();
                System.out.println("匹配实际滑动距离位置：moveDistance = " + moveDistance);
//            action.clickAndHold(ele).moveByOffset(moveDistance, 0).release().perform();
                if (ele.isDisplayed() && ele.getSize().getHeight() > 0 && ele.getSize().getWidth() > 0) {
                    action.clickAndHold(ele).perform();
                    action.moveByOffset((int) (moveDistance * 0.6), 0).pause(Duration.ofMillis(200)).perform();
                    action.moveByOffset((int) (moveDistance * 0.3), 0).pause(Duration.ofMillis(100)).perform();
                    action.moveByOffset((int) (moveDistance * 0.1), 0).pause(Duration.ofMillis(100)).perform();
                    action.release().perform();

                    System.out.println("滑块验证码窗口操作完成");
                    // Locate success message
                    Thread.sleep(1000);

//                String text = driver.findElement(vtyPCLoginLocator.SLICE_TEXT_LOCATOR).getText();
                    WebElement eleAD = driver.findElement(vtyPCLoginLocator.SLICE_TEXT_LOCATOR);
//                if (text.contains("今日不再提示")) {
                    if (eleAD.isEnabled()) {
                        System.out.println("PC 滑块图片操作验证通过");
                        break;
                    }
                } else {
                    // 处理元素不可见或尺寸为零的情况
                    System.out.println("PC 处理元素不可见或尺寸为零");
                    break;
                }
                      }
        if (retryCount == maxRetries) {
            System.out.println("滑块识别失败，达到最大重试次数");
        }
    }
    private static byte[] downloadImage(String urlString, String userAgent) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestProperty("User-Agent", userAgent);
        InputStream inputStream = connection.getInputStream();
        byte[] data = IOUtils.toByteArray(inputStream);

        return data.clone();
    }

    private static class Scalar extends org.opencv.core.Scalar {
        public Scalar(int i, int i1, int i2) {
            super(i,i1,i2);
        }
    }
}