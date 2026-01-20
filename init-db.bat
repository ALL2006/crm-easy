@echo off
chcp 65001 >nul
echo ======================================
echo    Easy CRM 数据库初始化工具
echo ======================================
echo.
echo 请按以下步骤操作：
echo.
echo 1. 打开MySQL命令行工具（或MySQL Workbench）
echo.
echo 2. 登录MySQL： mysql -u root -p
echo    然后输入密码
echo.
echo 3. 创建数据库：
echo    CREATE DATABASE easy_crm CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
echo.
echo 4. 退出MySQL： exit
echo.
echo 5. 导入数据：
echo    mysql -u root -p easy_crm < easy_crm.sql
echo.
echo ======================================
echo.
echo 或者，直接在下面的命令行中执行（需要输入密码）：
echo.
mysql -u root -p easy_crm < easy_crm.sql
echo.
pause
