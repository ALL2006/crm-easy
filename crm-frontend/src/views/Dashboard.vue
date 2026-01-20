<template>
  <div class="dashboard-container">
    <!-- 概览数据卡片 -->
    <el-row :gutter="20" class="stat-row">
      <el-col :span="6">
        <div class="stat-card purple">
          <div class="stat-label">总客户数</div>
          <div class="stat-value">{{ overview.totalCustomers || 0 }}</div>
          <div class="stat-icon"><i class="el-icon-user"></i></div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card cyan">
          <div class="stat-label">跟进记录</div>
          <div class="stat-value">{{ overview.totalFollows || 0 }}</div>
          <div class="stat-icon"><i class="el-icon-edit-outline"></i></div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card green">
          <div class="stat-label">正式客户</div>
          <div class="stat-value">{{ overview.formalCustomers || 0 }}</div>
          <div class="stat-icon"><i class="el-icon-success"></i></div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card orange">
          <div class="stat-label">忠诚客户</div>
          <div class="stat-value">{{ overview.loyalCustomers || 0 }}</div>
          <div class="stat-icon"><i class="el-icon-star-on"></i></div>
        </div>
      </el-col>
    </el-row>

    <!-- 提醒区域 -->
    <el-row :gutter="20" class="reminder-row" v-if="reminders.length > 0">
      <el-col :span="24">
        <div class="glass-card reminder-box">
          <div class="reminder-header">
            <i class="el-icon-bell"></i>
            <span>待办提醒 ({{ reminders.length }})</span>
          </div>
          <div class="reminder-list">
            <div class="reminder-item" v-for="(item, index) in reminders" :key="index" :class="item.priority">
              <span class="reminder-type">{{ item.type }}</span>
              <span class="reminder-content">{{ item.content }}</span>
              <el-tag :type="item.priority === 'urgent' ? 'danger' : 'warning'" size="small">{{ item.priority === 'urgent' ? '紧急' : '重要' }}</el-tag>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 图表区域 -->
    <el-row :gutter="20" class="chart-row">
      <el-col :span="12">
        <div class="glass-card chart-card">
          <div class="card-header">
            <span>客户类型分布</span>
          </div>
          <div ref="customerTypeChart" style="height: 300px"></div>
        </div>
      </el-col>
      <el-col :span="12">
        <div class="glass-card chart-card">
          <div class="card-header">
            <span>来源渠道分布</span>
          </div>
          <div ref="sourceChart" style="height: 300px"></div>
        </div>
      </el-col>
    </el-row>

    <!-- 销售漏斗 -->
    <el-row :gutter="20" class="chart-row">
      <el-col :span="24">
        <div class="glass-card chart-card">
          <div class="card-header">
            <span>销售漏斗</span>
          </div>
          <div ref="funnelChart" style="height: 350px"></div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import * as echarts from 'echarts'
import { getOverview, getCustomerTypeDistribution, getSourceChannelDistribution, getSalesFunnelData, getTodayReminders, getOverdueReminders } from '@/api'

