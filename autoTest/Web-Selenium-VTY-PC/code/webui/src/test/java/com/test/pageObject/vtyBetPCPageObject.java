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

/**
 * @Author ： kingsvey
 * @Email: kingsvey@kunpeng.family
 * @DATE : 2025/5//16 17:36
 **/

//@Slf4j
//public class vtyQueryPageObject extends ElementObject {
//    protected String employeeInfoUrl;
//    protected String employeeQueryMenu;
//    protected String inputUsername;
//    protected String employeeInfoUrlKey = "vty.employeeQueryUrl";
//    protected String employeeQueryMenuKey = "vty.employeeQueryMenu";
//    protected String inputUsernameKey = "vty.inputUsername";
//
//    // 变量赋值
//    public void setValue() throws IOException {
//        this.employeeInfoUrl = PropertyReader.getValue( employeeInfoUrlKey );
//        this.inputUsername = PropertyReader.getValue( inputUsernameKey );
//        this.employeeQueryMenu = PropertyReader.getValue( employeeQueryMenuKey );
//    }
//
//    // 打开查询页面
//    public Boolean openQueryPage(){
//        return super.openPage( employeeInfoUrl, employeeQueryMenu, vtyQueryLocator.QUERY_MENU_LOCATOR, employeeQueryMenu);
//    }
//
//    // 输入员工姓名进行查找
//    public void queryByName() throws Exception{
//        driver.switchTo().frame( "container" );
//        sendKeysToInputbox( vtyQueryLocator.QUERY_NAME_LOCATOR, inputUsername );
//        click( vtyQueryLocator.QUERY_BTN_LOCATOR, BaseConstant.TWO_THOUSANG );
//    }
//
//    // 将查找出的记录标红
//    public HashMap<String, String> markRecordRed() throws Exception{
//        HashMap<String, String> record = new HashMap<String, String>();
//        String employee_name;
//        String employee_number;
//        WebElement nextPage = null;
//        do {
//            WebElement tbody = locatedElement( vtyQueryLocator.QUERY_TBODY_LOCATOR);
//            List<WebElement> rows = tbody.findElements( vtyQueryLocator.QUERY_ROWS_LOCATOR);
//            if (!rows.isEmpty()){
//                // 移除标题行
//                rows.remove(0);
//                // 遍历当前页员工信息明细行
//                for (WebElement row: rows){
//                    employee_number = row.findElement( vtyQueryLocator.QUERY_EMPLOYEE_NUMBER_ROW_LOCATOR).getText();
//                    employee_name = row.findElement( vtyQueryLocator.QUERY_EMPLOYEE_NAME_ROW_LOCATOR).getAttribute( "text" );
//                    if (employee_number.equals( jedis.get( "employee_number" ) ) &&
//                            employee_name.equals( jedis.get("employee_name" ))){
//                        record.put( "employee_number", employee_number );
//                        record.put( "employee_name", employee_name );
//                        // 标红此记录
//                        ((JavascriptExecutor) driver).executeScript( "arguments[0].style.background = '#F5B7B1'", row );
//                        break;
//                    }
//                }
//                // 若有记录，则退出do-while循环
//                if (!record.isEmpty()){
//                    break;
//                }else{
//                    // 点击下一页
//                    nextPage = locatedElement( vtyQueryLocator.QUERY_NEXT_PAGE_LOCATOR);
//                    nextPage.click();
//                }
//            }
//        }while ( nextPage != null);
//        return record;
//    }
//
//    // 验证查询是否正确
//    public void validQuery(HashMap<String, String> record){
//        try {
//            Assert.assertNotNull( record );
//            log.info("员工信息查询成功");
//        }catch ( AssertionError e ){
//            log.info("员工信息查询失败");
//        }
//    }
//}

@Slf4j
public class vtyBetPCPageObject extends betPCObject {
    protected By indexOddLocator;
    protected By alertConfirmJumpLocator;

    protected By liveTabfootballLocator;
    protected By liveChatBetLocator;
//    protected String inputUsername;
//    protected String employeeInfoUrlKey = "vty.employeeQueryUrl";
    // 变量赋值
    public void setValue() throws IOException {
        this.liveTabfootballLocator = vtyPCBetLocator.LIVE_FOOTBALL_LOCATOR;
        this.liveChatBetLocator = vtyPCBetLocator.LIVECHAT_BET_LOCATOR;

        this.indexOddLocator = vtyPCBetLocator.INDEX_ODD_LOCATOR;
        this.alertConfirmJumpLocator = vtyPCBetLocator.BET_JUMP_CONFIRM_LOCATOR;

    }
//
    // 注单跳转打开新标签vty赛事投注页面---首页点击赔率
    public void betJumpNewTabPageStepOne() throws Exception{
        super.betJumpPageOne( liveTabfootballLocator,liveChatBetLocator,indexOddLocator);
    }

    // 注单跳转打开新标签vty赛事投注页面---跳转确认弹窗点击跳转
    public void betJumpNewTabPageStepTwo() throws Exception{
        super.betJumpPageTwo( alertConfirmJumpLocator);
    }
//
//    // 输入员工姓名进行查找
//    public void queryByName() throws Exception{
//        driver.switchTo().frame( "container" );
//        sendKeysToInputbox( vtyQueryLocator.QUERY_NAME_LOCATOR, inputUsername );
//        click( vtyQueryLocator.QUERY_BTN_LOCATOR, BaseConstant.TWO_THOUSANG );
//    }
//    }
}