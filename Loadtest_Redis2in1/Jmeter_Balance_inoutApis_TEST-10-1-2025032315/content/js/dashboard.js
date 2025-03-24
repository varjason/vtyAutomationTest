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

    var data = {"OkPercent": 66.66666666666667, "KoPercent": 33.333333333333336};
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
    createTable($("#apdexTable"), {"supportsControllersDiscrimination": true, "overall": {"data": [0.5041666666666667, 500, 1500, "Total"], "isController": false}, "titles": ["Apdex", "T (Toleration threshold)", "F (Frustration threshold)", "Label"], "items": [{"data": [1.0, 500, 1500, "kingsvey22-资金调整审核-待审核订单查询"], "isController": false}, {"data": [1.0, 500, 1500, "kingsvey11-资金调整审核-1审通过"], "isController": false}, {"data": [1.0, 500, 1500, "kingsvey22-资金调整审核-2审通过"], "isController": false}, {"data": [0.0, 500, 1500, "V体育平台-会员登录-充值订单-kingsvey"], "isController": true}, {"data": [1.0, 500, 1500, "V体育平台-会员资金调整审核-1审"], "isController": true}, {"data": [1.0, 500, 1500, "kingsvey11-资金调整审核-待审核订单查询"], "isController": false}, {"data": [1.0, 500, 1500, "V体育平台-会员资金调整审核-2审"], "isController": true}, {"data": [0.15, 500, 1500, "V体育平台-游戏上下分-会员客户端转入"], "isController": true}, {"data": [0.0, 500, 1500, "kingsvey-会员-usdt充值"], "isController": false}, {"data": [0.6, 500, 1500, "accountToken-游戏下分-会员客户端转入"], "isController": false}, {"data": [0.05, 500, 1500, "V体育平台-后台用户登录-资金调整add-kingsvey"], "isController": true}, {"data": [0.1, 500, 1500, "V体育平台-会员kingsvey11-DB棋牌-转入"], "isController": true}, {"data": [1.0, 500, 1500, "V体育平台-代理后台-代理代存加额"], "isController": true}, {"data": [0.1, 500, 1500, "V体育平台-后台用户登录-游戏上分-kingsvey11-DB棋牌"], "isController": true}, {"data": [0.0, 500, 1500, "V体育平台-会员充值"], "isController": true}, {"data": [0.7, 500, 1500, "kingsvey-资金调整-会员额度调整-会员余额查询"], "isController": false}, {"data": [0.9, 500, 1500, "kingsvey-会员-银联充值"], "isController": false}, {"data": [0.05, 500, 1500, "V体育平台-会员资金调整"], "isController": true}, {"data": [0.05, 500, 1500, "kingsvey-资金调整-会员额度调整-新增发起完成"], "isController": false}, {"data": [0.15, 500, 1500, "accountToken-游戏上分-会员客户端转入"], "isController": false}]}, function(index, item){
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
    createTable($("#statisticsTable"), {"supportsControllersDiscrimination": true, "overall": {"data": ["Total", 120, 40, 33.333333333333336, 301.5499999999999, 91, 1316, 181.0, 607.6, 1025.7499999999995, 1286.599999999999, 20.63983488132095, 26.47267103113175, 13.780046009631922], "isController": false}, "titles": ["Label", "#Samples", "FAIL", "Error %", "Average", "Min", "Max", "Median", "90th pct", "95th pct", "99th pct", "Transactions/s", "Received", "Sent"], "items": [{"data": ["kingsvey22-资金调整审核-待审核订单查询", 10, 0, 0.0, 151.0, 132, 168, 156.5, 167.9, 168.0, 168.0, 16.528925619834713, 39.75658574380165, 12.380552685950414], "isController": false}, {"data": ["kingsvey11-资金调整审核-1审通过", 10, 0, 0.0, 205.4, 147, 309, 189.0, 306.3, 309.0, 309.0, 14.903129657228018, 3.3910441505216093, 12.196115871833085], "isController": false}, {"data": ["kingsvey22-资金调整审核-2审通过", 10, 0, 0.0, 176.5, 131, 269, 164.5, 268.5, 269.0, 269.0, 17.094017094017097, 3.8895566239316244, 13.97235576923077], "isController": false}, {"data": ["V体育平台-会员登录-充值订单-kingsvey", 10, 10, 100.0, 1086.0, 455, 2215, 1007.0, 2200.1, 2215.0, 2215.0, 4.264392324093817, 5.620752265458422, 4.247734541577825], "isController": true}, {"data": ["V体育平台-会员资金调整审核-1审", 10, 0, 0.0, 412.09999999999997, 314, 490, 435.5, 487.9, 490.0, 490.0, 10.91703056768559, 21.676275927947597, 17.1857942139738], "isController": true}, {"data": ["kingsvey11-资金调整审核-待审核订单查询", 10, 0, 0.0, 206.7, 157, 286, 196.5, 281.0, 286.0, 286.0, 15.772870662460567, 27.728829850157727, 11.92207216088328], "isController": false}, {"data": ["V体育平台-会员资金调整审核-2审", 10, 0, 0.0, 327.5, 271, 427, 317.0, 424.5, 427.0, 427.0, 13.262599469496022, 34.917937665782496, 20.77461870026525], "isController": true}, {"data": ["V体育平台-游戏上下分-会员客户端转入", 20, 16, 80.0, 298.1, 190, 736, 206.5, 710.1000000000006, 736.0, 736.0, 25.031289111389235, 29.045095431789736, 17.25790050062578], "isController": true}, {"data": ["kingsvey-会员-usdt充值", 10, 10, 100.0, 790.6, 348, 1316, 901.5, 1302.0, 1316.0, 1316.0, 5.611672278338944, 3.455781776094276, 2.740074354657688], "isController": false}, {"data": ["accountToken-游戏下分-会员客户端转入", 10, 4, 40.0, 119.19999999999999, 91, 200, 104.0, 197.3, 200.0, 200.0, 14.367816091954023, 8.354099317528735, 4.966998922413794], "isController": false}, {"data": ["V体育平台-后台用户登录-资金调整add-kingsvey", 10, 9, 90.0, 933.0, 619, 1229, 1058.5, 1227.6, 1229.0, 1229.0, 6.414368184733804, 49.69694615939705, 10.49851667735728], "isController": true}, {"data": ["V体育平台-会员kingsvey11-DB棋牌-转入", 20, 18, 90.0, 159.2, 110, 377, 134.5, 356.20000000000044, 377.0, 377.0, 30.67484662576687, 7.662720475460122, 24.054591641104295], "isController": true}, {"data": ["V体育平台-代理后台-代理代存加额", 30, 0, 0.0, 402.7000000000001, 380, 441, 403.0, 438.20000000000005, 441.0, 441.0, 34.64203233256351, 10.284353348729793, 26.488975894919168], "isController": true}, {"data": ["V体育平台-后台用户登录-游戏上分-kingsvey11-DB棋牌", 10, 9, 90.0, 159.2, 110, 377, 134.5, 356.20000000000005, 377.0, 377.0, 15.337423312883436, 3.831360237730061, 12.027295820552148], "isController": true}, {"data": ["V体育平台-会员充值", 10, 10, 100.0, 1086.0, 455, 2215, 1007.0, 2200.1, 2215.0, 2215.0, 4.264392324093817, 5.620752265458422, 4.247734541577825], "isController": true}, {"data": ["kingsvey-资金调整-会员额度调整-会员余额查询", 10, 0, 0.0, 524.0, 391, 608, 543.0, 607.6, 608.0, 608.0, 7.575757575757576, 56.65838068181818, 5.519057765151515], "isController": false}, {"data": ["kingsvey-会员-银联充值", 10, 0, 0.0, 295.4, 97, 1039, 109.5, 1038.9, 1039.0, 1039.0, 9.624639076034649, 6.7588651948989416, 4.887512030798845], "isController": false}, {"data": ["V体育平台-会员资金调整", 10, 9, 90.0, 933.0, 619, 1229, 1058.5, 1227.6, 1229.0, 1229.0, 6.414368184733804, 49.69694615939705, 10.49851667735728], "isController": true}, {"data": ["kingsvey-资金调整-会员额度调整-新增发起完成", 10, 9, 90.0, 409.00000000000006, 154, 630, 468.0, 629.5, 630.0, 630.0, 10.449320794148381, 2.809275404911181, 9.49010579937304], "isController": false}, {"data": ["accountToken-游戏上分-会员客户端转入", 10, 8, 80.0, 178.9, 94, 609, 101.5, 585.6000000000001, 609.0, 609.0, 14.88095238095238, 8.614676339285714, 5.1153273809523805], "isController": false}]}, function(index, item){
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
    createTable($("#errorsTable"), {"supportsControllersDiscrimination": false, "titles": ["Type of error", "Number of errors", "% in errors", "% in all samples"], "items": [{"data": ["Test failed: text expected to contain /&quot;处理成功&quot;/", 8, 20.0, 6.666666666666667], "isController": false}, {"data": ["Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 18, 45.0, 15.0], "isController": false}, {"data": ["Test failed: text expected to contain /SUCCESS/", 10, 25.0, 8.333333333333334], "isController": false}, {"data": ["Test failed: text expected something using /&quot;处理成功&quot;/\\tTest failed: text expected something using /失败: 有处理中的订单/\\t", 4, 10.0, 3.3333333333333335], "isController": false}]}, function(index, item){
        switch(index){
            case 2:
            case 3:
                item = item.toFixed(2) + '%';
                break;
        }
        return item;
    }, [[1, 1]]);

        // Create top5 errors by sampler
    createTable($("#top5ErrorsBySamplerTable"), {"supportsControllersDiscrimination": false, "overall": {"data": ["Total", 120, 40, "Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 18, "Test failed: text expected to contain /SUCCESS/", 10, "Test failed: text expected to contain /&quot;处理成功&quot;/", 8, "Test failed: text expected something using /&quot;处理成功&quot;/\\tTest failed: text expected something using /失败: 有处理中的订单/\\t", 4, "", ""], "isController": false}, "titles": ["Sample", "#Samples", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors"], "items": [{"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["kingsvey-会员-usdt充值", 10, 10, "Test failed: text expected to contain /SUCCESS/", 10, "", "", "", "", "", "", "", ""], "isController": false}, {"data": ["accountToken-游戏下分-会员客户端转入", 10, 4, "Test failed: text expected something using /&quot;处理成功&quot;/\\tTest failed: text expected something using /失败: 有处理中的订单/\\t", 4, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": ["V体育平台-会员kingsvey11-DB棋牌-转入", 10, 9, "Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 9, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["kingsvey-资金调整-会员额度调整-新增发起完成", 10, 9, "Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 9, "", "", "", "", "", "", "", ""], "isController": false}, {"data": ["accountToken-游戏上分-会员客户端转入", 10, 8, "Test failed: text expected to contain /&quot;处理成功&quot;/", 8, "", "", "", "", "", "", "", ""], "isController": false}]}, function(index, item){
        return item;
    }, [[0, 0]], 0);

});
