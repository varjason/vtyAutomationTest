package com.test.pageObject;

import com.test.commonObject.betPCObject;
import com.test.pageLocator.vtyPCBetLocator;
import com.test.pageLocator.vtyPCLoginLocator;
import com.vtyTest.constant.BaseConstant;
import com.vtyTest.utils.PropertyReader;
import com.test.commonObject.ElementObject;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import static com.vtyTest.constant.BaseConstant.BET_SUCCESS;

/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//16 17:36
 **/

@Slf4j
public class vtyBetPCPageObject extends betPCObject {
    protected By indexOddLocator;
    protected By swipeLiveLocator;
    protected By alertConfirmJumpLocator;

    protected By liveTabfootballLocator;
    protected By liveChatBetLocator;
    protected By betFB_ODDLocator;
    protected By betFB_amountIput_Locator;
    protected By betFB_Submmit_Locator;
    protected By betFB_Result_Locator;

    // 变量赋值
    public void setValue() throws IOException {
        this.liveTabfootballLocator = vtyPCBetLocator.LIVE_FOOTBALL_LOCATOR;
        this.liveChatBetLocator = vtyPCBetLocator.LIVECHAT_BET_LOCATOR;

        this.indexOddLocator = vtyPCBetLocator.INDEX_ODD_LOCATOR;
        this.alertConfirmJumpLocator = vtyPCBetLocator.BET_JUMP_CONFIRM_LOCATOR;
        this.betFB_ODDLocator = vtyPCBetLocator.FBODD_BET_LOCATOR;
        this.betFB_amountIput_Locator = vtyPCBetLocator.BET_AMOUNT_INPUT_LOCATOR;
        this.betFB_Submmit_Locator = vtyPCBetLocator.BET_CONFIRM_LOCATOR;
        this.betFB_Result_Locator = vtyPCBetLocator.BET_RESULT_LOCATOR;
        this.swipeLiveLocator = vtyPCBetLocator.SWIPE_LIVE_LOCATOR;
    }
//
    // 注单跳转打开新标签vty赛事投注页面---首页点击赔率
    public void betJumpNewTabPageStepOne() throws Exception{
        super.betJumpPageOne( liveTabfootballLocator,liveChatBetLocator,indexOddLocator);
    }

    // 注单跳转打开新标签vty赛事投注页面---跳转确认弹窗点击跳转
    public void betJumpNewTabPageStepTwo() throws Exception{
        super.betJumpPageTwo( swipeLiveLocator,alertConfirmJumpLocator);
    }
    //新FB标签页面真实投注-单关操作
    public void betJumpNewTabPageStepThree() throws Exception{
        super.betJumpPageThree( betFB_ODDLocator,betFB_amountIput_Locator,betFB_Submmit_Locator);
    }

    //单关真实投注结果校验
    public void validBet() throws Exception{
        super.validBet( betFB_Result_Locator,BET_SUCCESS);
    }
}