@echo off
echo ========================================
echo   中介房源管理系统 - 快速启动指南
echo ========================================
echo.

echo [1] 检查环境...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 未检测到Java环境，请先安装JDK 17
    pause
    exit /b
)
echo [√] Java环境正常

node -v >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 未检测到Node.js，请先安装Node.js 16+
    pause
    exit /b
)
echo [√] Node.js环境正常

echo.
echo [2] 初始化数据库...
echo 请手动执行以下命令:
echo   mysql -u root -p ^< sql\rms_schema.sql
echo.
pause

echo.
echo [3] 配置后端...
echo 请编辑 src\main\resources\application.yml 文件
echo 修改数据库连接信息(username/password)
echo.
pause

echo.
echo [4] 启动后端服务...
cd ..
call mvn spring-boot:run
if %errorlevel% neq 0 (
    echo [错误] 后端启动失败
    pause
    exit /b
)
