package com.test.testCases;

import com.hand.constant.BaseConstant;
import com.test.pageObject.HrmsQueryPageObject;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Connection;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;

/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//14 17:16
 **/

@Slf4j
public class HrmsQueryTest extends HrmsQueryPageObject {
    @BeforeClass(alwaysRun = true)
    public void setValue() throws IOException {
        super.setValue();
    }

    @Test(groups = {"hrmsQuery"}, description = "Hrms查询")
    public void queryEmployeeInfo() throws Exception{
        Boolean ifMenuExists = super.openQueryPage();
        if (ifMenuExists){
            super.queryByName();
            HashMap<String, String> record = super.markRecordRed();
            super.validQuery( record );
            Thread.sleep( BaseConstant.THREE_THOUSANG );
        }
    }
}
