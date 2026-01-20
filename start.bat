@echo off
chcp 65001 >nul
echo ======================================
echo    Easy CRM 快速启动脚本
echo ======================================
echo.

echo [1/3] 检查环境...
where java >nul 2>nul
if %errorlevel% neq 0 (
    echo [错误] 未找到Java，请先安装JDK 1.8+
    pause
    exit /b 1
)

where node >nul 2>nul
if %errorlevel% neq 0 (
    echo [错误] 未找到Node.js，请先安装Node.js 14+
    pause
    exit /b 1
)

where mvn >nul 2>nul
if %errorlevel% neq 0 (
    echo [错误] 未找到Maven，请先安装Maven 3.6+
    pause
    exit /b 1
)

echo [√] 环境检查通过
echo.

echo [2/3] 初始化数据库...
echo 请确保MySQL已启动，并按提示输入数据库密码
mysql -u root -p < easy_crm.sql
if %errorlevel% neq 0 (
    echo [错误] 数据库初始化失败，请检查MySQL配置
    pause
    exit /b 1
)
echo [√] 数据库初始化完成
echo.

echo [3/3] 启动服务...
echo.
echo 正在启动后端服务...
start cmd /k "cd crm-backend && mvn spring-boot:run"

echo 等待后端服务启动...
timeout /t 15 /nobreak >nul

echo 正在启动前端服务...
start cmd /k "cd crm-frontend && npm install && npm run serve"

echo.
echo ======================================
echo    服务启动完成！
echo ======================================
echo.
echo 后端地址: http://localhost:8081
echo 前端地址: http://localhost:5174
echo.
echo 默认登录账号:
echo   用户名: admin
echo   密码: 123456
echo.
echo 按任意键关闭此窗口...
pause >nul
