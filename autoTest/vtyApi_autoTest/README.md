README.md
# Apifox 自动化测试容器环境

集成工具：
- Node.js + npm
- express + ws（本地 WebSocket 服务）
- apifox-cli（自动化测试）
- allure-commandline（测试报告）
- jrm（合并 XML 报告）
- python3 + pip + junit2html（生成 HTML）

## 项目结构
apifox-docker-env/
├── Dockerfile
├── package.json
├── pc_ws_server.js
├── apifox_run_tests.sh
├── apifox-reports/
│   └── （自动生成测试报告）
└── README.md

## 使用方式

```bash
# 构建镜像
docker build -t apifox-test-env .

# 启动容器
docker run -it --rm -v $PWD:/app -w /app -p 3000:3000 apifox-test-env bash

# 启动 WebSocket 服务
node pc_ws_server.js

# 打开另一个终端，运行测试
bash apifox_run_tests.sh


