# 前端项目启动说明

## 前置要求

- Node.js 16+ 
- npm 或 yarn

## 安装依赖

```bash
cd frontend
npm install
```

或者使用 yarn：

```bash
cd frontend
yarn install
```

## 启动开发服务器

```bash
npm run dev
```

或者：

```bash
yarn dev
```

启动成功后，访问：http://localhost:3000

## 构建生产版本

```bash
npm run build
```

## 项目结构

```
frontend/
├── src/
│   ├── api/              # API接口
│   │   ├── auth.js
│   │   ├── house.js
│   │   ├── contract.js
│   │   ├── tag.js
│   │   └── upload.js
│   ├── layout/           # 布局组件
│   │   ├── AdminLayout.vue    # 管理后台布局
│   │   └── TenantLayout.vue   # 租客端布局
│   ├── router/           # 路由配置
│   │   └── index.js
│   ├── stores/           # Pinia状态管理
│   │   └── user.js
│   ├── utils/            # 工具函数
│   │   └── request.js    # Axios封装
│   ├── views/            # 页面组件
│   │   ├── Login.vue     # 登录页
│   │   ├── Register.vue  # 注册页
│   │   ├── Dashboard.vue # 工作台
│   │   ├── Profile.vue   # 个人信息
│   │   ├── house/        # 房源管理
│   │   ├── contract/     # 合同管理
│   │   ├── tag/          # 标签管理
│   │   └── tenant/       # 租客端
│   ├── App.vue           # 根组件
│   └── main.js           # 入口文件
├── index.html
├── package.json
└── vite.config.js
```

## 功能模块

### 管理后台（需要登录）
- 工作台：数据统计
- 房源管理：增删改查、上下架、分享
- 合同管理：租赁合同CRUD
- 标签管理：标签维护
- 个人信息：资料修改、密码修改

### 租客端（无需登录）
- 房源列表：多条件筛选
- 房源详情：查看详细信息
- 分享页面：通过分享码访问

## 注意事项

1. **后端接口地址**：默认 `http://localhost:8080/api`，可在 `vite.config.js` 中修改
2. **Token存储**：使用 localStorage 存储 JWT Token
3. **跨域配置**：开发环境通过 Vite 代理解决，生产环境需配置 Nginx 或后端 CORS

## 常见问题

**Q: 启动时报错找不到模块？**
A: 确保已执行 `npm install` 安装所有依赖

**Q: 登录后请求接口返回401？**
A: 检查后端服务是否启动，Token是否正确携带

**Q: 页面空白？**
A: 打开浏览器控制台查看错误信息，通常是路由或组件导入问题
