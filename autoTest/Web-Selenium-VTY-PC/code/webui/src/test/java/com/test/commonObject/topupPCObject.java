package com.test.commonObject;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import java.awt.*;
import java.awt.datatransfer.*;
import java.io.IOException;

import static com.vtyTest.constant.BaseConstant.*;


/**
 * @author ： kingsvey
 * Created by  E-mail: kingsvey@kunpeng.family
 * Created  Date : 2025/5//16 17:56
 **/

@Slf4j
public class topupPCObject extends ElementObject {
    // 充值按钮点击打开充值弹窗页面
    public void topupJumpPageOne(By chargeBtnLocator) throws Exception {
        click(chargeBtnLocator);
        log.info( "PC 首页充值按钮点击操作完成，正确打开充值窗口" );
    }
    // usdt充值34个
    public void topupJumpPageTwo(By usdtChargeBtnLocator,By usdtAmountInputLocator,By topupSubmmitBtnLocator) throws Exception {
        //usdt充值34个成功发起操作
        click(usdtChargeBtnLocator);
        log.info( "USDT充值logo点击进入usdt充值操作页面" );
        sendKeysToInputbox(usdtAmountInputLocator,THIRTYFOURYUAN,THREE);
        log.info( "操作输入34个usdt充值金额" );
        click(topupSubmmitBtnLocator);
        log.info( "34个usdt充值订单发起操作完成" );
    }
    //跳转usdt真实充值操作页进行充值单撤销操作
    public void topupJumpPageThree(By cancelBtnLocator,By cancelNochargeCheckLocator,By cancelConfirmFirstLocator,By cancelConfirmFinalLocator) throws Exception {
        // usdt充值真实操作页面进行撤单4步走
        Thread.sleep(FIVE);
        click(cancelBtnLocator);
        log.info( "usdt充值撤单第1步操作完成" );
        Thread.sleep(ONE);
        click(cancelNochargeCheckLocator);
        log.info( "usdt充值撤单第2步操作完成" );
        Thread.sleep(ONE);
        click(cancelConfirmFirstLocator);
        log.info( "usdt充值撤单第3步操作完成" );
        Thread.sleep(ONE);
        click(cancelConfirmFinalLocator);
        log.info( "usdt充值撤单最后第4步操作完成" );
        Thread.sleep(ONE);
    }
    // 验证失败撤单成功usdt充值单结果
    public void validTopup(By vtyNameOver, By fundEntranceBtnLocator,By latestOrderCopyLocator,By orderAmountLocator,String THIRTYFOURYUAN) throws Exception {
        Thread.sleep(ONE);
        mouseOver(vtyNameOver);
        Thread.sleep(ONE);
        click(fundEntranceBtnLocator);
        Thread.sleep(ONE);
        click(latestOrderCopyLocator);
        // 获取剪贴板内容
        String textOrder = ClipboardUtil.getClipboardText();
        log.info("充值订单号为：{}", textOrder);
        String pageResult = getText(orderAmountLocator);

        if (pageResult.equals( THIRTYFOURYUAN )) {
            log.info( "当前充值金额正确为：", pageResult  );
            log.info("充值单金额{}验证通过", pageResult);

        } else {
            log.info( "当前充值金额实际为：", pageResult  );
            log.info("充值单金额{}验证不通过", pageResult);
        }
    }

    //获取剪贴板中的字符串
    private static class ClipboardUtil {
        public static String getClipboardText() {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            try {
                // 获取剪贴板中的内容
                Transferable contents = clipboard.getContents(null);
                // 检查内容是否支持字符串数据
                if (contents != null && contents.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                    // 提取字符串内容
                    return (String) contents.getTransferData(DataFlavor.stringFlavor);
                }
            } catch (UnsupportedFlavorException | IOException e) {
                e.printStackTrace();
            }
            return null;
        }
    }
}
