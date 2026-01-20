# Easy CRM System

一个功能完整的现代化客户关系管理系统，采用前后端分离架构。

---

## 技术栈

| 层级 | 技术 |
|------|------|
| 后端 | Spring Boot 2.7.18 + Spring Security + JWT + MyBatis-Plus |
| 前端 | Vue 2.6.14 + Element UI + Vuex + Vue Router + Axios |
| 数据库 | MySQL 8.0+ |

---

## 一、环境准备

### 1. 必需软件

#### (1) JDK 1.8+

**Windows 下载命令（使用 Chocolatey）：**
```powershell
# 首先安装 Chocolatey（如果未安装）
Set-ExecutionPolicy Bypass -Scope Process -Force; [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))

# 安装 JDK
choco install openjdk8 -y
```

**验证安装：**
```powershell
java -version
# 应输出: openjdk version "1.8.x_xxx"
```

---

#### (2) Maven 3.6+

**Windows 下载命令（使用 Chocolatey）：**
```powershell
choco install maven -y
```

**验证安装：**
```powershell
mvn -version
# 应输出: Apache Maven 3.x.x
```

---

#### (3) Node.js 14+

**Windows 下载命令（使用 Chocolatey）：**
```powershell
choco install nodejs -y
```

**验证安装：**
```powershell
node -v
# 应输出: v14.x.x 或更高

npm -v
# 应输出: 6.x.x 或更高
```

---

#### (4) MySQL 8.0+

**Windows 下载地址：**
```
https://dev.mysql.com/downloads/mysql/
```

选择 **MySQL Installer for Windows** 下载安装。

**验证安装：**
```powershell
mysql --version
# 应输出: mysql  Ver 8.0.x
```

---

### 2. 可选：配置 npm 国内镜像（加速下载）

```powershell
npm config set registry https://registry.npmmirror.com
npm config get registry
# 应输出: https://registry.npmmirror.com
```

---

## 二、克隆项目

```bash
git clone https://gitee.com/haobinjun/easy-crm-system.git
cd easy-crm-system
```

---

## 三、手动创建数据库

### 1. 登录 MySQL

```bash
mysql -u root -p
# 输入你的 MySQL 密码
```

### 2. 创建数据库

```sql
CREATE DATABASE easy_crm CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE easy_crm;
```

### 3. 创建数据表

#### 用户表
```sql
CREATE TABLE crm_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    real_name VARCHAR(50) COMMENT '真实姓名',
    phone VARCHAR(20) COMMENT '手机号',
    email VARCHAR(100) COMMENT '邮箱',
    role VARCHAR(20) DEFAULT 'USER' COMMENT '角色: ADMIN/USER',
    status TINYINT DEFAULT 1 COMMENT '状态: 1启用 0禁用',
    deleted TINYINT DEFAULT 0 COMMENT '删除标记: 0未删 1已删',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';
```

#### 客户等级表
```sql
CREATE TABLE crm_customer_grade (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '等级ID',
    grade_name VARCHAR(50) NOT NULL COMMENT '等级名称',
    grade_level INT NOT NULL COMMENT '等级级别',
    discount DECIMAL(5,2) DEFAULT 1.00 COMMENT '折扣率',
    deleted TINYINT DEFAULT 0 COMMENT '删除标记',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户等级表';
```

#### 客户标签表
```sql
CREATE TABLE crm_customer_tag (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '标签ID',
    tag_name VARCHAR(50) NOT NULL COMMENT '标签名称',
    tag_color VARCHAR(20) COMMENT '标签颜色',
    deleted TINYINT DEFAULT 0 COMMENT '删除标记',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户标签表';
```

#### 客户表
```sql
CREATE TABLE crm_customer (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '客户ID',
    customer_name VARCHAR(100) NOT NULL COMMENT '客户姓名',
    gender VARCHAR(10) COMMENT '性别',
    phone VARCHAR(20) COMMENT '手机号',
    email VARCHAR(100) COMMENT '邮箱',
    wechat VARCHAR(50) COMMENT '微信号',
    company VARCHAR(200) COMMENT '公司名称',
    position VARCHAR(100) COMMENT '职位',
    industry VARCHAR(100) COMMENT '行业',
    source_channel VARCHAR(50) COMMENT '来源渠道',
    customer_type VARCHAR(20) DEFAULT 'POTENTIAL' COMMENT '客户类型',
    grade_id BIGINT COMMENT '客户等级ID',
    status VARCHAR(20) DEFAULT 'NEW' COMMENT '客户状态',
    address VARCHAR(500) COMMENT '地址',
    remark VARCHAR(1000) COMMENT '备注',
    owner_id BIGINT COMMENT '负责人ID',
    follow_count INT DEFAULT 0 COMMENT '跟进次数',
    last_follow_time DATETIME COMMENT '最后跟进时间',
    consume_score INT DEFAULT 50 COMMENT '消费力评分',
    active_score INT DEFAULT 50 COMMENT '活跃度评分',
    loyalty_score INT DEFAULT 50 COMMENT '忠诚度评分',
    potential_score INT DEFAULT 50 COMMENT '潜力评分',
    satisfaction_score INT DEFAULT 50 COMMENT '满意度评分',
    deleted TINYINT DEFAULT 0 COMMENT '删除标记',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (grade_id) REFERENCES crm_customer_grade(id),
    FOREIGN KEY (owner_id) REFERENCES crm_user(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户表';
```

