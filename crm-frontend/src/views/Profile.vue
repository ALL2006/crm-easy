<template>
  <div class="profile-container">
    <div class="glass-card profile-box">
      <div class="profile-header">
        <el-button icon="el-icon-back" size="small" @click="$router.back()">返回</el-button>
        <h2 class="gradient-text">客户画像</h2>
      </div>

      <div v-loading="loading">
        <div class="customer-header">
          <div class="customer-avatar">
            <i class="el-icon-user-solid"></i>
          </div>
          <div class="customer-title">
            <h1>{{ customer.customerName }}</h1>
            <p>{{ customer.companyName }}</p>
          </div>
          <div class="customer-badges">
            <el-tag :type="getStatusType(customer.status)">{{ getStatusName(customer.status) }}</el-tag>
          </div>
        </div>

        <!-- 客户画像雷达图 -->
        <div class="profile-section">
          <h3 class="section-title"><i class="el-icon-data-analysis"></i> 客户画像分析</h3>
          <div class="radar-chart-container">
            <div ref="radarChart" style="height: 400px"></div>
          </div>
        </div>

        <!-- 客户基本信息 -->
        <div class="profile-section">
          <h3 class="section-title"><i class="el-icon-document"></i> 基本信息</h3>
          <div class="info-grid">
            <div class="info-row">
              <span class="info-label">客户名称</span>
              <span class="info-value">{{ customer.customerName }}</span>
            </div>
            <div class="info-row">
              <span class="info-label">联系人</span>
              <span class="info-value">{{ customer.contactPerson }}</span>
            </div>
            <div class="info-row">
              <span class="info-label">电话</span>
              <span class="info-value">{{ customer.phone }}</span>
            </div>
            <div class="info-row">
              <span class="info-label">微信</span>
              <span class="info-value">{{ customer.wechat || '-' }}</span>
            </div>
            <div class="info-row">
              <span class="info-label">邮箱</span>
              <span class="info-value">{{ customer.email || '-' }}</span>
            </div>
            <div class="info-row">
              <span class="info-label">公司名称</span>
              <span class="info-value">{{ customer.companyName }}</span>
            </div>
            <div class="info-row">
              <span class="info-label">行业</span>
              <span class="info-value">{{ customer.industry }}</span>
            </div>
            <div class="info-row">
              <span class="info-label">地区</span>
              <span class="info-value">{{ customer.region }}</span>
            </div>
            <div class="info-row">
              <span class="info-label">跟进次数</span>
              <span class="info-value">{{ customer.followCount || 0 }} 次</span>
            </div>
            <div class="info-row">
              <span class="info-label">最后跟进</span>
              <span class="info-value">{{ customer.lastFollowTime || '-' }}</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from 'echarts'
import { getCustomerById, getCustomerProfile } from '@/api'

export default {
  name: 'Profile',
  data() {
    return {
      customerId: null,
      customer: {},
      profileData: {},
      loading: false
    }
  },
  mounted() {
    this.customerId = this.$route.params.id
    this.loadData()
  },
  methods: {
    loadData() {
      this.loading = true
      Promise.all([
        getCustomerById(this.customerId),
        getCustomerProfile(this.customerId)
      ]).then(([customerRes, profileRes]) => {
        this.customer = customerRes.data
        this.profileData = profileRes.data
        this.$nextTick(() => {
          this.initRadarChart()
        })
      }).finally(() => {
        this.loading = false
      })
    },
    initRadarChart() {
      const chart = echarts.init(this.$refs.radarChart)
      const option = {
        tooltip: {},
        radar: {
          indicator: [
            { name: '消费力', max: 100 },
            { name: '活跃度', max: 100 },
            { name: '忠诚度', max: 100 },
            { name: '潜力', max: 100 },
            { name: '满意度', max: 100 }
          ],
          radius: 65,
          axisName: {
            color: '#667eea',
            fontSize: 14
          },
          splitArea: {
            areaStyle: {
              color: ['rgba(102, 126, 234, 0.05)', 'rgba(102, 126, 234, 0.1)']
            }
          },
          axisLine: {
            lineStyle: {
              color: 'rgba(102, 126, 234, 0.3)'
            }
          },
          splitLine: {
            lineStyle: {
              color: 'rgba(102, 126, 234, 0.3)'
            }
          }
        },
        series: [{
          type: 'radar',
          data: [{
            value: [
              this.profileData.consumption || 50,
              this.profileData.activity || 50,
              this.profileData.loyalty || 50,
              this.profileData.potential || 50,
              this.profileData.satisfaction || 50
            ],
            name: '客户画像',
            areaStyle: {
              color: new echarts.graphic.RadialGradient(0.5, 0.5, 1, [
                { offset: 0, color: 'rgba(102, 126, 234, 0.1)' },
                { offset: 1, color: 'rgba(102, 126, 234, 0.5)' }
              ])
            },
            lineStyle: {
              color: '#667eea',
              width: 2
            },
            itemStyle: {
              color: '#667eea'
            }
          }]
        }]
      }
      chart.setOption(option)
    },
    getStatusName(status) {
      const statusMap = ['潜在客户', '意向客户', '正式客户', '流失客户']
      return statusMap[status] || '未知'
    },
    getStatusType(status) {
      const typeMap = ['info', 'warning', 'success', 'danger']
      return typeMap[status] || 'info'
    }
  }
}
</script>

<style scoped>
.profile-container {
  display: flex;
  flex-direction: column;
}

.profile-box {
  padding: 24px;
}

.profile-header {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 1px solid #e5e7eb;
}

.profile-header h2 {
  font-size: 24px;
  margin: 0;
}

.customer-header {
  display: flex;
  align-items: center;
  gap: 20px;
  padding: 24px;
  background: linear-gradient(135deg, rgba(102, 126, 234, 0.1) 0%, rgba(118, 75, 162, 0.1) 100%);
  border-radius: 12px;
  margin-bottom: 24px;
}

.customer-avatar {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 36px;
}

.customer-title h1 {
  font-size: 24px;
  margin: 0 0 8px 0;
}

.customer-title p {
  color: #718096;
  margin: 0;
}

.profile-section {
  margin-bottom: 32px;
}

.section-title {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 18px;
  font-weight: 600;
  color: #2d3748;
  margin-bottom: 16px;
}

.radar-chart-container {
  padding: 20px;
  background: rgba(255, 255, 255, 0.5);
  border-radius: 12px;
}

.info-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16px;
}

.info-row {
  display: flex;
  justify-content: space-between;
  padding: 12px 16px;
  background: rgba(255, 255, 255, 0.5);
  border-radius: 8px;
}

.info-label {
  font-weight: 500;
  color: #718096;
}

.info-value {
  font-weight: 600;
  color: #2d3748;
}
</style>
