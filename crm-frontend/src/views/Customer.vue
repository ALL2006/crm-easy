<template>
  <div class="customer-container">
    <div class="glass-card search-box">
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="关键词">
          <el-input v-model="searchForm.keyword" placeholder="客户名称/联系人/电话" clearable></el-input>
        </el-form-item>
        <el-form-item label="客户类型">
          <el-select v-model="searchForm.customerType" placeholder="请选择" clearable>
            <el-option label="潜在客户" :value="0"></el-option>
            <el-option label="意向客户" :value="1"></el-option>
            <el-option label="正式客户" :value="2"></el-option>
            <el-option label="流失客户" :value="3"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="来源渠道">
          <el-select v-model="searchForm.sourceChannel" placeholder="请选择" clearable>
            <el-option label="网络推广" :value="0"></el-option>
            <el-option label="广告投放" :value="1"></el-option>
            <el-option label="转介绍" :value="2"></el-option>
            <el-option label="自主开发" :value="3"></el-option>
            <el-option label="合作伙伴" :value="4"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" class="gradient-btn" @click="loadData">查询</el-button>
          <el-button @click="resetSearch">重置</el-button>
        </el-form-item>
      </el-form>
    </div>

    <div class="glass-card table-box">
      <div class="table-header">
        <span class="table-title">客户列表</span>
        <el-button type="primary" size="small" class="gradient-btn" icon="el-icon-plus" @click="handleAdd">新增客户</el-button>
      </div>

      <el-table :data="tableData" style="width: 100%" v-loading="loading">
        <el-table-column prop="customerId" label="ID" width="60"></el-table-column>
        <el-table-column prop="customerName" label="客户名称" width="150"></el-table-column>
        <el-table-column prop="contactPerson" label="联系人" width="100"></el-table-column>
        <el-table-column prop="phone" label="电话" width="120"></el-table-column>
        <el-table-column prop="companyName" label="公司名称" width="150"></el-table-column>
        <el-table-column prop="industry" label="行业" width="100"></el-table-column>
        <el-table-column prop="region" label="地区" width="100"></el-table-column>
        <el-table-column label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="getStatusType(scope.row.status)" size="small">{{ getStatusName(scope.row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" fixed="right" width="200">
          <template slot-scope="scope">
            <el-button type="text" size="small" @click="handleView(scope.row)">查看</el-button>
            <el-button type="text" size="small" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button type="text" size="small" style="color: #f44336" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="pageNo"
        :page-sizes="[10, 20, 50, 100]"
        :page-size="pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total">
      </el-pagination>
    </div>

    <!-- 客户表单对话框 -->
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="600px" :close-on-click-modal="false">
      <el-form :model="form" :rules="rules" ref="form" label-width="100px">
        <el-form-item label="客户名称" prop="customerName">
          <el-input v-model="form.customerName" placeholder="请输入客户名称"></el-input>
        </el-form-item>
        <el-form-item label="联系人" prop="contactPerson">
          <el-input v-model="form.contactPerson" placeholder="请输入联系人"></el-input>
        </el-form-item>
        <el-form-item label="电话" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入电话"></el-input>
        </el-form-item>
        <el-form-item label="微信">
          <el-input v-model="form.wechat" placeholder="请输入微信号"></el-input>
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="form.email" placeholder="请输入邮箱"></el-input>
        </el-form-item>
        <el-form-item label="公司名称">
          <el-input v-model="form.companyName" placeholder="请输入公司名称"></el-input>
        </el-form-item>
        <el-form-item label="行业">
          <el-input v-model="form.industry" placeholder="请输入行业"></el-input>
        </el-form-item>
        <el-form-item label="客户类型" prop="customerType">
          <el-select v-model="form.customerType" placeholder="请选择客户类型" style="width: 100%">
            <el-option label="潜在客户" :value="0"></el-option>
            <el-option label="意向客户" :value="1"></el-option>
            <el-option label="正式客户" :value="2"></el-option>
            <el-option label="流失客户" :value="3"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="来源渠道" prop="sourceChannel">
          <el-select v-model="form.sourceChannel" placeholder="请选择来源渠道" style="width: 100%">
            <el-option label="网络推广" :value="0"></el-option>
            <el-option label="广告投放" :value="1"></el-option>
            <el-option label="转介绍" :value="2"></el-option>
            <el-option label="自主开发" :value="3"></el-option>
            <el-option label="合作伙伴" :value="4"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="地区">
          <el-input v-model="form.region" placeholder="请输入地区"></el-input>
        </el-form-item>
        <el-form-item label="详细地址">
          <el-input v-model="form.address" type="textarea" placeholder="请输入详细地址"></el-input>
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
import { getCustomerPage, saveCustomer, deleteCustomer } from '@/api'

export default {
  name: 'Customer',
  data() {
    return {
      searchForm: {
        keyword: '',
        customerType: null,
        sourceChannel: null
      },
      tableData: [],
      loading: false,
      pageNo: 1,
      pageSize: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '新增客户',
      form: {},
      rules: {
        customerName: [{ required: true, message: '请输入客户名称', trigger: 'blur' }],
        contactPerson: [{ required: true, message: '请输入联系人', trigger: 'blur' }],
        phone: [{ required: true, message: '请输入电话', trigger: 'blur' }],
        customerType: [{ required: true, message: '请选择客户类型', trigger: 'change' }],
        sourceChannel: [{ required: true, message: '请选择来源渠道', trigger: 'change' }]
      }
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    loadData() {
      this.loading = true
      getCustomerPage({
        pageNo: this.pageNo,
        pageSize: this.pageSize,
        ...this.searchForm
      }).then(res => {
        this.tableData = res.data.records
        this.total = res.data.total
      }).finally(() => {
        this.loading = false
      })
    },
    resetSearch() {
      this.searchForm = {
        keyword: '',
        customerType: null,
        sourceChannel: null
      }
      this.loadData()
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
      this.dialogTitle = '新增客户'
      this.form = {
        customerType: 0,
        sourceChannel: 0,
        status: 0,
        archiveStatus: 0
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.dialogTitle = '编辑客户'
      this.form = { ...row }
      this.dialogVisible = true
    },
    handleView(row) {
      this.$router.push('/profile/' + row.customerId)
    },
    handleDelete(row) {
      this.$confirm('确定删除该客户吗?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        deleteCustomer(row.customerId).then(() => {
          this.$message.success('删除成功')
          this.loadData()
        })
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          saveCustomer(this.form).then(() => {
            this.$message.success('保存成功')
            this.dialogVisible = false
            this.loadData()
          })
        }
      })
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
.customer-container {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.search-box, .table-box {
  padding: 20px;
}

.search-form {
  margin-bottom: 0;
}

.table-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.table-title {
  font-size: 16px;
  font-weight: 600;
  color: #2d3748;
}

.el-pagination {
  margin-top: 16px;
  text-align: right;
}
</style>
