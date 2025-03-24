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

    var data = {"OkPercent": 63.333333333333336, "KoPercent": 36.666666666666664};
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
    createTable($("#apdexTable"), {"supportsControllersDiscrimination": true, "overall": {"data": [0.49375, 500, 1500, "Total"], "isController": false}, "titles": ["Apdex", "T (Toleration threshold)", "F (Frustration threshold)", "Label"], "items": [{"data": [1.0, 500, 1500, "kingsvey22-资金调整审核-待审核订单查询"], "isController": false}, {"data": [0.9, 500, 1500, "kingsvey11-资金调整审核-1审通过"], "isController": false}, {"data": [1.0, 500, 1500, "kingsvey22-资金调整审核-2审通过"], "isController": false}, {"data": [0.0, 500, 1500, "V体育平台-会员登录-充值订单-kingsvey"], "isController": true}, {"data": [0.9, 500, 1500, "V体育平台-会员资金调整审核-1审"], "isController": true}, {"data": [1.0, 500, 1500, "kingsvey11-资金调整审核-待审核订单查询"], "isController": false}, {"data": [1.0, 500, 1500, "V体育平台-会员资金调整审核-2审"], "isController": true}, {"data": [0.05, 500, 1500, "V体育平台-游戏上下分-会员客户端转入"], "isController": true}, {"data": [0.0, 500, 1500, "kingsvey-会员-usdt充值"], "isController": false}, {"data": [0.3, 500, 1500, "accountToken-游戏下分-会员客户端转入"], "isController": false}, {"data": [0.1, 500, 1500, "V体育平台-后台用户登录-资金调整add-kingsvey"], "isController": true}, {"data": [0.1, 500, 1500, "V体育平台-会员kingsvey11-DB棋牌-转入"], "isController": true}, {"data": [1.0, 500, 1500, "V体育平台-代理后台-代理代存加额"], "isController": true}, {"data": [0.1, 500, 1500, "V体育平台-后台用户登录-游戏上分-kingsvey11-DB棋牌"], "isController": true}, {"data": [0.0, 500, 1500, "V体育平台-会员充值"], "isController": true}, {"data": [1.0, 500, 1500, "kingsvey-资金调整-会员额度调整-会员余额查询"], "isController": false}, {"data": [1.0, 500, 1500, "kingsvey-会员-银联充值"], "isController": false}, {"data": [0.1, 500, 1500, "V体育平台-会员资金调整"], "isController": true}, {"data": [0.1, 500, 1500, "kingsvey-资金调整-会员额度调整-新增发起完成"], "isController": false}, {"data": [0.05, 500, 1500, "accountToken-游戏上分-会员客户端转入"], "isController": false}]}, function(index, item){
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
    createTable($("#statisticsTable"), {"supportsControllersDiscrimination": true, "overall": {"data": ["Total", 120, 44, 36.666666666666664, 338.0250000000001, 94, 2218, 159.5, 637.6000000000001, 1292.9, 2182.509999999999, 18.948365703458077, 23.07512484209695, 12.650748065687667], "isController": false}, "titles": ["Label", "#Samples", "FAIL", "Error %", "Average", "Min", "Max", "Median", "90th pct", "95th pct", "99th pct", "Transactions/s", "Received", "Sent"], "items": [{"data": ["kingsvey22-资金调整审核-待审核订单查询", 10, 0, 0.0, 134.39999999999998, 126, 161, 131.5, 158.9, 161.0, 161.0, 36.4963503649635, 87.78370209854013, 27.33662180656934], "isController": false}, {"data": ["kingsvey11-资金调整审核-1审通过", 10, 1, 10.0, 163.10000000000002, 143, 215, 159.5, 210.8, 215.0, 215.0, 34.84320557491289, 8.02006206445993, 28.514263937282234], "isController": false}, {"data": ["kingsvey22-资金调整审核-2审通过", 10, 0, 0.0, 150.7, 128, 254, 139.5, 243.90000000000003, 254.0, 254.0, 39.37007874015748, 8.958230807086615, 32.18042568897638], "isController": false}, {"data": ["V体育平台-会员登录-充值订单-kingsvey", 10, 10, 100.0, 1591.1, 941, 2345, 1498.5, 2328.0, 2345.0, 2345.0, 4.144218814753419, 3.3708201668048074, 4.128030460008289], "isController": true}, {"data": ["V体育平台-会员资金调整审核-1审", 10, 1, 10.0, 349.40000000000003, 313, 461, 334.0, 453.6, 461.0, 461.0, 19.120458891013385, 40.00918678298279, 30.099784894837477], "isController": true}, {"data": ["kingsvey11-资金调整审核-待审核订单查询", 10, 0, 0.0, 186.29999999999998, 152, 246, 181.0, 245.8, 246.0, 246.0, 27.17391304347826, 50.60610563858696, 20.539656929347828], "isController": false}, {"data": ["V体育平台-会员资金调整审核-2审", 10, 0, 0.0, 285.1, 258, 388, 272.5, 379.0, 388.0, 388.0, 24.154589371980677, 63.59450483091788, 37.83589975845411], "isController": true}, {"data": ["V体育平台-游戏上下分-会员客户端转入", 20, 18, 90.0, 314.0, 196, 789, 212.5, 762.4000000000005, 789.0, 789.0, 22.07505518763797, 17.231046495584987, 15.219715783664459], "isController": true}, {"data": ["kingsvey-会员-usdt充值", 10, 10, 100.0, 1475.1, 838, 2218, 1376.5, 2201.1, 2218.0, 2218.0, 4.506534474988734, 1.8664270223073458, 2.2004562866155926], "isController": false}, {"data": ["accountToken-游戏下分-会员客户端转入", 10, 7, 70.0, 140.1, 94, 384, 96.0, 367.00000000000006, 384.0, 384.0, 13.262599469496022, 5.244166528514588, 4.5849220822281165], "isController": false}, {"data": ["V体育平台-后台用户登录-资金调整add-kingsvey", 10, 8, 80.0, 898.3, 602, 1055, 924.5, 1053.5, 1055.0, 1055.0, 9.328358208955223, 72.27200180736939, 15.267898787313431], "isController": true}, {"data": ["V体育平台-会员kingsvey11-DB棋牌-转入", 20, 18, 90.0, 175.79999999999998, 120, 424, 153.0, 398.1000000000006, 424.0, 424.0, 25.839793281653744, 6.454901485788113, 20.263041020671835], "isController": true}, {"data": ["V体育平台-代理后台-代理代存加额", 30, 0, 0.0, 442.59999999999997, 418, 461, 448.0, 460.7, 461.0, 461.0, 29.880478087649404, 8.870766932270916, 22.848060881474105], "isController": true}, {"data": ["V体育平台-后台用户登录-游戏上分-kingsvey11-DB棋牌", 10, 9, 90.0, 175.8, 120, 424, 153.0, 398.1000000000001, 424.0, 424.0, 12.919896640826872, 3.2274507428940566, 10.131520510335918], "isController": true}, {"data": ["V体育平台-会员充值", 10, 10, 100.0, 1591.1, 941, 2345, 1498.5, 2328.0, 2345.0, 2345.0, 4.144218814753419, 3.3708201668048074, 4.128030460008289], "isController": true}, {"data": ["kingsvey-资金调整-会员额度调整-会员余额查询", 10, 0, 0.0, 408.40000000000003, 377, 441, 407.5, 440.8, 441.0, 441.0, 15.723270440251572, 117.66196196933961, 11.4546481918239], "isController": false}, {"data": ["kingsvey-会员-银联充值", 10, 0, 0.0, 116.0, 103, 127, 123.0, 126.9, 127.0, 127.0, 28.089887640449437, 11.214009831460675, 14.264396067415731], "isController": false}, {"data": ["V体育平台-会员资金调整", 10, 8, 80.0, 898.3, 602, 1055, 924.5, 1053.5, 1055.0, 1055.0, 9.328358208955223, 72.27200180736939, 15.267898787313431], "isController": true}, {"data": ["kingsvey-资金调整-会员额度调整-新增发起完成", 10, 8, 80.0, 489.9000000000001, 214, 640, 501.0, 637.6, 640.0, 640.0, 15.337423312883436, 4.05303393404908, 13.929495782208589], "isController": false}, {"data": ["accountToken-游戏上分-会员客户端转入", 10, 9, 90.0, 173.9, 102, 666, 111.0, 613.3000000000002, 666.0, 666.0, 12.953367875647668, 4.989070595854922, 4.452720207253886], "isController": false}]}, function(index, item){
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
    createTable($("#errorsTable"), {"supportsControllersDiscrimination": false, "titles": ["Type of error", "Number of errors", "% in errors", "% in all samples"], "items": [{"data": ["Test failed: text expected to contain /&quot;处理成功&quot;/", 9, 20.454545454545453, 7.5], "isController": false}, {"data": ["Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 17, 38.63636363636363, 14.166666666666666], "isController": false}, {"data": ["Test failed: text expected to contain /SUCCESS/", 10, 22.727272727272727, 8.333333333333334], "isController": false}, {"data": ["Test failed: text expected something using /&quot;处理成功&quot;/\\tTest failed: text expected something using /失败: 有处理中的订单/\\t", 7, 15.909090909090908, 5.833333333333333], "isController": false}, {"data": ["Test failed: text expected to contain /成功/", 1, 2.272727272727273, 0.8333333333333334], "isController": false}]}, function(index, item){
        switch(index){
            case 2:
            case 3:
                item = item.toFixed(2) + '%';
                break;
        }
        return item;
    }, [[1, 1]]);

        // Create top5 errors by sampler
    createTable($("#top5ErrorsBySamplerTable"), {"supportsControllersDiscrimination": false, "overall": {"data": ["Total", 120, 44, "Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 17, "Test failed: text expected to contain /SUCCESS/", 10, "Test failed: text expected to contain /&quot;处理成功&quot;/", 9, "Test failed: text expected something using /&quot;处理成功&quot;/\\tTest failed: text expected something using /失败: 有处理中的订单/\\t", 7, "Test failed: text expected to contain /成功/", 1], "isController": false}, "titles": ["Sample", "#Samples", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors"], "items": [{"data": [], "isController": false}, {"data": ["kingsvey11-资金调整审核-1审通过", 10, 1, "Test failed: text expected to contain /成功/", 1, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["kingsvey-会员-usdt充值", 10, 10, "Test failed: text expected to contain /SUCCESS/", 10, "", "", "", "", "", "", "", ""], "isController": false}, {"data": ["accountToken-游戏下分-会员客户端转入", 10, 7, "Test failed: text expected something using /&quot;处理成功&quot;/\\tTest failed: text expected something using /失败: 有处理中的订单/\\t", 7, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": ["V体育平台-会员kingsvey11-DB棋牌-转入", 10, 9, "Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 9, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["kingsvey-资金调整-会员额度调整-新增发起完成", 10, 8, "Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 8, "", "", "", "", "", "", "", ""], "isController": false}, {"data": ["accountToken-游戏上分-会员客户端转入", 10, 9, "Test failed: text expected to contain /&quot;处理成功&quot;/", 9, "", "", "", "", "", "", "", ""], "isController": false}]}, function(index, item){
        return item;
    }, [[0, 0]], 0);

});
