/*
   Licensed to the Apache Software Foundation (ASF) under one or more
   contributor license agreements.  See the NOTICE file distributed with
   this work for additional information regarding copyright ownership.
   The ASF licenses this file to You under the Apache License, Version 2.0
   (the "License"); you may not use this file except in compliance with
   the License.  You may obtain a copy of the License at

       http://www.apache.org/licenses/LICENSE-2.0

   Unless required by applicable law or agreed to in writing, software
   distributed under the License is distributed on an "AS IS" BASIS,
   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   See the License for the specific language governing permissions and
   limitations under the License.
*/
var showControllersOnly = false;
var seriesFilter = "";
var filtersOnlySampleSeries = true;

/*
 * Add header in statistics table to group metrics by category
 * format
 *
 */
function summaryTableHeader(header) {
    var newRow = header.insertRow(-1);
    newRow.className = "tablesorter-no-sort";
    var cell = document.createElement('th');
    cell.setAttribute("data-sorter", false);
    cell.colSpan = 1;
    cell.innerHTML = "Requests";
    newRow.appendChild(cell);

    cell = document.createElement('th');
    cell.setAttribute("data-sorter", false);
    cell.colSpan = 3;
    cell.innerHTML = "Executions";
    newRow.appendChild(cell);

    cell = document.createElement('th');
    cell.setAttribute("data-sorter", false);
    cell.colSpan = 7;
    cell.innerHTML = "Response Times (ms)";
    newRow.appendChild(cell);

    cell = document.createElement('th');
    cell.setAttribute("data-sorter", false);
    cell.colSpan = 1;
    cell.innerHTML = "Throughput";
    newRow.appendChild(cell);

    cell = document.createElement('th');
    cell.setAttribute("data-sorter", false);
    cell.colSpan = 2;
    cell.innerHTML = "Network (KB/sec)";
    newRow.appendChild(cell);
}

/*
 * Populates the table identified by id parameter with the specified data and
 * format
 *
 */
function createTable(table, info, formatter, defaultSorts, seriesIndex, headerCreator) {
    var tableRef = table[0];

    // Create header and populate it with data.titles array
    var header = tableRef.createTHead();

    // Call callback is available
    if(headerCreator) {
        headerCreator(header);
    }

    var newRow = header.insertRow(-1);
    for (var index = 0; index < info.titles.length; index++) {
        var cell = document.createElement('th');
        cell.innerHTML = info.titles[index];
        newRow.appendChild(cell);
    }

    var tBody;

    // Create overall body if defined
    if(info.overall){
        tBody = document.createElement('tbody');
        tBody.className = "tablesorter-no-sort";
        tableRef.appendChild(tBody);
        var newRow = tBody.insertRow(-1);
        var data = info.overall.data;
        for(var index=0;index < data.length; index++){
            var cell = newRow.insertCell(-1);
            cell.innerHTML = formatter ? formatter(index, data[index]): data[index];
        }
    }

    // Create regular body
    tBody = document.createElement('tbody');
    tableRef.appendChild(tBody);

    var regexp;
    if(seriesFilter) {
        regexp = new RegExp(seriesFilter, 'i');
    }
    // Populate body with data.items array
    for(var index=0; index < info.items.length; index++){
        var item = info.items[index];
        if((!regexp || filtersOnlySampleSeries && !info.supportsControllersDiscrimination || regexp.test(item.data[seriesIndex]))
                &&
                (!showControllersOnly || !info.supportsControllersDiscrimination || item.isController)){
            if(item.data.length > 0) {
                var newRow = tBody.insertRow(-1);
                for(var col=0; col < item.data.length; col++){
                    var cell = newRow.insertCell(-1);
                    cell.innerHTML = formatter ? formatter(col, item.data[col]) : item.data[col];
                }
            }
        }
    }

    // Add support of columns sort
    table.tablesorter({sortList : defaultSorts});
}

