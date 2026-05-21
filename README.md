# 中介房源管理系统 (RMS)

## 项目简介

这是一个基于 Spring Boot 3 + Vue 3 的中介房源管理系统，实现了房源管理、租赁合同管理、标签管理等功能，支持多中介账号数据隔离。

## 技术栈

### 后端
- JDK 17
- Spring Boot 3.2.0
- MySQL 8.0+
- MyBatis-Plus 3.5.5
- JWT (JSON Web Token)
- Maven

### 前端（待实现）
- Vue 3
- Element Plus
- Axios
- Vue Router

## 功能模块

### 1. 用户模块
- ✅ 中介注册、登录
- ✅ JWT Token认证
- ✅ 个人信息管理
- ✅ 多账号数据隔离

### 2. 房源模块
- ✅ 房源增删改查
- ✅ 房源上下架
- ✅ 图片/视频上传
- ✅ 富文本备注
- ✅ 分享码生成

### 3. 租赁模块
- ✅ 承租人信息管理
- ✅ 租期、租金管理
- ✅ 支付方式管理
- ✅ 合同状态跟踪

### 4. 标签模块
- ✅ 房源打标签
- ✅ 标签筛选
- ✅ 标签分类管理

### 5. 租客端
- ✅ 房源列表查询
- ✅ 多条件筛选
- ✅ 房源详情查看
- ✅ 一键分享

## 快速开始

### 1. 数据库初始化

```bash
# 执行SQL脚本
mysql -u root -p < sql/rms_schema.sql
```

### 2. 修改配置

编辑 `src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/rms_db?...
    username: your_username
    password: your_password
```

### 3. 启动后端

```bash
# Maven编译运行
mvn clean install
mvn spring-boot:run

# 或者直接运行主类
com.rms.RmsApplication
```

访问地址：http://localhost:8080/api

### 4. 默认账号

**管理员账号：**
- 用户名：admin
- 密码：admin123

**测试中介账号：**
- 用户名：agent001
- 密码：agent123

## 项目结构

```
Rms/
├── sql/                          # 数据库脚本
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
│   │       └── application.yml  # 配置文件
│   └── pom.xml
└── README.md
```

## API接口说明

### 认证接口

#### 登录
```
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}

响应:
{
  "code": 200,
  "message": "登录成功",
  "data": "eyJhbGciOiJIUzI1NiJ9..."
}
```

#### 注册
```
POST /api/auth/register
Content-Type: application/json

{
  "username": "newuser",
  "password": "123456",
  "realName": "张三",
  "phone": "13800138000",
  "email": "test@example.com"
}
```

#### 获取当前用户信息
```
GET /api/auth/info
Authorization: Bearer {token}
```

### 房源接口

#### 创建房源
```
POST /api/house
Authorization: Bearer {token}
Content-Type: application/json

{
  "title": "精装两居室",
  "price": 3500.00,
  "area": 85.5,
  "address": "北京市朝阳区xxx路xxx号",
  "community": "阳光小区",
  "district": "朝阳区",
  "city": "北京",
  "layout": "2室1厅1卫",
  "floor": 5,
  "totalFloor": 18,
  "orientation": "南北通透",
  "decoration": "精装",
  "elevator": 1,
  "description": "房屋描述..."
}
```

#### 分页查询房源
```
GET /api/house/page?pageNum=1&pageSize=10&city=北京&minPrice=3000&maxPrice=5000
Authorization: Bearer {token}
```

#### 上下架房源
```
POST /api/house/{id}/status?status=1
Authorization: Bearer {token}
```

#### 生成分享码
```
POST /api/house/{id}/share
Authorization: Bearer {token}

响应:
{
  "code": 200,
  "data": "A1B2C3D4"
}
```

### 公开房源接口(租客端)

#### 查询房源列表
```
GET /api/house/public/page?pageNum=1&pageSize=10&city=北京
```

#### 查看房源详情
```
GET /api/house/public/{id}
```

#### 根据分享码查看
```
GET /api/house/public/share/{shareCode}
```

### 租赁合同接口

#### 创建合同
```
POST /api/contract
Authorization: Bearer {token}
Content-Type: application/json

{
  "houseId": 1,
  "tenantName": "李四",
  "tenantPhone": "13900139000",
  "startDate": "2024-01-01",
  "endDate": "2024-12-31",
  "rentAmount": 3500.00,
  "paymentMethod": "押一付三",
  "deposit": 3500.00
}
```

#### 分页查询合同
```
GET /api/contract/page?pageNum=1&pageSize=10&status=1
Authorization: Bearer {token}
```

### 文件上传接口

#### 上传图片
```
POST /api/upload/image
Authorization: Bearer {token}
Content-Type: multipart/form-data

file: (binary)

响应:
{
  "code": 200,
  "data": "/api/uploads/xxx.jpg"
}
```

## 数据隔离说明

系统通过 `UserContext` 和 JWT Token 实现多中介数据隔离：

1. 用户登录后获得JWT Token
2. 每次请求携带Token
3. 拦截器解析Token并将用户ID存入ThreadLocal
4. Service层自动过滤当前中介的数据

## 注意事项

1. **文件上传路径**：默认在 `./uploads/` 目录，可在配置文件中修改
2. **JWT密钥**：生产环境请修改 `jwt.secret` 配置
3. **密码加密**：使用BCrypt加密存储
4. **跨域配置**：已配置允许所有来源的CORS请求

## 开发计划

- [ ] 前端Vue3项目实现
- [ ] 房源收藏功能
- [ ] 带看记录管理
- [ ] 业绩统计报表
- [ ] 微信小程序端

## 常见问题

**Q: 启动时提示找不到主类？**
A: 确保IDE识别的是 `com.rms.RmsApplication` 为主类

**Q: 登录返回401错误？**
A: 检查数据库是否正常连接，用户是否已初始化

**Q: 文件上传失败？**
A: 检查 `uploads` 目录是否有写权限

## 联系方式

如有问题，请提交Issue或联系开发者。

---

**License**: MIT  
**Version**: 1.0.0  
**Build Date**: 2024-01-01