export default {
  name: 'Dashboard',
  data() {
    return {
      overview: {},
      customerTypeList: [],
      sourceChannelList: [],
      funnelData: [],
      reminders: []
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    loadData() {
      Promise.all([
        getOverview(),
        getCustomerTypeDistribution(),
        getSourceChannelDistribution(),
        getSalesFunnelData(),
        getTodayReminders(),
        getOverdueReminders()
      ]).then(([overviewRes, typeRes, sourceRes, funnelRes, todayRes, overdueRes]) => {
        this.overview = overviewRes.data
        this.customerTypeList = typeRes.data
        this.sourceChannelList = sourceRes.data
        this.funnelData = funnelRes.data
        this.reminders = [...todayRes.data, ...overdueRes.data]

        this.$nextTick(() => {
          this.initCustomerTypeChart()
          this.initSourceChart()
          this.initFunnelChart()
        })
      })
    },
    initCustomerTypeChart() {
      const chart = echarts.init(this.$refs.customerTypeChart)
      const option = {
        tooltip: {
          trigger: 'item',
          formatter: '{b}: {c} ({d}%)'
        },
        legend: {
          orient: 'vertical',
          left: 'left'
        },
        series: [{
          type: 'pie',
          radius: ['40%', '70%'],
          itemStyle: {
            borderRadius: 10,
            borderColor: '#fff',
            borderWidth: 2
          },
          label: {
            show: true,
            formatter: '{b}: {d}%'
          },
          data: this.customerTypeList.map(item => ({
            value: item.count,
            name: item.typeName,
            itemStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 1, 1, [
                { offset: 0, color: item.color },
                { offset: 1, color: this.lightenColor(item.color, 30) }
              ])
            }
          }))
        }]
      }
      chart.setOption(option)
    },
    initSourceChart() {
      const chart = echarts.init(this.$refs.sourceChart)
      const option = {
        tooltip: {
          trigger: 'item',
          formatter: '{b}: {c} ({d}%)'
        },
        legend: {
          orient: 'vertical',
          left: 'left'
        },
        series: [{
          type: 'pie',
          radius: ['40%', '70%'],
          itemStyle: {
            borderRadius: 10,
            borderColor: '#fff',
            borderWidth: 2
          },
          label: {
            show: true,
            formatter: '{b}: {d}%'
          },
          data: this.sourceChannelList.map(item => ({
            value: item.count,
            name: item.channelName,
            itemStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 1, 1, [
                { offset: 0, color: item.color },
                { offset: 1, color: this.lightenColor(item.color, 30) }
              ])
            }
          }))
        }]
      }
      chart.setOption(option)
    },
    initFunnelChart() {
      const chart = echarts.init(this.$refs.funnelChart)
      const option = {
        tooltip: {
          trigger: 'item',
          formatter: '{b}: {c} (转化率: {d}%)'
        },
        series: [{
          type: 'funnel',
          left: '10%',
          top: 60,
          bottom: 60,
          width: '80%',
          min: 0,
          max: Math.max(...this.funnelData.map(d => d.count)),
          minSize: '0%',
          maxSize: '100%',
          sort: 'descending',
          gap: 2,
          label: {
            show: true,
            position: 'inside',
            formatter: '{b}: {c}',
            fontSize: 14,
            color: '#fff'
          },
          itemStyle: {
            borderColor: '#fff',
            borderWidth: 1
          },
          emphasis: {
            label: {
              fontSize: 16
            }
          },
          data: this.funnelData.map(item => ({
            value: item.count,
            name: item.stageName,
            itemStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: item.color },
                { offset: 1, color: this.lightenColor(item.color, 20) }
              ])
            }
          }))
        }]
      }
      chart.setOption(option)
    },
    lightenColor(color, percent) {
      const num = parseInt(color.replace('#', ''), 16)
      const amt = Math.round(2.55 * percent)
      const R = (num >> 16) + amt
      const G = (num >> 8 & 0x00FF) + amt
      const B = (num & 0x0000FF) + amt
      return '#' + (0x1000000 + (R < 255 ? R < 1 ? 0 : R : 255) * 0x10000 + (G < 255 ? G < 1 ? 0 : G : 255) * 0x100 + (B < 255 ? B < 1 ? 0 : B : 255)).toString(16).slice(1)
    }
  }
}
</script>

<style scoped>
.dashboard-container {
  padding: 0;
}

.stat-row {
  margin-bottom: 20px;
}

.stat-card {
  padding: 24px;
  border-radius: 16px;
  color: white;
  position: relative;
  overflow: hidden;
}

.stat-card.purple {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.stat-card.cyan {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.stat-card.green {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
}

.stat-card.orange {
  background: linear-gradient(135deg, #fa709a 0%, #fee140 100%);
}

.stat-value {
  font-size: 32px;
  font-weight: 700;
}

.stat-icon {
  position: absolute;
  right: 20px;
  top: 50%;
  transform: translateY(-50%);
  font-size: 48px;
  opacity: 0.3;
}

.reminder-row {
  margin-bottom: 20px;
}

.reminder-box {
  padding: 20px;
}

.reminder-header {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 16px;
  color: #667eea;
}

.reminder-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.reminder-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 16px;
  background: rgba(255, 255, 255, 0.5);
  border-radius: 8px;
  border-left: 3px solid #ddd;
}

.reminder-item.urgent {
  border-left-color: #f44336;
  background: rgba(244, 67, 54, 0.1);
}

.reminder-item.high {
  border-left-color: #ff9800;
  background: rgba(255, 152, 0, 0.1);
}

.reminder-type {
  font-weight: 600;
  color: #667eea;
  min-width: 70px;
}

.reminder-content {
  flex: 1;
  color: #4a5568;
}

.chart-row {
  margin-bottom: 20px;
}

.chart-card {
  padding: 20px;
  min-height: 400px;
}

.card-header {
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 16px;
  color: #2d3748;
}
</style>
