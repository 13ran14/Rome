import { defineConfig, loadEnv } from 'vite'
import uni from '@dcloudio/vite-plugin-uni'
import path from 'path'

export default defineConfig(({ mode }) => {
  // 加载环境变量
  const env = loadEnv(mode, process.cwd(), '')
  
  return {
    plugins: [uni()],
    resolve: {
      alias: {
        '@': path.resolve(__dirname, 'src')
      }
    },
    // 定义环境变量
    define: {
      'process.env.NODE_ENV': JSON.stringify(mode)
    },
    // 开发服务器配置
    server: {
      port: 3001,
      open: false
    }
  }
})