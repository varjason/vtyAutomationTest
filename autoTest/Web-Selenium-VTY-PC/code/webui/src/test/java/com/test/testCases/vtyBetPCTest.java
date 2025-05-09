//package com.test.testCases;
//
//import com.vty.constant.BaseConstant;
//import com.test.pageObject.vtyQueryPageObject;
//import lombok.extern.slf4j.Slf4j;
//import org.jsoup.Connection;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//
//import java.io.IOException;
//import java.util.HashMap;
//
///**
// * @author ： kingsvey
// * Created by  E-mail: kingsvey@kunpeng.family
// * Created  Date : 2025/5//14 17:16
// **/
//
//@Slf4j
//public class vtyQueryTest extends vtyQueryPageObject {
//    @BeforeClass(alwaysRun = true)
//    public void setValue() throws IOException {
//        super.setValue();
//    }
//
//    @Test(groups = {"vtyQuery"}, description = "vty查询")
//    public void queryEmployeeInfo() throws Exception{
//        Boolean ifMenuExists = super.openQueryPage();
//        if (ifMenuExists){
//            super.queryByName();
//            HashMap<String, String> record = super.markRecordRed();
//            super.validQuery( record );
//            Thread.sleep( BaseConstant.THREE_THOUSANG );
//        }
//    }
//}
