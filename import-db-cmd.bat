@echo off
chcp 65001 >nul
echo ======================================
echo    Easy CRM 数据库导入工具
echo ======================================
echo.
echo 请输入MySQL密码：
echo.

mysql --ssl-mode=DISABLED --skip-ssl -u root -p easy_crm < easy_crm.sql

if %errorlevel% equ 0 (
    echo.
    echo ======================================
    echo    数据库导入成功！
    echo ======================================
) else (
    echo.
    echo ======================================
    echo    数据库导入失败！
    echo ======================================
    echo.
    echo 请尝试以下步骤：
    echo 1. 确保MySQL服务正在运行
    echo 2. 使用MySQL Workbench导入easy_crm.sql
    echo 3. 或在MySQL命令行中手动执行SQL语句
)

echo.
pause
