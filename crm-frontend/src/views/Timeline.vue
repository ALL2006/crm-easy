<template>
  <div class="timeline-container">
    <div class="glass-card timeline-box">
      <div class="timeline-header">
        <span class="timeline-title">客户跟进时间线</span>
        <el-select v-model="selectedCustomerId" placeholder="选择客户" filterable style="width: 300px" @change="loadTimeline">
          <el-option v-for="customer in customerList" :key="customer.customerId"
                     :label="customer.customerName" :value="customer.customerId"></el-option>
        </el-select>
      </div>

      <div v-if="selectedCustomerId" v-loading="loading" class="timeline-content">
        <div class="customer-info-card">
          <div class="customer-info-header">
            <h2 class="customer-name gradient-text">{{ currentCustomer.customerName }}</h2>
            <el-tag :type="getStatusType(currentCustomer.status)">{{ getStatusName(currentCustomer.status) }}</el-tag>
          </div>
          <div class="customer-info-body">
            <div class="info-item">
              <span class="info-label">联系人:</span>
              <span>{{ currentCustomer.contactPerson }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">电话:</span>
              <span>{{ currentCustomer.phone }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">公司:</span>
              <span>{{ currentCustomer.companyName }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">跟进次数:</span>
              <span>{{ currentCustomer.followCount || 0 }} 次</span>
            </div>
          </div>
        </div>

        <div class="follow-timeline">
          <div class="timeline-item" v-for="(item, index) in timelineList" :key="item.recordId">
            <div class="timeline-dot" :style="{ background: getDotColor(item.followStatus) }"></div>
            <div class="timeline-content">
              <div class="timeline-date">{{ item.createTime }}</div>
              <div class="timeline-card glass-card">
                <div class="timeline-card-header">
                  <span class="follow-type">{{ getFollowTypeName(item.followType) }}</span>
                  <el-tag :type="getStatusType(item.followStatus)" size="small">{{ getStatusName(item.followStatus) }}</el-tag>
                </div>
                <div class="timeline-card-body">
                  <p class="follow-content">{{ item.followContent }}</p>
                  <div class="follow-needs" v-if="item.customerNeeds">
                    <strong>客户需求:</strong> {{ item.customerNeeds }}
                  </div>
                  <div class="follow-plan" v-if="item.nextPlan">
                    <strong>下一步计划:</strong> {{ item.nextPlan }}
                  </div>
                </div>
                <div class="timeline-card-footer">
                  <span class="follow-user">跟进人: {{ item.followUserName }}</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div v-else class="empty-state">
        <i class="el-icon-date"></i>
        <p>请选择客户查看跟进时间线</p>
      </div>
    </div>
  </div>
</template>

<script>
import { getFollowPage } from '@/api'
import { getCustomerPage } from '@/api'
import { getCustomerById } from '@/api'

export default {
  name: 'Timeline',
  data() {
    return {
      customerList: [],
      selectedCustomerId: null,
      currentCustomer: {},
      timelineList: [],
      loading: false
    }
  },
  mounted() {
    this.loadCustomerList()
    if (this.$route.query.customerId) {
      this.selectedCustomerId = parseInt(this.$route.query.customerId)
      this.loadTimeline()
    }
  },
  methods: {
    loadCustomerList() {
      getCustomerPage({ pageNo: 1, pageSize: 1000 }).then(res => {
        this.customerList = res.data.records
      })
    },
    loadTimeline() {
      if (!this.selectedCustomerId) return

      this.loading = true
      Promise.all([
        getCustomerById(this.selectedCustomerId),
        getFollowPage({ pageNo: 1, pageSize: 100, customerId: this.selectedCustomerId })
      ]).then(([customerRes, followRes]) => {
        this.currentCustomer = customerRes.data
        this.timelineList = followRes.data.records
      }).finally(() => {
        this.loading = false
      })
    },
    getStatusName(status) {
      const statusMap = ['初步接触', '需求确认', '方案报价', '谈判阶段', '已成交', '已失败']
      return statusMap[status] || '未知'
    },
    getStatusType(status) {
      const typeMap = ['info', '', 'warning', 'warning', 'success', 'danger']
      return typeMap[status] || 'info'
    },
    getFollowTypeName(type) {
      const typeMap = ['电话跟进', '面谈拜访', '微信沟通', '邮件联系']
      return typeMap[type] || '其他'
    },
    getDotColor(status) {
      const colorMap = ['#909399', '#2196f3', '#ff9800', '#ff9800', '#4caf50', '#f44336']
      return colorMap[status] || '#909399'
    }
  }
}
</script>

<style scoped>
.timeline-container {
  display: flex;
  flex-direction: column;
}

.timeline-box {
  padding: 24px;
  min-height: 600px;
}

.timeline-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.timeline-title {
  font-size: 18px;
  font-weight: 600;
  color: #2d3748;
}

.timeline-content {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.customer-info-card {
  padding: 20px;
  background: linear-gradient(135deg, rgba(102, 126, 234, 0.1) 0%, rgba(118, 75, 162, 0.1) 100%);
  border-radius: 12px;
  border: 1px solid rgba(102, 126, 234, 0.2);
}

.customer-info-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.customer-info-header .customer-name {
  font-size: 20px;
  font-weight: 700;
  margin: 0;
}

.customer-info-body {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 12px;
}

.info-item {
  display: flex;
  gap: 8px;
}

.info-label {
  font-weight: 500;
  color: #718096;
}

.follow-timeline {
  position: relative;
  padding-left: 30px;
}

.timeline-item {
  position: relative;
  padding-bottom: 24px;
}

.timeline-item:last-child {
  padding-bottom: 0;
}

.timeline-item:not(:last-child)::before {
  content: '';
  position: absolute;
  left: -34px;
  top: 20px;
  width: 2px;
  height: calc(100% - 20px);
  background: linear-gradient(to bottom, #667eea, #764ba2);
}

.timeline-dot {
  position: absolute;
  left: -40px;
  top: 0;
  width: 16px;
  height: 16px;
  border-radius: 50%;
  border: 3px solid white;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
  z-index: 1;
}

.timeline-date {
  font-size: 12px;
  color: #a0aec0;
  margin-bottom: 8px;
}

.timeline-card {
  padding: 16px;
  background: rgba(255, 255, 255, 0.8);
}

.timeline-card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.follow-type {
  font-weight: 600;
  color: #667eea;
}

.timeline-card-body {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 12px;
}

.follow-content {
  color: #4a5568;
  line-height: 1.6;
}

.follow-needs, .follow-plan {
  padding: 8px 12px;
  background: rgba(102, 126, 234, 0.1);
  border-radius: 6px;
  font-size: 14px;
}

.timeline-card-footer {
  font-size: 12px;
  color: #a0aec0;
}

.empty-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 80px 20px;
  color: #a0aec0;
}

.empty-state i {
  font-size: 64px;
  margin-bottom: 16px;
}
</style>