#### 跟进记录表
```sql
CREATE TABLE crm_follow_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '记录ID',
    customer_id BIGINT NOT NULL COMMENT '客户ID',
    follow_user_id BIGINT NOT NULL COMMENT '跟进人ID',
    follow_method VARCHAR(20) COMMENT '跟进方式: PHONE/MEETING/WECHAT/EMAIL',
    follow_content TEXT COMMENT '跟进内容',
    next_plan VARCHAR(500) COMMENT '下一步计划',
    next_follow_time DATETIME COMMENT '下次跟进时间',
    customer_demand VARCHAR(500) COMMENT '客户需求',
    follow_status VARCHAR(20) DEFAULT 'COMPLETED' COMMENT '跟进状态',
    deleted TINYINT DEFAULT 0 COMMENT '删除标记',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (customer_id) REFERENCES crm_customer(id),
    FOREIGN KEY (follow_user_id) REFERENCES crm_user(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='跟进记录表';
```

#### 销售漏斗表
```sql
CREATE TABLE crm_sales_funnel (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '漏斗ID',
    customer_id BIGINT NOT NULL COMMENT '客户ID',
    stage VARCHAR(50) COMMENT '阶段',
    amount DECIMAL(15,2) COMMENT '金额',
    probability INT COMMENT '成交概率',
    expected_deal_date DATE COMMENT '预计成交日期',
    remark VARCHAR(500) COMMENT '备注',
    deleted TINYINT DEFAULT 0 COMMENT '删除标记',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (customer_id) REFERENCES crm_customer(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='销售漏斗表';
```

### 4. 插入初始数据

#### 插入管理员用户（密码: admin123）
```sql
INSERT INTO crm_user (username, password, real_name, role) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '系统管理员', 'ADMIN');
```

#### 插入默认客户等级
```sql
INSERT INTO crm_customer_grade (grade_name, grade_level, discount) VALUES
('普通客户', 1, 1.00),
('重点客户', 2, 0.95),
('VIP客户', 3, 0.90);
```

#### 插入默认客户标签
```sql
INSERT INTO crm_customer_tag (tag_name, tag_color) VALUES
('潜在客户', '#409EFF'),
('高意向', '#67C23A'),
('待跟进', '#E6A23C'),
('已成交', '#F56C6C');
```

### 5. 退出 MySQL
```sql
EXIT;
```

---

## 四、配置后端

### 1. 修改数据库配置

编辑 `crm-backend/src/main/resources/application.yml`，修改数据库用户名和密码：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/easy_crm?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: root          # 改成你的 MySQL 用户名
    password: your_password  # 改成你的 MySQL 密码
```

---

## 五、启动项目

### 1. 启动后端

**方式一：使用 Maven 命令**
```bash
cd crm-backend
mvn clean install
mvn spring-boot:run
```

**方式二：使用 IDE**
- 用 IntelliJ IDEA 打开 `crm-backend` 目录
- 运行 `CrmBackendApplication.java`

**成功标志：控制台输出 `Started CrmBackendApplication`**

---

### 2. 启动前端

**新开一个命令行窗口：**
```bash
cd crm-frontend

# 首次运行需要安装依赖
npm install

# 启动开发服务器
npm run dev
```

**成功标志：浏览器自动打开 http://localhost:5174**

---

## 六、登录系统

```
用户名: admin
密码: admin123
```

---

## 七、项目结构

```
easy-crm-system/
├── crm-backend/                 # Spring Boot 后端
│   ├── src/main/java/com/easy/crm/
│   │   ├── config/             # 配置类
│   │   ├── controller/         # REST API
│   │   ├── service/            # 业务逻辑
│   │   ├── mapper/             # 数据访问
│   │   ├── entity/             # 实体类
│   │   ├── dto/                # 数据传输对象
│   │   ├── filter/             # JWT 过滤器
│   │   └── exception/          # 异常处理
│   └── src/main/resources/
│       ├── application.yml      # 配置文件
│       └── mapper/             # MyBatis 映射
│
├── crm-frontend/               # Vue 前端
│   ├── src/
│   │   ├── api/                # API 封装
│   │   ├── components/         # 公共组件
│   │   ├── router/             # 路由配置
│   │   ├── store/              # Vuex 状态管理
│   │   ├── utils/              # 工具函数
│   │   └── views/              # 页面组件
│   └── public/
│
└── README.md                   # 本文档
```

---

## 八、常见问题

| 问题 | 解决方案 |
|------|----------|
| 后端启动失败，提示连接数据库失败 | 检查 MySQL 服务是否启动，核对 `application.yml` 中的用户名密码 |
| 前端 npm install 很慢 | 使用国内镜像: `npm config set registry https://registry.npmmirror.com` |
| 端口被占用 | 修改 `application.yml` 中的 `server.port` 或 `vite.config.js` 中的端口 |
| 登录后提示 401 未授权 | 检查后端是否正常启动，JWT 密钥配置是否正确 |

---

## 九、端口说明

| 服务 | 端口 | 地址 |
|------|------|------|
| 后端 | 8081 | http://localhost:8081 |
| 前端 | 5174 | http://localhost:5174 |
| MySQL | 3306 | localhost:3306 |

---

## 联系方式

如有问题，请提交 Issue 或联系维护者。

---

**License**: MIT
