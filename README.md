# 颐年雅居 · 养老院管理系统

一套面向养老机构的综合管理后台，覆盖老人入住档案、家属与探视、寝室床位分配、护理记录（体检 / 用药 / 外出 / 事故）、膳食与饮食偏好、健康报警、需求袋等日常管理场景，前后端分离，提供后台管理端。

> 本项目为专科毕业设计作品（2024 年 6 月），团队协作完成，配套的需求文档、系统测试报告与接口测试材料放在 `汇报材料汇总/` 目录。

## 功能模块

| 模块 | 功能说明 | 对应代码 |
|---|---|---|
| 老人档案 | 入住老人的基本信息、头像、年龄、联系方式、床位与状态维护 | `yonghu` |
| 家属管理 | 家属信息登记，与老人建立关联 | `jiashu` |
| 家属意见 | 家属反馈与意见的记录、查看、回复 | `jiashuyijian` |
| 寝室管理 | 房间 / 床位基础信息维护 | `qinshi` |
| 寝室分配 | 为老人分配房间床位，支持单独分配入口 | `qinshifenpei` |
| 访客登记 | 来访人员登记、来访目的与时间记录 | `fangke` |
| 外出登记 | 老人外出申请与销假记录 | `waichu` |
| 体检记录 | 定期体检结果录入与查询 | `tijian` |
| 药品管理 | 老人用药清单与用药记录 | `yaowu` |
| 膳食管理 | 每日餐食安排 | `meishi` |
| 饮食喜好 | 记录老人口味与忌口 | `yinshixihao` |
| 健康报警 | 健康异常状态与报警信息 | `dictionaryBaojing` |
| 事故记录 | 院内意外事件的登记与跟踪 | `shigu` |
| 需求袋 | 老人提出的需求收集与处理进度 | `xuqiudai` |
| 新闻资讯 | 院内公告与资讯发布 | `news` |
| 数据字典 | 性别、健康状态、家属身份等下拉项统一维护 | `dictionary` |
| 管理员 | 后台账号管理 | `users` |

## 技术栈

| 层次 | 技术选型 |
|---|---|
| 后端框架 | Spring Boot 2.5.6、Java 8 |
| 持久层 | MyBatis-Plus 2.3 + MyBatis 2.1.1，手写 XML 映射 |
| 数据库 | MySQL 8（驱动 `com.mysql.cj.jdbc.Driver`） |
| 权限 / 鉴权 | Apache Shiro 1.3.2 + Token 校验拦截器 |
| 其他后端依赖 | Fastjson、Hutool、Apache POI（Excel 导入导出）、Commons-IO |
| 前端框架 | Vue 2.6 + Element UI 2.15 |
| 前端路由 / 状态 | Vue Router 3、自建 storage 封装 |
| 前端图表 / 组件 | ECharts 4、vue-quill-editor、vue-json-excel、print-js、vue-qr |
| 构建 | Maven（后端）、vue-cli 4 + Webpack（前端） |

## 目录结构

```
nursing-home-system
├─ Back-end/yanglaoyuanguanli/          后端（Spring Boot）
│  ├─ pom.xml
│  └─ src/main/
│     ├─ java/com/
│     │  ├─ controller/                 20 个 REST 控制器
│     │  ├─ service/ + service/impl/    业务层
│     │  ├─ dao/                        数据访问层
│     │  ├─ entity/ + entity/view/      实体与联表视图（16 个 view）
│     │  ├─ config/ interceptor/ anno/  配置、登录拦截、自定义注解
│     │  └─ utils/                      工具类（16 个）
│     └─ resources/
│        ├─ application.yml             数据源、端口、MyBatis-Plus 配置
│        ├─ mapper/*.xml                20 个 Mapper 映射文件
│        └─ static/upload/              演示用图片（老人照片等）
├─ Front-end/admin/                     前端（Vue 2 + Element UI）
│  ├─ package.json
│  ├─ vue.config.js                     开发端口 8081 + 后端代理
│  ├─ 1-install.bat / 2-run.bat / 3-build.bat   一键安装 / 运行 / 打包
│  └─ src/
│     ├─ views/modules/                 88 个业务页面（列表 / 新增编辑成对）
│     ├─ router/router-static.js        静态路由与菜单
│     ├─ components/ utils/ store/      通用组件、请求封装、状态
│     └─ assets/ icons/                 样式与图标
├─ sql/nursinghomesystem.sql            建库建表 + 演示数据（17 张表）
└─ 汇报材料汇总/                         需求文档、测试报告、接口文档、团队分工
```

## 本地运行

**环境要求**

| 依赖 | 版本 |
|---|---|
| JDK | 1.8 |
| Maven | 3.6+ |
| MySQL | 8.0 |
| Node.js | 14.x（`node-sass@4.14` 在 Node 16 及以上会编译失败） |

**1. 导入数据库**

```bash
mysql -u root -p < sql/nursinghomesystem.sql
```

脚本会创建 `nursinghomesystem` 库、17 张表，并写入演示数据。

**2. 修改数据源**

编辑 `Back-end/yanglaoyuanguanli/src/main/resources/application.yml`，把用户名密码换成自己的：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/nursinghomesystem?useUnicode=true&characterEncoding=utf-8&serverTimezone=GMT%2B8&useSSL=false
    username: user001
    password: 123456
```

**3. 启动后端**

```bash
cd Back-end/yanglaoyuanguanli
mvn spring-boot:run
```

或在 IDEA 中直接运行启动类。服务地址 `http://localhost:8080/yanglaoyuanguanli`（端口和 `context-path` 都在 `application.yml` 里）。

**4. 启动前端**

```bash
cd Front-end/admin
npm install
npm run serve
```

Windows 下也可以直接双击 `1-install.bat` → `2-run.bat`。前端跑在 `http://localhost:8081`，`vue.config.js` 已把 `/yanglaoyuanguanli` 代理到后端 8080，无需额外配置跨域。

**5. 访问**

浏览器打开 `http://localhost:8081`。

**默认账号**

| 角色 | 账号 | 密码 |
|---|---|---|
| 管理员 | `admin` | `123456` |

数据库中另预置了老人（住养人员）账号，例如 `111111 / 123456`。登录角色由后台「菜单管理」配置的可用角色决定。

## 接口文档

- `汇报材料汇总/颐年雅居接口测试（原版）.md` —— 由 Apifox 导出的完整接口说明（约 160 KB，含请求参数、返回示例）
- `汇报材料汇总/材料三：接口测试（详细）.pdf` —— 接口测试用例与结果

后端接口统一前缀 `/yanglaoyuanguanli`，按业务模块划分，例如 `/yonghu/page`、`/fangke/list`、`/file/upload`。

## 说明与限制

- 该项目为教学 / 毕业设计用途，账号密码为**明文存储**、无密码加密与细粒度权限控制，不建议直接用于生产环境。
- 上传的图片保存在 `Back-end/yanglaoyuanguanli/src/main/resources/static/upload/`，随项目一起提交，仅作演示。
- 前端基于通用后台模板二次开发，页面按「列表 + 新增/编辑」成对组织，样式统一在 `src/assets/css/` 中调整。
- 本项目为个人所有，禁止商用，仅供参考学习。