$(document).ready(function() {

    // Customize table sorter default options
    $.extend( $.tablesorter.defaults, {
        theme: 'blue',
        cssInfoBlock: "tablesorter-no-sort",
        widthFixed: true,
        widgets: ['zebra']
    });

    var data = {"OkPercent": 69.16666666666667, "KoPercent": 30.833333333333332};
    var dataset = [
        {
            "label" : "FAIL",
            "data" : data.KoPercent,
            "color" : "#FF6347"
        },
        {
            "label" : "PASS",
            "data" : data.OkPercent,
            "color" : "#9ACD32"
        }];
    $.plot($("#flot-requests-summary"), dataset, {
        series : {
            pie : {
                show : true,
                radius : 1,
                label : {
                    show : true,
                    radius : 3 / 4,
                    formatter : function(label, series) {
                        return '<div style="font-size:8pt;text-align:center;padding:2px;color:white;">'
                            + label
                            + '<br/>'
                            + Math.round10(series.percent, -2)
                            + '%</div>';
                    },
                    background : {
                        opacity : 0.5,
                        color : '#000'
                    }
                }
            }
        },
        legend : {
            show : true
        }
    });

    // Creates APDEX table
    createTable($("#apdexTable"), {"supportsControllersDiscrimination": true, "overall": {"data": [0.5291666666666667, 500, 1500, "Total"], "isController": false}, "titles": ["Apdex", "T (Toleration threshold)", "F (Frustration threshold)", "Label"], "items": [{"data": [1.0, 500, 1500, "kingsvey22-资金调整审核-待审核订单查询"], "isController": false}, {"data": [1.0, 500, 1500, "kingsvey11-资金调整审核-1审通过"], "isController": false}, {"data": [1.0, 500, 1500, "kingsvey22-资金调整审核-2审通过"], "isController": false}, {"data": [0.0, 500, 1500, "V体育平台-会员登录-充值订单-kingsvey"], "isController": true}, {"data": [1.0, 500, 1500, "V体育平台-会员资金调整审核-1审"], "isController": true}, {"data": [1.0, 500, 1500, "kingsvey11-资金调整审核-待审核订单查询"], "isController": false}, {"data": [1.0, 500, 1500, "V体育平台-会员资金调整审核-2审"], "isController": true}, {"data": [0.1, 500, 1500, "V体育平台-游戏上下分-会员客户端转入"], "isController": true}, {"data": [0.0, 500, 1500, "kingsvey-会员-usdt充值"], "isController": false}, {"data": [0.8, 500, 1500, "accountToken-游戏下分-会员客户端转入"], "isController": false}, {"data": [0.1, 500, 1500, "V体育平台-后台用户登录-资金调整add-kingsvey"], "isController": true}, {"data": [0.1, 500, 1500, "V体育平台-会员kingsvey11-DB棋牌-转入"], "isController": true}, {"data": [1.0, 500, 1500, "V体育平台-代理后台-代理代存加额"], "isController": true}, {"data": [0.1, 500, 1500, "V体育平台-后台用户登录-游戏上分-kingsvey11-DB棋牌"], "isController": true}, {"data": [0.0, 500, 1500, "V体育平台-会员充值"], "isController": true}, {"data": [1.0, 500, 1500, "kingsvey-资金调整-会员额度调整-会员余额查询"], "isController": false}, {"data": [0.85, 500, 1500, "kingsvey-会员-银联充值"], "isController": false}, {"data": [0.1, 500, 1500, "V体育平台-会员资金调整"], "isController": true}, {"data": [0.2, 500, 1500, "kingsvey-资金调整-会员额度调整-新增发起完成"], "isController": false}, {"data": [0.15, 500, 1500, "accountToken-游戏上分-会员客户端转入"], "isController": false}]}, function(index, item){
        switch(index){
            case 0:
                item = item.toFixed(3);
                break;
            case 1:
            case 2:
                item = formatDuration(item);
                break;
        }
        return item;
    }, [[0, 0]], 3);

    // Create statistics table
    createTable($("#statisticsTable"), {"supportsControllersDiscrimination": true, "overall": {"data": ["Total", 120, 37, 30.833333333333332, 257.0166666666667, 95, 1348, 135.0, 435.40000000000003, 1099.0999999999972, 1306.8399999999983, 21.695895859699874, 26.653747062014105, 14.485117971433738], "isController": false}, "titles": ["Label", "#Samples", "FAIL", "Error %", "Average", "Min", "Max", "Median", "90th pct", "95th pct", "99th pct", "Transactions/s", "Received", "Sent"], "items": [{"data": ["kingsvey22-资金调整审核-待审核订单查询", 10, 0, 0.0, 137.6, 123, 168, 128.0, 167.1, 168.0, 168.0, 8.620689655172413, 20.735115840517242, 6.4570985991379315], "isController": false}, {"data": ["kingsvey11-资金调整审核-1审通过", 10, 0, 0.0, 133.5, 112, 189, 120.0, 188.9, 189.0, 189.0, 8.583690987124463, 1.953125, 7.024543991416309], "isController": false}, {"data": ["kingsvey22-资金调整审核-2审通过", 10, 0, 0.0, 142.39999999999998, 109, 230, 123.0, 229.1, 230.0, 230.0, 8.223684210526315, 1.8712093955592106, 6.7218981291118425], "isController": false}, {"data": ["V体育平台-会员登录-充值订单-kingsvey", 10, 10, 100.0, 1144.6, 459, 2233, 1083.0, 2171.0, 2233.0, 2233.0, 4.166666666666667, 3.990885416666667, 4.150390625], "isController": true}, {"data": ["V体育平台-会员资金调整审核-1审", 10, 0, 0.0, 259.5, 234, 321, 248.0, 319.8, 321.0, 321.0, 7.751937984496124, 16.200339147286822, 12.203246124031008], "isController": true}, {"data": ["kingsvey11-资金调整审核-待审核订单查询", 10, 0, 0.0, 126.0, 118, 136, 126.0, 135.7, 136.0, 136.0, 8.818342151675484, 16.422439925044092, 6.665426587301588], "isController": false}, {"data": ["V体育平台-会员资金调整审核-2审", 10, 0, 0.0, 280.0, 240, 355, 264.5, 354.2, 355.0, 355.0, 7.468259895444362, 19.662528005974607, 11.698328976848394], "isController": true}, {"data": ["V体育平台-游戏上下分-会员客户端转入", 20, 16, 80.0, 307.5, 192, 660, 243.0, 646.9000000000003, 660.0, 660.0, 14.587892049598834, 11.127541484318016, 10.057667760758571], "isController": true}, {"data": ["kingsvey-会员-usdt充值", 10, 10, 100.0, 738.0, 343, 1348, 700.0, 1324.9, 1348.0, 1348.0, 7.4183976261127595, 3.0724047199554896, 3.6222644658753707], "isController": false}, {"data": ["accountToken-游戏下分-会员客户端转入", 10, 2, 20.0, 125.89999999999999, 95, 204, 111.5, 200.70000000000002, 204.0, 204.0, 8.149959250203748, 3.1230898533007334, 2.8174663814180927], "isController": false}, {"data": ["V体育平台-后台用户登录-资金调整add-kingsvey", 10, 8, 80.0, 537.5999999999999, 510, 584, 529.0, 582.0, 584.0, 584.0, 6.361323155216285, 49.31454258110687, 10.411696882951654], "isController": true}, {"data": ["V体育平台-会员kingsvey11-DB棋牌-转入", 20, 18, 90.0, 154.3, 116, 373, 131.5, 350.3000000000005, 373.0, 373.0, 16.406890894175554, 4.0985182526661195, 12.86595057424118], "isController": true}, {"data": ["V体育平台-代理后台-代理代存加额", 30, 0, 0.0, 400.7, 378, 436, 395.0, 435.40000000000003, 436.0, 436.0, 21.337126600284492, 6.33445945945946, 16.315400515647227], "isController": true}, {"data": ["V体育平台-后台用户登录-游戏上分-kingsvey11-DB棋牌", 10, 9, 90.0, 154.29999999999998, 116, 373, 131.5, 350.30000000000007, 373.0, 373.0, 8.196721311475411, 2.047579405737705, 6.427702356557377], "isController": true}, {"data": ["V体育平台-会员充值", 10, 10, 100.0, 1144.6, 459, 2233, 1083.0, 2171.0, 2233.0, 2233.0, 4.166666666666667, 3.990885416666667, 4.150390625], "isController": true}, {"data": ["kingsvey-资金调整-会员额度调整-会员余额查询", 10, 0, 0.0, 392.69999999999993, 368, 410, 393.5, 410.0, 410.0, 410.0, 7.027406886858748, 52.621140416373855, 5.119575720309205], "isController": false}, {"data": ["kingsvey-会员-银联充值", 10, 0, 0.0, 406.6, 95, 1152, 98.5, 1148.9, 1152.0, 1152.0, 8.680555555555555, 4.719204372829862, 4.408094618055556], "isController": false}, {"data": ["V体育平台-会员资金调整", 10, 8, 80.0, 537.5999999999999, 510, 584, 529.0, 582.0, 584.0, 584.0, 6.361323155216285, 49.31454258110687, 10.411696882951654], "isController": true}, {"data": ["kingsvey-资金调整-会员额度调整-新增发起完成", 10, 8, 80.0, 144.9, 131, 174, 141.0, 172.0, 174.0, 174.0, 8.532423208191126, 2.254759492320819, 7.749173421501707], "isController": false}, {"data": ["accountToken-游戏上分-会员客户端转入", 10, 8, 80.0, 181.6, 97, 544, 107.5, 532.0, 544.0, 544.0, 8.361204013377925, 3.173828125, 2.874163879598662], "isController": false}]}, function(index, item){
        switch(index){
            // Errors pct
            case 3:
                item = item.toFixed(2) + '%';
                break;
            // Mean
            case 4:
            // Mean
            case 7:
            // Median
            case 8:
            // Percentile 1
            case 9:
            // Percentile 2
            case 10:
            // Percentile 3
            case 11:
            // Throughput
            case 12:
            // Kbytes/s
            case 13:
            // Sent Kbytes/s
                item = item.toFixed(2);
                break;
        }
        return item;
    }, [[0, 0]], 0, summaryTableHeader);

    // Create error table
    createTable($("#errorsTable"), {"supportsControllersDiscrimination": false, "titles": ["Type of error", "Number of errors", "% in errors", "% in all samples"], "items": [{"data": ["Test failed: text expected to contain /&quot;处理成功&quot;/", 8, 21.62162162162162, 6.666666666666667], "isController": false}, {"data": ["Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 17, 45.945945945945944, 14.166666666666666], "isController": false}, {"data": ["Test failed: text expected to contain /SUCCESS/", 10, 27.027027027027028, 8.333333333333334], "isController": false}, {"data": ["Test failed: text expected something using /&quot;处理成功&quot;/\\tTest failed: text expected something using /失败: 有处理中的订单/\\t", 2, 5.405405405405405, 1.6666666666666667], "isController": false}]}, function(index, item){
        switch(index){
            case 2:
            case 3:
                item = item.toFixed(2) + '%';
                break;
        }
        return item;
    }, [[1, 1]]);

        // Create top5 errors by sampler
    createTable($("#top5ErrorsBySamplerTable"), {"supportsControllersDiscrimination": false, "overall": {"data": ["Total", 120, 37, "Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 17, "Test failed: text expected to contain /SUCCESS/", 10, "Test failed: text expected to contain /&quot;处理成功&quot;/", 8, "Test failed: text expected something using /&quot;处理成功&quot;/\\tTest failed: text expected something using /失败: 有处理中的订单/\\t", 2, "", ""], "isController": false}, "titles": ["Sample", "#Samples", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors"], "items": [{"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["kingsvey-会员-usdt充值", 10, 10, "Test failed: text expected to contain /SUCCESS/", 10, "", "", "", "", "", "", "", ""], "isController": false}, {"data": ["accountToken-游戏下分-会员客户端转入", 10, 2, "Test failed: text expected something using /&quot;处理成功&quot;/\\tTest failed: text expected something using /失败: 有处理中的订单/\\t", 2, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": ["V体育平台-会员kingsvey11-DB棋牌-转入", 10, 9, "Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 9, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["kingsvey-资金调整-会员额度调整-新增发起完成", 10, 8, "Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 8, "", "", "", "", "", "", "", ""], "isController": false}, {"data": ["accountToken-游戏上分-会员客户端转入", 10, 8, "Test failed: text expected to contain /&quot;处理成功&quot;/", 8, "", "", "", "", "", "", "", ""], "isController": false}]}, function(index, item){
        return item;
    }, [[0, 0]], 0);

});
