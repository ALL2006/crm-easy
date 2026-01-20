<template>
  <div class="follow-container">
    <div class="glass-card follow-box">
      <div class="follow-header">
        <span class="follow-title">跟进记录</span>
        <el-button type="primary" size="small" class="gradient-btn" icon="el-icon-plus" @click="handleAdd">新增跟进</el-button>
      </div>

      <el-timeline v-loading="loading">
        <el-timeline-item v-for="item in followList" :key="item.recordId"
                         :timestamp="item.createTime" placement="top"
                         :color="getTimelineColor(item.followStatus)">
          <el-card class="follow-card">
            <div class="follow-card-header">
              <span class="customer-name">{{ item.customerName }}</span>
              <el-tag :type="getStatusType(item.followStatus)" size="small">{{ getStatusName(item.followStatus) }}</el-tag>
            </div>
            <div class="follow-card-body">
              <div class="follow-item">
                <span class="follow-label">跟进方式:</span>
                <span>{{ getFollowTypeName(item.followType) }}</span>
              </div>
              <div class="follow-item">
                <span class="follow-label">跟进内容:</span>
                <p>{{ item.followContent }}</p>
              </div>
              <div class="follow-item" v-if="item.customerNeeds">
                <span class="follow-label">客户需求:</span>
                <p>{{ item.customerNeeds }}</p>
              </div>
              <div class="follow-item" v-if="item.nextPlan">
                <span class="follow-label">下一步计划:</span>
                <p>{{ item.nextPlan }}</p>
              </div>
              <div class="follow-item" v-if="item.nextFollowTime">
                <span class="follow-label">下次跟进:</span>
                <span>{{ item.nextFollowTime }}</span>
              </div>
            </div>
            <div class="follow-card-footer">
              <span class="follow-user">跟进人: {{ item.followUserName }}</span>
              <div>
                <el-button type="text" size="small" @click="handleEdit(item)">编辑</el-button>
                <el-button type="text" size="small" style="color: #f44336" @click="handleDelete(item)">删除</el-button>
              </div>
            </div>
          </el-card>
        </el-timeline-item>
      </el-timeline>

      <el-pagination
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="pageNo"
        :page-sizes="[10, 20, 50]"
        :page-size="pageSize"
        layout="total, sizes, prev, pager, next"
        :total="total">
      </el-pagination>
    </div>

    <!-- 跟进表单对话框 -->
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="600px" :close-on-click-modal="false">
      <el-form :model="form" :rules="rules" ref="form" label-width="100px">
        <el-form-item label="客户" prop="customerId">
          <el-select v-model="form.customerId" placeholder="请选择客户" filterable style="width: 100%">
            <el-option v-for="customer in customerList" :key="customer.customerId"
                       :label="customer.customerName" :value="customer.customerId"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="跟进方式" prop="followType">
          <el-select v-model="form.followType" placeholder="请选择跟进方式" style="width: 100%">
            <el-option label="电话" :value="0"></el-option>
            <el-option label="面谈" :value="1"></el-option>
            <el-option label="微信" :value="2"></el-option>
            <el-option label="邮件" :value="3"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="跟进内容" prop="followContent">
          <el-input v-model="form.followContent" type="textarea" :rows="4" placeholder="请输入跟进内容"></el-input>
        </el-form-item>
        <el-form-item label="客户需求">
          <el-input v-model="form.customerNeeds" type="textarea" :rows="3" placeholder="请输入客户需求"></el-input>
        </el-form-item>
        <el-form-item label="下一步计划">
          <el-input v-model="form.nextPlan" type="textarea" :rows="2" placeholder="请输入下一步计划"></el-input>
        </el-form-item>
        <el-form-item label="跟进状态" prop="followStatus">
          <el-select v-model="form.followStatus" placeholder="请选择跟进状态" style="width: 100%">
            <el-option label="初步接触" :value="0"></el-option>
            <el-option label="需求确认" :value="1"></el-option>
            <el-option label="方案报价" :value="2"></el-option>
            <el-option label="谈判阶段" :value="3"></el-option>
            <el-option label="已成交" :value="4"></el-option>
            <el-option label="已失败" :value="5"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="下次跟进时间">
          <el-date-picker v-model="form.nextFollowTime" type="datetime" placeholder="选择日期时间" style="width: 100%"></el-date-picker>
        </el-form-item>
      </el-form>
      <span slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" class="gradient-btn" @click="submitForm">确定</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import { getFollowPage, saveFollowRecord, deleteFollowRecord } from '@/api'
import { getCustomerPage } from '@/api'

export default {
  name: 'Follow',
  data() {
    return {
      followList: [],
      customerList: [],
      loading: false,
      pageNo: 1,
      pageSize: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '新增跟进',
      form: {},
      rules: {
        customerId: [{ required: true, message: '请选择客户', trigger: 'change' }],
        followType: [{ required: true, message: '请选择跟进方式', trigger: 'change' }],
        followContent: [{ required: true, message: '请输入跟进内容', trigger: 'blur' }],
        followStatus: [{ required: true, message: '请选择跟进状态', trigger: 'change' }]
      }
    }
  },
  mounted() {
    this.loadData()
    this.loadCustomerList()
  },
  methods: {
    loadData() {
      this.loading = true
      getFollowPage({
        pageNo: this.pageNo,
        pageSize: this.pageSize
      }).then(res => {
        this.followList = res.data.records
        this.total = res.data.total
      }).finally(() => {
        this.loading = false
      })
    },
    loadCustomerList() {
      getCustomerPage({ pageNo: 1, pageSize: 1000 }).then(res => {
        this.customerList = res.data.records
      })
    },
    handleSizeChange(val) {
      this.pageSize = val
      this.loadData()
    },
    handleCurrentChange(val) {
      this.pageNo = val
      this.loadData()
    },
    handleAdd() {
      this.dialogTitle = '新增跟进'
      this.form = {
        followType: 0,
        followStatus: 0
      }
      this.dialogVisible = true
    },
    handleEdit(item) {
      this.dialogTitle = '编辑跟进'
      this.form = { ...item }
      this.dialogVisible = true
    },
    handleDelete(item) {
      this.$confirm('确定删除该跟进记录吗?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        deleteFollowRecord(item.recordId).then(() => {
          this.$message.success('删除成功')
          this.loadData()
        })
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          saveFollowRecord(this.form).then(() => {
            this.$message.success('保存成功')
            this.dialogVisible = false
            this.loadData()
          })
        }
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
      const typeMap = ['电话', '面谈', '微信', '邮件']
      return typeMap[type] || '未知'
    },
    getTimelineColor(status) {
      const colorMap = ['#909399', '#2196f3', '#ff9800', '#ff9800', '#4caf50', '#f44336']
      return colorMap[status] || '#909399'
    }
  }
}
</script>

<style scoped>
.follow-container {
  display: flex;
  flex-direction: column;
}

.follow-box {
  padding: 24px;
}

.follow-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.follow-title {
  font-size: 18px;
  font-weight: 600;
  color: #2d3748;
}

.follow-card {
  margin-bottom: 16px;
  border: none;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.follow-card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.customer-name {
  font-size: 16px;
  font-weight: 600;
  color: #667eea;
}

.follow-card-body {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 12px;
}

.follow-item {
  display: flex;
  gap: 8px;
}

.follow-label {
  font-weight: 500;
  color: #718096;
  min-width: 80px;
}

.follow-card-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 12px;
  border-top: 1px solid #e5e7eb;
}

.follow-user {
  font-size: 12px;
  color: #a0aec0;
}

.el-pagination {
  margin-top: 20px;
  text-align: right;
}
</style>
