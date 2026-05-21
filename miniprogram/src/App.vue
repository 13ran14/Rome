<script>
import { useUserStore } from './stores/user'

export default {
  onLaunch: function() {
    console.log('App Launch')
    // 检查登录状态
    const userStore = useUserStore()
    if (!userStore.token) {
      // 未登录，跳转到登录页
      uni.reLaunch({
        url: '/pages/login/login'
      })
    }
  },
  onShow: function() {
    console.log('App Show')
  },
  onHide: function() {
    console.log('App Hide')
  }
}
</script>

<style>
/* 全局样式 */
page {
  background-color: #f5f5f5;
  font-size: 14px;
  line-height: 1.6;
}
</style>
