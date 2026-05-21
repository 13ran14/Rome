# 中介房源管理系统 - 完整启动指南

## 📋 目录
- [环境要求](#环境要求)
- [快速启动](#快速启动)
- [详细步骤](#详细步骤)
- [访问地址](#访问地址)
- [常见问题](#常见问题)

---

## 环境要求

### 后端
- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 前端
- Node.js 16+
- npm 或 yarn

---

## 快速启动

### 方式一：使用IDE（推荐）

#### 1. 后端启动（IntelliJ IDEA）
```bash
1. 打开项目根目录
2. 右键 pom.xml → Maven → Reload Project
3. 修改 src/main/resources/application.yml 中的数据库配置
4. 执行 SQL 脚本: sql/rms_schema.sql
5. 运行 RmsApplication.java
```

#### 2. 前端启动（VSCode 或命令行）
```bash
cd frontend
npm install
npm run dev
```

### 方式二：使用命令行

#### Windows用户
```bash
# 1. 初始化数据库
mysql -u root -p < sql/rms_schema.sql

# 2. 启动后端
mvn spring-boot:run

# 3. 新开一个窗口，启动前端
cd frontend
npm install
npm run dev
```

#### Linux/Mac用户
```bash
# 1. 初始化数据库
mysql -u root -p < sql/rms_schema.sql

# 2. 启动后端
./mvnw spring-boot:run

# 3. 新开一个窗口，启动前端
cd frontend
npm install
npm run dev
```

---

## 详细步骤

### 第一步：数据库初始化

1. 确保MySQL服务已启动
2. 执行SQL脚本创建数据库和表

```bash
mysql -u root -p
```

```sql
source D:/rms/Rms/sql/rms_schema.sql
```

或者直接在MySQL客户端中执行 `sql/rms_schema.sql` 文件内容。

### 第二步：配置后端

编辑 `src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/rms_db?useUnicode=true&characterEncoding=utf8mb4&useSSL=false&serverTimezone=Asia/Shanghai
    username: root        # 修改为你的MySQL用户名
    password: root        # 修改为你的MySQL密码
```

### 第三步：启动后端服务

**方法1：使用Maven命令**
```bash
cd D:\rms\Rms
mvn clean install
mvn spring-boot:run
```

**方法2：使用IDEA**
1. 打开项目
2. 等待Maven依赖下载完成
3. 找到 `com.rms.RmsApplication`
4. 点击运行按钮

**成功标志：**
```
===========================================
   中介房源管理系统启动成功！
   访问地址: http://localhost:8080/api
===========================================
```

### 第四步：安装前端依赖

```bash
cd D:\rms\Rms\frontend
npm install
```

如果遇到网络问题，可以使用淘宝镜像：
```bash
npm config set registry https://registry.npmmirror.com
npm install
```

### 第五步：启动前端服务

```bash
npm run dev
```

**成功标志：**
```
  VITE v5.0.8  ready in 1234 ms

  ➜  Local:   http://localhost:3000/
  ➜  Network: use --host to expose
```

---

## 访问地址

### 管理后台
- **地址**: http://localhost:3000/login
- **默认账号**: 
  - 管理员: admin / admin123
  - 中介: agent001 / agent123

### 租客端
- **首页**: http://localhost:3000/tenant
- **房源详情**: http://localhost:3000/tenant/detail/{id}
- **分享页面**: http://localhost:3000/tenant/share/{shareCode}

### 后端API
- **基础地址**: http://localhost:8080/api
- **接口文档**: 查看 README.md 中的API说明

---

## 功能测试

### 1. 用户注册登录
- 访问 http://localhost:3000/register 注册新账号
- 访问 http://localhost:3000/login 登录

### 2. 房源管理
- 登录后进入"房源管理"
- 点击"新增房源"添加房源信息
- 可以上下架、编辑、删除房源
- 生成分享链接

### 3. 租客浏览
- 访问 http://localhost:3000/tenant 浏览房源
- 使用筛选条件搜索
- 点击卡片查看详情

### 4. 分享功能
- 中介在房源列表点击"分享"
- 复制分享链接
- 发送给租客，租客可直接访问

---

## 常见问题

### Q1: 后端启动失败，提示"Connection refused"
**A**: 检查MySQL服务是否启动，数据库配置是否正确。

### Q2: 前端启动报错"Cannot find module"
**A**: 重新安装依赖：
```bash
rm -rf node_modules package-lock.json
npm install
```

### Q3: 登录后请求接口返回401
**A**: 
1. 检查后端JWT配置
2. 清除浏览器缓存
3. 重新登录

### Q4: 文件上传失败
**A**: 确保项目根目录下有 `uploads` 文件夹，或有写入权限。

### Q5: 跨域问题
**A**: 
- 开发环境：已配置Vite代理
- 生产环境：需配置Nginx或后端CORS

### Q6: 页面空白或白屏
**A**: 
1. 打开浏览器控制台(F12)查看错误
2. 检查路由配置
3. 确认后端服务正常运行

### Q7: Maven依赖下载慢
**A**: 配置阿里云镜像，编辑 `~/.m2/settings.xml`：
```xml
<mirrors>
  <mirror>
    <id>aliyun</id>
    <mirrorOf>central</mirrorOf>
    <url>https://maven.aliyun.com/repository/public</url>
  </mirror>
</mirrors>
```

---

## 项目结构总览

```
Rms/
├── sql/                    # 数据库脚本
│   └── rms_schema.sql
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/rms/
│   │   │       ├── common/      # 通用类
│   │   │       ├── config/      # 配置类
│   │   │       ├── controller/  # 控制器
│   │   │       ├── dto/         # 数据传输对象
│   │   │       ├── entity/      # 实体类
│   │   │       ├── interceptor/ # 拦截器
│   │   │       ├── mapper/      # Mapper接口
│   │   │       └── service/     # 服务层
│   │   └── resources/
│   │       └── application.yml
│   └── pom.xml
├── frontend/               # 前端项目
│   ├── src/
│   │   ├── api/           # API接口
│   │   ├── layout/        # 布局组件
│   │   ├── router/        # 路由
│   │   ├── stores/        # 状态管理
│   │   ├── utils/         # 工具函数
│   │   └── views/         # 页面组件
│   ├── package.json
│   └── vite.config.js
└── README.md
```

---

## 技术支持

如遇到问题，请检查：
1. 环境版本是否符合要求
2. 配置文件是否正确
3. 数据库是否初始化
4. 端口是否被占用
5. 浏览器控制台错误信息

---

**祝使用愉快！** 🎉
