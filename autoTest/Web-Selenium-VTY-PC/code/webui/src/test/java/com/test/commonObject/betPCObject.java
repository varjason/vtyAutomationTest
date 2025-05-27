package com.test.commonObject;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;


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
    public void betJumpPageTwo(By alertConfirmJumpLocator) throws Exception {
        click(alertConfirmJumpLocator);
        log.info( "立即投注弹窗页确认操作成功完成" );
    }
}
