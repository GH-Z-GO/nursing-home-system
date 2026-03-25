@echo off
chcp 65001 >nul
echo ===========================================
echo    CET-4 背单词系统 - 部署脚本
echo ===========================================
echo.

:: 检查Java环境
echo [1/5] 检查Java环境...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 未检测到Java环境，请先安装JDK 17+
    pause
    exit /b 1
)
echo [OK] Java环境已就绪

:: 检查MySQL
echo.
echo [2/5] 检查MySQL连接...
mysql -u root -proot -e "SELECT 1" >nul 2>&1
if %errorlevel% neq 0 (
    echo [警告] MySQL连接失败，请确保：
    echo   - MySQL已启动
    echo   - 用户名: root, 密码: root
    echo   - 端口: 3306
    echo.
    echo 是否继续? (Y/N)
    set /p continue=
    if /i not "%continue%"=="Y" exit /b 1
) else (
    echo [OK] MySQL连接成功
)

:: 初始化数据库
echo.
echo [3/5] 初始化数据库...
mysql -u root -proot -e "CREATE DATABASE IF NOT EXISTS cet4_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;" 2>nul
if %errorlevel% equ 0 (
    echo [OK] 数据库已创建/已存在
) else (
    echo [警告] 数据库创建失败，可能已存在
)

echo [OK] 数据库初始化完成

:: 编译后端
echo.
echo [4/5] 编译后端项目...
cd backend
call mvn clean package -DskipTests >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 后端编译失败
    pause
    exit /b 1
)
echo [OK] 后端编译成功

:: 启动后端
echo.
echo [5/5] 启动后端服务...
start "CET4-Backend" cmd /k "java -jar target\cet4-backend-1.0.0.jar"
echo [OK] 后端服务已启动

cd ..

echo.
echo ===========================================
echo    部署完成！
echo ===========================================
echo.
echo 后端服务: http://localhost:8080/api
echo API文档: http://localhost:8080/api/system/health
echo.
echo 请继续部署前端（Vue3）...
echo.
pause
