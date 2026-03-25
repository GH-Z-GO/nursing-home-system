@echo off
chcp 65001 >nul
echo.
echo  ╔═══════════════════════════════════════════════════════════╗
echo  ║          CET-4 背单词系统 - 一键启动脚本                 ║
echo  ╚═══════════════════════════════════════════════════════════╝
echo.

:: 检查端口占用
echo [1/4] 检查端口占用...
netstat -ano | findstr ":5173" >nul
if %errorlevel% equ 0 (
    echo [警告] 端口 5173 已被占用，前端可能已在运行
)

netstat -ano | findstr ":8080" >nul
if %errorlevel% equ 0 (
    echo [警告] 端口 8080 已被占用，后端可能已在运行
)

:: 检查MySQL
echo.
echo [2/4] 检查MySQL...
mysql -u root -proot -e "SELECT 1" >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] MySQL连接失败！
    echo 请确保：
    echo   1. MySQL已启动
    echo   2. 用户名: root, 密码: root
    echo   3. 已执行 database/init.sql 初始化数据库
    echo.
    pause
    exit /b 1
)
echo [OK] MySQL连接成功

:: 检查数据
echo.
echo [3/4] 检查数据库数据...
mysql -u root -proot -e "SELECT COUNT(*) FROM cet4_db.word" >nul 2>&1
if %errorlevel% neq 0 (
    echo [警告] 数据库可能未初始化
    echo 请先执行: mysql -u root -p ^< database/init.sql
)

:: 启动提示
echo.
echo [4/4] 启动信息:
echo.
echo ┌─────────────────────────────────────────────────────────┐
echo │                                                         │
echo │  前端地址:  http://localhost:5173                        │
echo │  后端地址:  http://localhost:8080/api                    │
echo │                                                         │
echo │  数据库:    cet4_db                                     │
echo │  用户:      root / root                                 │
echo │                                                         │
echo └─────────────────────────────────────────────────────────┘
echo.
echo 启动说明:
echo   1. 先启动后端: cd backend ^&^& mvn spring-boot:run
echo   2. 再启动前端: cd frontend ^&^& npm run dev
echo.
echo  是否自动启动? (需要先安装Maven和Node.js)
echo.

set /p choice=按任意键退出，或输入 Y 尝试自动启动...

:: 尝试启动后端
echo.
echo 正在启动后端服务...
cd backend
start "CET4-Backend" cmd /k "mvn spring-boot:run"

timeout /t 5 /nobreak >nul

:: 尝试启动前端
echo.
echo 正在启动前端服务...
cd ../frontend
start "CET4-Frontend" cmd /k "npm run dev"

echo.
echo ══════════════════════════════════════════════════════════
echo   服务启动中，请稍候...
echo   前端: http://localhost:5173
echo   后端: http://localhost:8080/api
echo ══════════════════════════════════════════════════════════
echo.
pause
