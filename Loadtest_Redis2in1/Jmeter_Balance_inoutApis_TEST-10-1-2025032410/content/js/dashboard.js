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

    var data = {"OkPercent": 19.166666666666668, "KoPercent": 80.83333333333333};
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
    createTable($("#apdexTable"), {"supportsControllersDiscrimination": true, "overall": {"data": [0.0875, 500, 1500, "Total"], "isController": false}, "titles": ["Apdex", "T (Toleration threshold)", "F (Frustration threshold)", "Label"], "items": [{"data": [0.0, 500, 1500, "kingsvey22-资金调整审核-待审核订单查询"], "isController": false}, {"data": [0.0, 500, 1500, "kingsvey11-资金调整审核-1审通过"], "isController": false}, {"data": [0.0, 500, 1500, "kingsvey22-资金调整审核-2审通过"], "isController": false}, {"data": [0.0, 500, 1500, "V体育平台-会员登录-充值订单-kingsvey"], "isController": true}, {"data": [0.0, 500, 1500, "V体育平台-会员资金调整审核-1审"], "isController": true}, {"data": [0.0, 500, 1500, "kingsvey11-资金调整审核-待审核订单查询"], "isController": false}, {"data": [0.0, 500, 1500, "V体育平台-会员资金调整审核-2审"], "isController": true}, {"data": [0.15, 500, 1500, "V体育平台-游戏上下分-会员客户端转入"], "isController": true}, {"data": [0.0, 500, 1500, "kingsvey-会员-usdt充值"], "isController": false}, {"data": [0.8, 500, 1500, "accountToken-游戏下分-会员客户端转入"], "isController": false}, {"data": [0.0, 500, 1500, "V体育平台-后台用户登录-资金调整add-kingsvey"], "isController": true}, {"data": [0.0, 500, 1500, "V体育平台-会员kingsvey11-DB棋牌-转入"], "isController": true}, {"data": [0.0, 500, 1500, "V体育平台-代理后台-代理代存加额"], "isController": true}, {"data": [0.0, 500, 1500, "V体育平台-后台用户登录-游戏上分-kingsvey11-DB棋牌"], "isController": true}, {"data": [0.0, 500, 1500, "V体育平台-会员充值"], "isController": true}, {"data": [0.0, 500, 1500, "kingsvey-资金调整-会员额度调整-会员余额查询"], "isController": false}, {"data": [0.85, 500, 1500, "kingsvey-会员-银联充值"], "isController": false}, {"data": [0.0, 500, 1500, "V体育平台-会员资金调整"], "isController": true}, {"data": [0.0, 500, 1500, "kingsvey-资金调整-会员额度调整-新增发起完成"], "isController": false}, {"data": [0.15, 500, 1500, "accountToken-游戏上分-会员客户端转入"], "isController": false}]}, function(index, item){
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
    createTable($("#statisticsTable"), {"supportsControllersDiscrimination": true, "overall": {"data": ["Total", 120, 97, 80.83333333333333, 294.77499999999975, 81, 2812, 93.0, 603.7, 1438.4499999999982, 2763.909999999998, 19.48051948051948, 5.910739650974026, 12.937867796266234], "isController": false}, "titles": ["Label", "#Samples", "FAIL", "Error %", "Average", "Min", "Max", "Median", "90th pct", "95th pct", "99th pct", "Transactions/s", "Received", "Sent"], "items": [{"data": ["kingsvey22-资金调整审核-待审核订单查询", 10, 10, 100.0, 86.4, 83, 92, 86.0, 91.7, 92.0, 92.0, 9.09090909090909, 1.926491477272727, 6.809303977272727], "isController": false}, {"data": ["kingsvey11-资金调整审核-1审通过", 10, 10, 100.0, 84.3, 82, 87, 83.5, 87.0, 87.0, 87.0, 8.984725965858042, 1.9039897798742138, 7.16847765049416], "isController": false}, {"data": ["kingsvey22-资金调整审核-2审通过", 10, 10, 100.0, 84.5, 81, 90, 84.0, 89.7, 90.0, 90.0, 9.174311926605505, 1.9441657110091741, 7.301820527522935], "isController": false}, {"data": ["V体育平台-会员登录-充值订单-kingsvey", 10, 7, 70.0, 1963.0, 1066, 2909, 2061.0, 2886.4, 2909.0, 2909.0, 2.9542097488921715, 3.2239544867060563, 2.9426698670605616], "isController": true}, {"data": ["V体育平台-会员资金调整审核-1审", 10, 10, 100.0, 171.6, 165, 182, 170.0, 181.6, 182.0, 182.0, 8.19000819000819, 3.471155814905815, 12.724905303030303], "isController": true}, {"data": ["kingsvey11-资金调整审核-待审核订单查询", 10, 10, 100.0, 87.3, 82, 98, 85.0, 97.8, 98.0, 98.0, 8.787346221441126, 1.8621622363796135, 6.641998022847101], "isController": false}, {"data": ["V体育平台-会员资金调整审核-2审", 10, 10, 100.0, 170.9, 165, 177, 171.0, 176.8, 177.0, 177.0, 8.445945945945946, 3.579629434121622, 13.04832664695946], "isController": true}, {"data": ["V体育平台-游戏上下分-会员客户端转入", 20, 16, 80.0, 325.09999999999997, 192, 708, 249.0, 681.2000000000005, 708.0, 708.0, 13.869625520110958, 10.495676577669903, 9.56245665742025], "isController": true}, {"data": ["kingsvey-会员-usdt充值", 10, 7, 70.0, 1696.8, 961, 2812, 1532.5, 2789.1, 2812.0, 2812.0, 3.1525851197982346, 1.6741951056116013, 1.5393482030264816], "isController": false}, {"data": ["accountToken-游戏下分-会员客户端转入", 10, 2, 20.0, 149.3, 92, 336, 128.0, 323.00000000000006, 336.0, 336.0, 7.462686567164179, 2.8313024720149254, 2.579874067164179], "isController": false}, {"data": ["V体育平台-后台用户登录-资金调整add-kingsvey", 10, 10, 100.0, 453.8, 415, 507, 428.5, 506.5, 507.0, 507.0, 6.345177664974619, 2.689264752538071, 10.385271256345177], "isController": true}, {"data": ["V体育平台-会员kingsvey11-DB棋牌-转入", 20, 20, 100.0, 85.7, 82, 96, 83.5, 95.60000000000001, 96.0, 96.0, 15.467904098994586, 3.277866395978345, 12.129616202629544], "isController": true}, {"data": ["V体育平台-代理后台-代理代存加额", 30, 30, 100.0, 367.2000000000001, 346, 481, 353.5, 469.30000000000024, 481.0, 481.0, 19.193857965451055, 5.941848608445298, 14.676553502879079], "isController": true}, {"data": ["V体育平台-后台用户登录-游戏上分-kingsvey11-DB棋牌", 10, 10, 100.0, 85.7, 82, 96, 83.5, 95.6, 96.0, 96.0, 7.733952049497293, 1.6389331979891726, 6.064808101314772], "isController": true}, {"data": ["V体育平台-会员充值", 10, 7, 70.0, 1963.0, 1066, 2909, 2061.0, 2886.4, 2909.0, 2909.0, 2.955082742316785, 3.2249071919326244, 2.94353945035461], "isController": true}, {"data": ["kingsvey-资金调整-会员额度调整-会员余额查询", 10, 10, 100.0, 368.20000000000005, 327, 426, 341.0, 425.1, 426.0, 426.0, 6.724949562878279, 1.425111381977135, 4.899230833893745], "isController": false}, {"data": ["kingsvey-会员-银联充值", 10, 0, 0.0, 266.2, 97, 763, 107.0, 747.1, 763.0, 763.0, 7.9302141157811255, 4.442933435765266, 4.027061855670103], "isController": false}, {"data": ["V体育平台-会员资金调整", 10, 10, 100.0, 453.8, 415, 507, 428.5, 506.5, 507.0, 507.0, 6.345177664974619, 2.689264752538071, 10.385271256345177], "isController": true}, {"data": ["kingsvey-资金调整-会员额度调整-新增发起完成", 10, 10, 100.0, 85.6, 81, 96, 85.0, 95.2, 96.0, 96.0, 8.680555555555555, 1.8395317925347223, 7.883707682291667], "isController": false}, {"data": ["accountToken-游戏上分-会员客户端转入", 10, 8, 80.0, 175.8, 92, 601, 99.0, 575.2, 601.0, 601.0, 7.457121551081283, 2.813898210290828, 2.563385533184191], "isController": false}]}, function(index, item){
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
    createTable($("#errorsTable"), {"supportsControllersDiscrimination": false, "titles": ["Type of error", "Number of errors", "% in errors", "% in all samples"], "items": [{"data": ["Test failed: text expected to contain /kingsvey99/", 4, 4.123711340206185, 3.3333333333333335], "isController": false}, {"data": ["Test failed: text expected to contain /kingsvey88/", 3, 3.0927835051546393, 2.5], "isController": false}, {"data": ["Test failed: text expected to contain /kingsvey66/", 3, 3.0927835051546393, 2.5], "isController": false}, {"data": ["Test failed: text expected to contain /&quot;处理成功&quot;/", 8, 8.24742268041237, 6.666666666666667], "isController": false}, {"data": ["Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 20, 20.61855670103093, 16.666666666666668], "isController": false}, {"data": ["Test failed: text expected to contain /SUCCESS/", 7, 7.216494845360825, 5.833333333333333], "isController": false}, {"data": ["Test failed: text expected something using /&quot;处理成功&quot;/\\tTest failed: text expected something using /失败: 有处理中的订单/\\t", 2, 2.0618556701030926, 1.6666666666666667], "isController": false}, {"data": ["Test failed: text expected to contain /成功/", 40, 41.23711340206186, 33.333333333333336], "isController": false}, {"data": ["Test failed: text expected to contain /&quot;msg&quot;:&quot;代理代存申请-提交成功.&quot;/", 10, 10.309278350515465, 8.333333333333334], "isController": false}]}, function(index, item){
        switch(index){
            case 2:
            case 3:
                item = item.toFixed(2) + '%';
                break;
        }
        return item;
    }, [[1, 1]]);

        // Create top5 errors by sampler
    createTable($("#top5ErrorsBySamplerTable"), {"supportsControllersDiscrimination": false, "overall": {"data": ["Total", 120, 97, "Test failed: text expected to contain /成功/", 40, "Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 20, "Test failed: text expected to contain /&quot;msg&quot;:&quot;代理代存申请-提交成功.&quot;/", 10, "Test failed: text expected to contain /&quot;处理成功&quot;/", 8, "Test failed: text expected to contain /SUCCESS/", 7], "isController": false}, "titles": ["Sample", "#Samples", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors"], "items": [{"data": ["kingsvey22-资金调整审核-待审核订单查询", 10, 10, "Test failed: text expected to contain /成功/", 10, "", "", "", "", "", "", "", ""], "isController": false}, {"data": ["kingsvey11-资金调整审核-1审通过", 10, 10, "Test failed: text expected to contain /成功/", 10, "", "", "", "", "", "", "", ""], "isController": false}, {"data": ["kingsvey22-资金调整审核-2审通过", 10, 10, "Test failed: text expected to contain /成功/", 10, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["kingsvey11-资金调整审核-待审核订单查询", 10, 10, "Test failed: text expected to contain /成功/", 10, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["kingsvey-会员-usdt充值", 10, 7, "Test failed: text expected to contain /SUCCESS/", 7, "", "", "", "", "", "", "", ""], "isController": false}, {"data": ["accountToken-游戏下分-会员客户端转入", 10, 2, "Test failed: text expected something using /&quot;处理成功&quot;/\\tTest failed: text expected something using /失败: 有处理中的订单/\\t", 2, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": ["V体育平台-会员kingsvey11-DB棋牌-转入", 10, 10, "Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 10, "", "", "", "", "", "", "", ""], "isController": false}, {"data": ["V体育平台-代理后台-代理代存加额", 10, 10, "Test failed: text expected to contain /&quot;msg&quot;:&quot;代理代存申请-提交成功.&quot;/", 10, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["kingsvey-资金调整-会员额度调整-会员余额查询", 10, 10, "Test failed: text expected to contain /kingsvey99/", 4, "Test failed: text expected to contain /kingsvey88/", 3, "Test failed: text expected to contain /kingsvey66/", 3, "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["kingsvey-资金调整-会员额度调整-新增发起完成", 10, 10, "Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 10, "", "", "", "", "", "", "", ""], "isController": false}, {"data": ["accountToken-游戏上分-会员客户端转入", 10, 8, "Test failed: text expected to contain /&quot;处理成功&quot;/", 8, "", "", "", "", "", "", "", ""], "isController": false}]}, function(index, item){
        return item;
    }, [[0, 0]], 0);

});
