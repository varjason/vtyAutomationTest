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

    var data = {"OkPercent": 53.333333333333336, "KoPercent": 46.666666666666664};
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
    createTable($("#apdexTable"), {"supportsControllersDiscrimination": true, "overall": {"data": [0.3416666666666667, 500, 1500, "Total"], "isController": false}, "titles": ["Apdex", "T (Toleration threshold)", "F (Frustration threshold)", "Label"], "items": [{"data": [1.0, 500, 1500, "kingsvey22-资金调整审核-待审核订单查询"], "isController": false}, {"data": [1.0, 500, 1500, "kingsvey11-资金调整审核-1审通过"], "isController": false}, {"data": [1.0, 500, 1500, "kingsvey22-资金调整审核-2审通过"], "isController": false}, {"data": [0.0, 500, 1500, "V体育平台-会员登录-充值订单-kingsvey"], "isController": true}, {"data": [0.95, 500, 1500, "V体育平台-会员资金调整审核-1审"], "isController": true}, {"data": [1.0, 500, 1500, "kingsvey11-资金调整审核-待审核订单查询"], "isController": false}, {"data": [1.0, 500, 1500, "V体育平台-会员资金调整审核-2审"], "isController": true}, {"data": [0.0, 500, 1500, "V体育平台-游戏上下分-会员客户端转入"], "isController": true}, {"data": [0.0, 500, 1500, "kingsvey-会员-usdt充值"], "isController": false}, {"data": [0.0, 500, 1500, "accountToken-游戏下分-会员客户端转入"], "isController": false}, {"data": [0.15, 500, 1500, "V体育平台-后台用户登录-资金调整add-kingsvey"], "isController": true}, {"data": [0.1, 500, 1500, "V体育平台-会员kingsvey11-DB棋牌-转入"], "isController": true}, {"data": [0.0, 500, 1500, "V体育平台-代理后台-代理代存加额"], "isController": true}, {"data": [0.1, 500, 1500, "V体育平台-后台用户登录-游戏上分-kingsvey11-DB棋牌"], "isController": true}, {"data": [0.0, 500, 1500, "V体育平台-会员充值"], "isController": true}, {"data": [0.5, 500, 1500, "kingsvey-资金调整-会员额度调整-会员余额查询"], "isController": false}, {"data": [1.0, 500, 1500, "kingsvey-会员-银联充值"], "isController": false}, {"data": [0.15, 500, 1500, "V体育平台-会员资金调整"], "isController": true}, {"data": [0.15, 500, 1500, "kingsvey-资金调整-会员额度调整-新增发起完成"], "isController": false}, {"data": [0.0, 500, 1500, "accountToken-游戏上分-会员客户端转入"], "isController": false}]}, function(index, item){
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
    createTable($("#statisticsTable"), {"supportsControllersDiscrimination": true, "overall": {"data": ["Total", 120, 56, 46.666666666666664, 333.2333333333333, 91, 1728, 186.0, 720.9, 1068.8499999999988, 1711.4099999999994, 22.111663902708678, 28.391390846692467, 14.6493372259075], "isController": false}, "titles": ["Label", "#Samples", "FAIL", "Error %", "Average", "Min", "Max", "Median", "90th pct", "95th pct", "99th pct", "Transactions/s", "Received", "Sent"], "items": [{"data": ["kingsvey22-资金调整审核-待审核订单查询", 10, 0, 0.0, 149.8, 129, 170, 147.0, 169.9, 170.0, 170.0, 39.682539682539684, 95.44735863095238, 29.72315228174603], "isController": false}, {"data": ["kingsvey11-资金调整审核-1审通过", 10, 0, 0.0, 176.0, 119, 264, 171.0, 256.6, 264.0, 264.0, 36.4963503649635, 8.304345346715328, 29.86713047445255], "isController": false}, {"data": ["kingsvey22-资金调整审核-2审通过", 10, 0, 0.0, 194.5, 119, 309, 194.0, 299.5, 309.0, 309.0, 32.362459546925564, 7.363723705501618, 26.452518203883496], "isController": false}, {"data": ["V体育平台-会员登录-充值订单-kingsvey", 10, 10, 100.0, 1311.7, 874, 1835, 1273.0, 1826.6, 1835.0, 1835.0, 5.230125523012552, 6.299645332112971, 5.209695345188285], "isController": true}, {"data": ["V体育平台-会员资金调整审核-1审", 10, 0, 0.0, 385.0, 265, 509, 380.0, 505.0, 509.0, 509.0, 18.34862385321101, 38.345756880733944, 28.884747706422015], "isController": true}, {"data": ["kingsvey11-资金调整审核-待审核订单查询", 10, 0, 0.0, 209.00000000000003, 137, 282, 216.0, 278.3, 282.0, 282.0, 24.03846153846154, 44.76693960336539, 18.169696514423077], "isController": false}, {"data": ["V体育平台-会员资金调整审核-2审", 10, 0, 0.0, 344.3, 259, 473, 343.5, 462.90000000000003, 473.0, 473.0, 21.141649048625794, 55.6619978858351, 33.116411205073994], "isController": true}, {"data": ["V体育平台-游戏上下分-会员客户端转入", 20, 20, 100.0, 258.8, 185, 827, 197.0, 764.9000000000013, 827.0, 827.0, 21.551724137931036, 25.493753367456897, 14.858903556034482], "isController": true}, {"data": ["kingsvey-会员-usdt充值", 10, 10, 100.0, 1204.2, 771, 1728, 1168.5, 1720.1, 1728.0, 1728.0, 5.6657223796034, 3.4121591713881023, 2.7664660056657224], "isController": false}, {"data": ["accountToken-游戏下分-会员客户端转入", 10, 10, 100.0, 97.3, 91, 106, 95.0, 106.0, 106.0, 106.0, 12.180267965895249, 7.261771087088916, 4.210756699147382], "isController": false}, {"data": ["V体育平台-后台用户登录-资金调整add-kingsvey", 10, 7, 70.0, 1181.8, 1060, 1349, 1167.0, 1342.6, 1349.0, 1349.0, 7.390983000739098, 57.1956705007391, 12.096960458240947], "isController": true}, {"data": ["V体育平台-会员kingsvey11-DB棋牌-转入", 20, 18, 90.0, 157.30000000000004, 113, 384, 132.5, 360.5000000000005, 384.0, 384.0, 23.894862604540027, 5.969048685782557, 18.737865890083633], "isController": true}, {"data": ["V体育平台-代理后台-代理代存加额", 30, 30, 100.0, 359.90000000000003, 335, 380, 366.5, 379.6, 380.0, 380.0, 29.880478087649404, 9.250108939243027, 21.009711155378486], "isController": true}, {"data": ["V体育平台-后台用户登录-游戏上分-kingsvey11-DB棋牌", 10, 9, 90.0, 157.3, 113, 384, 132.5, 360.5000000000001, 384.0, 384.0, 11.947431302270013, 2.9845243428912784, 9.368932945041816], "isController": true}, {"data": ["V体育平台-会员充值", 10, 10, 100.0, 1311.7, 874, 1835, 1273.0, 1826.6, 1835.0, 1835.0, 5.230125523012552, 6.299645332112971, 5.209695345188285], "isController": true}, {"data": ["kingsvey-资金调整-会员额度调整-会员余额查询", 10, 0, 0.0, 566.9000000000001, 542, 585, 568.5, 584.3, 585.0, 585.0, 17.064846416382252, 127.62638651877134, 12.432007252559728], "isController": false}, {"data": ["kingsvey-会员-银联充值", 10, 0, 0.0, 107.5, 101, 125, 105.0, 124.10000000000001, 125.0, 125.0, 79.36507936507937, 47.79730902777778, 40.30257936507937], "isController": false}, {"data": ["V体育平台-会员资金调整", 10, 7, 70.0, 1181.8, 1060, 1349, 1167.0, 1342.6, 1349.0, 1349.0, 7.390983000739098, 57.1956705007391, 12.096960458240947], "isController": true}, {"data": ["kingsvey-资金调整-会员额度调整-新增发起完成", 10, 7, 70.0, 614.9, 518, 777, 596.0, 771.3000000000001, 777.0, 777.0, 12.658227848101266, 3.286936313291139, 11.496242088607595], "isController": false}, {"data": ["accountToken-游戏上分-会员客户端转入", 10, 10, 100.0, 161.5, 92, 721, 100.0, 659.7000000000003, 721.0, 721.0, 12.165450121654501, 7.137697688564478, 4.181873479318735], "isController": false}]}, function(index, item){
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
    createTable($("#errorsTable"), {"supportsControllersDiscrimination": false, "titles": ["Type of error", "Number of errors", "% in errors", "% in all samples"], "items": [{"data": ["Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 16, 28.571428571428573, 13.333333333333334], "isController": false}, {"data": ["Test failed: text expected to contain /SUCCESS/", 10, 17.857142857142858, 8.333333333333334], "isController": false}, {"data": ["Test failed: text expected to contain /&quot;data&quot;: &quot;处理成功&quot;/", 20, 35.714285714285715, 16.666666666666668], "isController": false}, {"data": ["Test failed: text expected to contain /&quot;msg&quot;:&quot;代理代存申请-提交成功.&quot;/", 10, 17.857142857142858, 8.333333333333334], "isController": false}]}, function(index, item){
        switch(index){
            case 2:
            case 3:
                item = item.toFixed(2) + '%';
                break;
        }
        return item;
    }, [[1, 1]]);

        // Create top5 errors by sampler
    createTable($("#top5ErrorsBySamplerTable"), {"supportsControllersDiscrimination": false, "overall": {"data": ["Total", 120, 56, "Test failed: text expected to contain /&quot;data&quot;: &quot;处理成功&quot;/", 20, "Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 16, "Test failed: text expected to contain /SUCCESS/", 10, "Test failed: text expected to contain /&quot;msg&quot;:&quot;代理代存申请-提交成功.&quot;/", 10, "", ""], "isController": false}, "titles": ["Sample", "#Samples", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors"], "items": [{"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["kingsvey-会员-usdt充值", 10, 10, "Test failed: text expected to contain /SUCCESS/", 10, "", "", "", "", "", "", "", ""], "isController": false}, {"data": ["accountToken-游戏下分-会员客户端转入", 10, 10, "Test failed: text expected to contain /&quot;data&quot;: &quot;处理成功&quot;/", 10, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": ["V体育平台-会员kingsvey11-DB棋牌-转入", 10, 9, "Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 9, "", "", "", "", "", "", "", ""], "isController": false}, {"data": ["V体育平台-代理后台-代理代存加额", 10, 10, "Test failed: text expected to contain /&quot;msg&quot;:&quot;代理代存申请-提交成功.&quot;/", 10, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["kingsvey-资金调整-会员额度调整-新增发起完成", 10, 7, "Test failed: text expected to contain /&quot;msg&quot;:&quot;成功&quot;/", 7, "", "", "", "", "", "", "", ""], "isController": false}, {"data": ["accountToken-游戏上分-会员客户端转入", 10, 10, "Test failed: text expected to contain /&quot;data&quot;: &quot;处理成功&quot;/", 10, "", "", "", "", "", "", "", ""], "isController": false}]}, function(index, item){
        return item;
    }, [[0, 0]], 0);

});
