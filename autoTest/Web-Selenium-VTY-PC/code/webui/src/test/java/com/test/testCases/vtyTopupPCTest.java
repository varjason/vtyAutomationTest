package com.test.testCases;

import com.test.pageObject.vtyBetPCPageObject;
import com.test.pageObject.vtyTopupPCPageObject;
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
public class vtyTopupPCTest extends vtyTopupPCPageObject {
    @BeforeClass(alwaysRun = true)
    public void setValue() throws IOException {
        super.setValue();
    }

    @Test(groups = {"vtyTopupPCTest"}, alwaysRun = true,  description = "vty PC充值发起后 撤销该充值查看充值记录测试场景")
    public void vtyTopupCancelCheck() throws Exception{
//        PC充值 -充值发起订单
        // 选择第1个默认发起充值订单
        super.topupJumpNewTabPageStepOne();
        // 充值订单撤销
        super.topupJumpNewTabPageStepTwo();
        //资金记录列表
        super.topupJumpNewTabPageStepThree();
        // 充值撤销失败订单验证
        super.validTopup();
    }
}
