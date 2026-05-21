<template>
  <el-container class="tenant-layout">
    <el-header>
      <div class="header-content">
        <h1 class="logo">房源租赁平台</h1>
        <el-space>
          <router-link to="/">中介登录</router-link>
        </el-space>
      </div>
    </el-header>
    <el-main>
      <router-view />
    </el-main>
  </el-container>
</template>

<script setup>
</script>

<style scoped>
.tenant-layout {
  min-height: 100vh;
}

.el-header {
  background-color: #fff;
  border-bottom: 2px solid #409eff;
  padding: 0 30px;
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 100%;
}

.logo {
  color: #409eff;
  font-size: 24px;
}

.el-main {
  background-color: #f5f7fa;
  padding: 20px;
}

.header-content a {
  color: #409eff;
  text-decoration: none;
}
</style>
