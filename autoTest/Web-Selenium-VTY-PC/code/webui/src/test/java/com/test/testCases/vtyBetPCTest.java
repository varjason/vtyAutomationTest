package com.test.testCases;

import com.test.pageObject.vtyBetPCPageObject;
import com.test.pageObject.vtyPCLoginedPageObject;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;

/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//14 17:16
 **/

@Slf4j
public class vtyBetPCTest extends vtyBetPCPageObject {
    @BeforeClass(alwaysRun = true)
    public void setValue() throws IOException {
        super.setValue();
    }

    @Test(groups = {"vtyPCBet"}, alwaysRun = true,  description = "vty PC投注 单关注单")
    public void vtyBetSingle() throws Exception{
//        PC投注 -单关注单-V体育
        // 选择第1个默认直播tab 第1个赛事赔率点击投注
        super.betJumpNewTabPageStepOne();
        // 弹窗跳转确认点击立即投注
        super.betJumpNewTabPageStepTwo();
        //跳转新FB投注标签页操作
        super.betJumpNewTabPageStepThree();
        // 验证单关投注结果
        super.validBet();
    }
}
