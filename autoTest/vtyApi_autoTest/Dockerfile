FROM node:18-slim

ENV TZ=Asia/Shanghai
# 防止交互式提示
ENV DEBIAN_FRONTEND=noninteractive

# 安装系统依赖
RUN apt-get update && apt-get install -y \
    curl \
    lrzsz  \
    unzip \
    git \
    python3 \
    python3-pip \
    && rm -rf /var/lib/apt/lists/*

# 安装 Python 工具
RUN pip3 install --no-cache-dir junit2html

# 安装全局 Node 工具
RUN npm install -g \
    jrm \
    allure-commandline \
    apifox-cli

WORKDIR /app

# 安装 express + ws 本地依赖
COPY package.json package-lock.json* ./
RUN npm install

# 拷贝其他脚本
COPY . .

CMD ["bash"]
