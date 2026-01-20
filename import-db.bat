@echo off
echo 正在导入数据库...
mysql --ssl-mode=DISABLED -u root -p easy_crm < easy_crm.sql
echo.
echo 数据库导入完成！
pause
