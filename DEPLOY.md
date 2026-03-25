# CET-4 背单词系统 - 部署指南

## 一、环境准备

### 1. 安装JDK 17
- 下载地址: https://www.oracle.com/java/technologies/downloads/#java17
- 配置环境变量 JAVA_HOME

### 2. 安装Maven
- 下载地址: https://maven.apache.org/download.cgi
- 配置环境变量 MAVEN_HOME

### 3. 安装MySQL 8.0
- 下载地址: https://dev.mysql.com/downloads/installer/
- 安装时设置 root 密码为: root

### 4. 安装Node.js 18+
- 下载地址: https://nodejs.org/
- 安装后自动包含 npm

## 二、数据库初始化

### 方法1: 命令行方式
```bash
# 打开命令行，进入项目目录
cd cet4-project/database

# 登录MySQL
mysql -u root -p

# 输入密码: root

# 执行初始化脚本
source init.sql

# 或者退出后执行
mysql -u root -p < init.sql
```

### 方法2: MySQL Workbench
1. 打开 MySQL Workbench
2. 连接到本地数据库
3. 打开 init.sql 文件
4. 执行全部SQL语句

## 三、启动后端

### 方法1: IDE启动 (推荐开发)
1. 使用 IntelliJ IDEA 或 Eclipse 打开 backend 目录
2. 等待 Maven 依赖下载完成
3. 运行 Cet4Application.java

### 方法2: 命令行启动
```bash
cd backend

# 编译
mvn clean package -DskipTests

# 运行
java -jar target/cet4-backend-1.0.0.jar
```

后端启动成功后会显示:
```
╔════════════════════════════════════════════════════════════╗
║     CET-4 背单词系统 后端服务启动成功！                    ║
║     访问地址: http://localhost:8080/api                    ║
╚════════════════════════════════════════════════════════════╝
```

## 四、启动前端

```bash
cd frontend

# 安装依赖 (首次运行)
npm install

# 启动开发服务器
npm run dev
```

前端启动成功后会显示:
```
  VITE v5.x  ready in xxx ms

  ➜  Local:   http://localhost:5173/
  ➜  Network: use --host to expose
```

## 五、验证部署

1. 打开浏览器访问: http://localhost:5173
2. 应该能看到首页界面
3. 点击"开始背单词"测试功能
4. 检查单词是否能正常显示和发音

## 六、常见问题

### 1. 端口被占用
- 后端端口 8080 被占用: 修改 backend/src/main/resources/application.yml
- 前端端口 5173 被占用: 修改 frontend/vite.config.js

### 2. 数据库连接失败
- 检查 MySQL 是否启动
- 检查用户名密码是否正确 (默认 root/root)
- 检查数据库 cet4_db 是否存在

### 3. 跨域问题
- 后端已配置跨域，允许前端访问
- 如果仍有跨域错误，检查后端是否正常启动

### 4. 发音无法播放
- 有道API需要联网
- 检查网络连接
- 浏览器是否阻止了音频播放

## 七、生产部署

### 打包前端
```bash
cd frontend
npm run build
```

打包后的文件在 frontend/dist 目录

### 打包后端
```bash
cd backend
mvn clean package -DskipTests
```

打包后的文件在 backend/target/cet4-backend-1.0.0.jar

### 部署到服务器
1. 上传 jar 包到服务器
2. 上传 dist 目录到服务器
3. 使用 Nginx 部署前端静态文件
4. 使用 Java 运行后端 jar 包

```bash
# 服务器上运行后端
nohup java -jar cet4-backend-1.0.0.jar > app.log 2>&1 &
```

## 八、联系方式

如有问题，请查看项目文档或联系开发者。
（想要完整项目私信作者）
创作不易，多多支持！
更多毕设、答辩项目等等 ~ 请call
wx~T15790550823

![输入图片说明](database/336.jpg)
