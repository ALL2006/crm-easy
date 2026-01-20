<template>
  <div class="layout-container">
    <div class="top-nav">
      <div class="nav-left">
        <h1 class="logo gradient-text">Easy CRM</h1>
      </div>
      <div class="nav-center">
        <el-menu mode="horizontal" :default-active="activeMenu" router background-color="transparent" active-text-color="#667eea">
          <el-menu-item index="/dashboard">数据概览</el-menu-item>
          <el-menu-item index="/customer">客户管理</el-menu-item>
          <el-menu-item index="/follow">跟进记录</el-menu-item>
          <el-menu-item index="/timeline">时间线</el-menu-item>
        </el-menu>
      </div>
      <div class="nav-right">
        <el-dropdown @command="handleCommand">
          <span class="user-info">
            <i class="el-icon-user-solid"></i>
            {{ userInfo.realName || userInfo.username }}
          </span>
          <el-dropdown-menu slot="dropdown">
            <el-dropdown-item command="logout">退出登录</el-dropdown-item>
          </el-dropdown-menu>
        </el-dropdown>
      </div>
    </div>
    <div class="main-content">
      <router-view />
    </div>
  </div>
</template>

<script>
export default {
  name: 'Layout',
  computed: {
    activeMenu() {
      return this.$route.path
    },
    userInfo() {
      return this.$store.state.userInfo
    }
  },
  methods: {
    handleCommand(command) {
      if (command === 'logout') {
        this.$store.dispatch('logout')
        this.$router.push('/login')
      }
    }
  }
}
</script>

<style scoped>
.layout-container {
  min-height: 100vh;
  background: #f7fafc;
}

.top-nav {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  height: 64px;
  background: white;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.nav-left .logo {
  font-size: 24px;
  font-weight: 700;
  margin: 0;
}

.nav-center {
  flex: 1;
  display: flex;
  justify-content: center;
}

.nav-center .el-menu {
  border: none;
}

.nav-center .el-menu-item {
  font-size: 15px;
  padding: 0 20px;
}

.nav-right {
  margin-left: auto;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  padding: 8px 16px;
  border-radius: 8px;
  transition: background 0.2s;
}

.user-info:hover {
  background: #f7fafc;
}

.main-content {
  padding: 24px;
  max-width: 1400px;
  margin: 0 auto;
}
</style>
