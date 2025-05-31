package com.test.pageObject;

import com.test.commonObject.betPCObject;
import com.test.commonObject.topupPCObject;
import com.test.pageLocator.vtyPCLoginLocator;
import com.test.pageLocator.vtyPCTopupLocator;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;

import java.io.IOException;

import static com.vtyTest.constant.BaseConstant.BET_SUCCESS;
import static com.vtyTest.constant.BaseConstant.THIRTYFOURYUAN;

/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//16 17:36
 **/

@Slf4j
public class vtyTopupPCPageObject extends topupPCObject {
    protected By chargeBtnLocator;
    protected By usdtChargeBtnLocator;
    protected By usdtAmountInputLocator;
    protected By topupSubmmitBtnLocator;

    protected By cancelBtnLocator;
    protected By cancelNochargeCheckLocator;
    protected By cancelConfirmFirstLocator;
    protected By cancelConfirmFinalLocator;

    protected By vtyNameOver;
    protected By fundEntranceBtnLocator;
    protected By latestOrderCopyLocator;
    protected By orderAmountLocator;
    // 变量赋值
    public void setValue() throws IOException {
        this.chargeBtnLocator = vtyPCTopupLocator.TOPUP_BUTTON_LOCATOR;
        this.usdtChargeBtnLocator = vtyPCTopupLocator.USDT_CHARGE_BUTTON_LOCATOR;
        this.usdtAmountInputLocator = vtyPCTopupLocator.USDT_CHARGE_AMOUNT_LOCATOR;
        this.topupSubmmitBtnLocator = vtyPCTopupLocator.CHARGE_SUBMMIT_BUTTON_LOCATOR;

        this.cancelBtnLocator = vtyPCTopupLocator.CANCEL_BUTTON_LOCATOR;
        this.cancelNochargeCheckLocator = vtyPCTopupLocator.CONFIRM_NOCHARGE_CHECK_LOCATOR;
        this.cancelConfirmFirstLocator = vtyPCTopupLocator.CANCEL_CONFIRM_BTN_LOCATOR;
        this.cancelConfirmFinalLocator = vtyPCTopupLocator.CANCEL_FINAL_CONFIRM_BTN_LOCATOR;

        this.vtyNameOver = vtyPCTopupLocator.NAMEMOUSE_LOCATOR;
        this.fundEntranceBtnLocator = vtyPCTopupLocator.FUND_ENTRANCE_BTN_LOCATOR;
        this.latestOrderCopyLocator = vtyPCTopupLocator.LATEST_ODERNO_COPY_BTN_LOCATOR;
        this.orderAmountLocator = vtyPCTopupLocator.ORDER_AMOUNT_LOCATOR;
    }
//
    // 已登录用户点击充值按钮进入充值弹窗页面
    public void topupJumpNewTabPageStepOne() throws Exception{
        super.topupJumpPageOne( chargeBtnLocator);
    }

    // usdt充值34个
    public void topupJumpNewTabPageStepTwo() throws Exception{
        super.topupJumpPageTwo( usdtChargeBtnLocator,usdtAmountInputLocator,topupSubmmitBtnLocator);
    }
    //跳转usdt真实充值操作页进行充值单撤销操作
    public void topupJumpNewTabPageStepThree() throws Exception{
        super.topupJumpPageThree( cancelBtnLocator,cancelNochargeCheckLocator,cancelConfirmFirstLocator,cancelConfirmFinalLocator);
    }

    // 验证失败撤单成功usdt充值单结果
    public void validTopup() throws Exception{
        super.validTopup( vtyNameOver, fundEntranceBtnLocator,latestOrderCopyLocator,orderAmountLocator, THIRTYFOURYUAN);
    }
}