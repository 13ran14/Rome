import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/Register.vue'),
    meta: { title: '注册' }
  },
  {
    path: '/',
    component: () => import('@/layout/AdminLayout.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/Dashboard.vue'),
        meta: { title: '工作台' }
      },
      {
        path: 'houses',
        name: 'HouseList',
        component: () => import('@/views/house/HouseList.vue'),
        meta: { title: '房源管理' }
      },
      {
        path: 'house/edit/:id?',
        name: 'HouseEdit',
        component: () => import('@/views/house/HouseEdit.vue'),
        meta: { title: '编辑房源' }
      },
      {
        path: 'contracts',
        name: 'ContractList',
        component: () => import('@/views/contract/ContractList.vue'),
        meta: { title: '合同管理' }
      },
      {
        path: 'tags',
        name: 'TagList',
        component: () => import('@/views/tag/TagList.vue'),
        meta: { title: '标签管理' }
      },
      {
        path: 'profile',
        name: 'Profile',
        component: () => import('@/views/Profile.vue'),
        meta: { title: '个人信息' }
      }
    ]
  },
  {
    path: '/tenant',
    component: () => import('@/layout/TenantLayout.vue'),
    children: [
      {
        path: '',
        name: 'TenantHome',
        component: () => import('@/views/tenant/Home.vue'),
        meta: { title: '房源列表' }
      },
      {
        path: 'detail/:id',
        name: 'TenantDetail',
        component: () => import('@/views/tenant/Detail.vue'),
        meta: { title: '房源详情' }
      },
      {
        path: 'share/:code',
        name: 'ShareView',
        component: () => import('@/views/tenant/ShareView.vue'),
        meta: { title: '分享房源' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  
  // 设置页面标题
  document.title = to.meta.title ? `${to.meta.title} - 房源管理系统` : '房源管理系统'
  
  // 需要登录的页面
  const requireAuth = !['/login', '/register'].includes(to.path) && !to.path.startsWith('/tenant')
  
  if (requireAuth && !token) {
    next('/login')
  } else if (['/login', '/register'].includes(to.path) && token) {
    next('/')
  } else {
    next()
  }
})

export default router
