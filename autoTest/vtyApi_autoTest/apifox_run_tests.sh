#!/usr/bin/env bash

# 'Running Test Scenario'
set -euo pipefail

APIFOX_TOKEN="APS-AuVz1A79TDGxcWnjSGAS9uYNhgBPUoXu"

# 创建目录（只在不存在时创建）
[ ! -d "./apifox-reports" ] && mkdir "./apifox-reports" && echo "✅ 创建 apifox-reports"
[ ! -d "./apifox-reports/allure-results" ] && mkdir "./apifox-reports/allure-results" && echo "✅ 创建 allure-results"

scenario_ids=(6727054 6727091 6727149 6727347 6727170)
env_ids=(34275941 34276151 34276184 34276671 29490118)

for i in "${!scenario_ids[@]}"; do
  scen=${scenario_ids[i]}
  env=${env_ids[i]}
  echo "🔄 运行场景 $scen，环境 $env ..."
  apifox run \
    # --project-id=5863677 
    --access-token "$APIFOX_TOKEN" \
    -t "$scen" -e "$env" -n 1 -r html,json,junit,cli,allure   \
    --upload-report \
    --out-dir "./apifox-reports" \
    --out-file "report-${scen}" || echo "⚠️ 场景 $scen 执行失败，继续下一个"
done

echo "🔁 合并 JUnit XML"
jrm ./apifox-reports/combined.xml "./apifox-reports/report-*.xml"
junit2html ./apifox-reports/combined.xml --out "./apifox-reports/combined.html"

echo "📦 生成 Allure 报告"
allure generate ./apifox-reports/allure-results -o ./apifox-reports/allure-report --clean

echo "🎉 完成：统一报告生成于 ./apifox-reports/allure-report"