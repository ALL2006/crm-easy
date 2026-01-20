#!/bin/bash

echo "======================================"
echo "   Easy CRM 快速启动脚本"
echo "======================================"
echo ""

# 检查环境
echo "[1/3] 检查环境..."
if ! command -v java &> /dev/null; then
    echo "[错误] 未找到Java，请先安装JDK 1.8+"
    exit 1
fi

if ! command -v node &> /dev/null; then
    echo "[错误] 未找到Node.js，请先安装Node.js 14+"
    exit 1
fi

if ! command -v mvn &> /dev/null; then
    echo "[错误] 未找到Maven，请先安装Maven 3.6+"
    exit 1
fi

echo "[√] 环境检查通过"
echo ""

# 初始化数据库
echo "[2/3] 初始化数据库..."
echo "请输入MySQL root密码:"
mysql -u root -p < easy_crm.sql
if [ $? -ne 0 ]; then
    echo "[错误] 数据库初始化失败，请检查MySQL配置"
    exit 1
fi
echo "[√] 数据库初始化完成"
echo ""

# 启动服务
echo "[3/3] 启动服务..."
echo ""
echo "正在启动后端服务..."
cd crm-backend
mvn spring-boot:run &
BACKEND_PID=$!

echo "等待后端服务启动..."
sleep 15

echo "正在启动前端服务..."
cd ../crm-frontend
npm install
npm run serve &
FRONTEND_PID=$@

echo ""
echo "======================================"
echo "   服务启动完成！"
echo "======================================"
echo ""
echo "后端地址: http://localhost:8081"
echo "前端地址: http://localhost:5174"
echo ""
echo "默认登录账号:"
echo "  用户名: admin"
echo "  密码: 123456"
echo ""
echo "按 Ctrl+C 停止所有服务"

# 等待用户中断
wait
