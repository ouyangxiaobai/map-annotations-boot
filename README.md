# 百度地图信息标注系统

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/51470) · [GitHub](https://github.com/ouyangxiaobai/map-annotations-boot) · [Gitee](https://gitee.com/asdfasdasdfe/map-annotations-boot)

系统在地图中展示带有位置属性的记录，管理端支持条件查询和维护，统计看板用于观察汇总变化。与可视化地图展示项目采用相同的基础工程及部分截图，本版对应 yqyq 数据库。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 地图标记分布

![地图标记分布](docs/1.png)

### 另一视区的标注

![另一视区的标注](docs/2.png)

### 标注信息编辑

![标注信息编辑](docs/3.png)

### 数据看板

![数据看板](docs/4.png)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 12 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE yqyq CHARACTER SET utf8mb4;
USE yqyq;
SOURCE schema.sql;
~~~

## 部署应用

在 [application.yml](src/main/resources/application.yml) 设置数据库连接和监控账号，为新用户配置 MAP_INITIAL_PASSWORD 环境变量，首次登录后请修改密码。将 [地图模板](src/main/resources/templates/bus/info/map.html) 中的 ak 参数填写为自有浏览器端密钥，限制允许访问的来源。使用 JDK 8 和 Maven，在项目根目录运行 `mvn spring-boot:run`。 启动类为 MainApplication，默认端口 8887。

建议使用隔离的 JDK 8、Tomcat 8.5 和 MySQL 5.7 环境。按文末清单补齐有权使用的依赖，将业务依赖放入 WEB-INF/lib。Servlet 和 JSP API 由容器提供。

请勿将本机数据库口令提交到仓库。

## 功能检查

使用虚构标注在公开地标附近添加两条记录，在地图中改变缩放级别检查标记位置，再按条件筛选。请勿导入私人住址和个人轨迹。

## 原工程依赖清单

下列文件名从原工程提取，仅用于定位依赖，不包含二进制文件。旧工程可能同时保留同一组件的多个版本，部署前请核对兼容性。

~~~text
commons-codec-1.9.jar
commons-lang-2.6.jar
commons-logging-1.2.jar
httpclient-4.5.2.jar
httpcore-4.4.5.jar
iovp_apilink.jar
json-20080701.jar
json-lib-2.4-jdk15.jar
~~~

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
