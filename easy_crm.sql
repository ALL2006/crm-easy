-- Easy CRM 数据库初始化脚本
-- 创建数据库
CREATE DATABASE IF NOT EXISTS easy_crm DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE easy_crm;

SET FOREIGN_KEY_CHECKS = 0;

-- 用户表
DROP TABLE IF EXISTS crm_user;
CREATE TABLE crm_user (
    user_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    real_name VARCHAR(50) COMMENT '真实姓名',
    phone VARCHAR(20) COMMENT '电话',
    email VARCHAR(100) COMMENT '邮箱',
    role VARCHAR(20) DEFAULT 'user' COMMENT '角色',
    status INT DEFAULT 1 COMMENT '状态 1启用 0禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT DEFAULT 0 COMMENT '删除标记'
) COMMENT '用户表';

-- 客户等级表
DROP TABLE IF EXISTS crm_customer_grade;
CREATE TABLE crm_customer_grade (
    grade_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '等级ID',
    grade_name VARCHAR(50) NOT NULL COMMENT '等级名称',
    grade_level INT NOT NULL COMMENT '等级级别',
    min_amount DECIMAL(10,2) DEFAULT 0 COMMENT '最小金额',
    max_amount DECIMAL(10,2) COMMENT '最大金额',
    discount_rate DECIMAL(3,2) DEFAULT 1.00 COMMENT '折扣率',
    privileges VARCHAR(500) COMMENT '权益说明',
    grade_color VARCHAR(20) COMMENT '等级颜色',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT DEFAULT 0 COMMENT '删除标记'
) COMMENT '客户等级表';

-- 客户标签表
DROP TABLE IF EXISTS crm_customer_tag;
CREATE TABLE crm_customer_tag (
    tag_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '标签ID',
    tag_name VARCHAR(50) NOT NULL COMMENT '标签名称',
    tag_color VARCHAR(20) COMMENT '标签颜色',
    tag_type INT DEFAULT 0 COMMENT '标签类型',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT DEFAULT 0 COMMENT '删除标记'
) COMMENT '客户标签表';

-- 客户表
DROP TABLE IF EXISTS crm_customer;
CREATE TABLE crm_customer (
    customer_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '客户ID',
    customer_name VARCHAR(100) NOT NULL COMMENT '客户名称',
    contact_person VARCHAR(50) COMMENT '联系人',
    phone VARCHAR(20) COMMENT '电话',
    wechat VARCHAR(50) COMMENT '微信',
    email VARCHAR(100) COMMENT '邮箱',
    company_name VARCHAR(100) COMMENT '公司名称',
    industry VARCHAR(50) COMMENT '行业',
    customer_type INT DEFAULT 0 COMMENT '客户类型 0潜在 1意向 2正式 3流失',
    source_channel INT DEFAULT 0 COMMENT '来源渠道 0网络 1广告 2转介绍 3自开发 4合作',
    region VARCHAR(50) COMMENT '地区',
    address VARCHAR(200) COMMENT '详细地址',
    grade_id INT DEFAULT 1 COMMENT '客户等级ID',
    status INT DEFAULT 0 COMMENT '状态 0潜在 1意向 2正式 3流失',
    owner_id INT COMMENT '负责人ID',
    total_amount DECIMAL(10,2) DEFAULT 0 COMMENT '总金额',
    follow_count INT DEFAULT 0 COMMENT '跟进次数',
    last_follow_time DATETIME COMMENT '最后跟进时间',
    archive_status INT DEFAULT 0 COMMENT '归档状态',
    score_consumption INT DEFAULT 50 COMMENT '消费力评分',
    score_activity INT DEFAULT 50 COMMENT '活跃度评分',
    score_loyalty INT DEFAULT 50 COMMENT '忠诚度评分',
    score_potential INT DEFAULT 50 COMMENT '潜力评分',
    score_satisfaction INT DEFAULT 50 COMMENT '满意度评分',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT DEFAULT 0 COMMENT '删除标记',
    FOREIGN KEY (grade_id) REFERENCES crm_customer_grade(grade_id),
    FOREIGN KEY (owner_id) REFERENCES crm_user(user_id)
) COMMENT '客户表';

-- 客户标签关联表
DROP TABLE IF EXISTS crm_customer_tag_relation;
CREATE TABLE crm_customer_tag_relation (
    id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT NOT NULL COMMENT '客户ID',
    tag_id INT NOT NULL COMMENT '标签ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    deleted INT DEFAULT 0 COMMENT '删除标记',
    FOREIGN KEY (customer_id) REFERENCES crm_customer(customer_id),
    FOREIGN KEY (tag_id) REFERENCES crm_customer_tag(tag_id)
) COMMENT '客户标签关联表';

-- 跟进记录表
DROP TABLE IF EXISTS crm_follow_record;
CREATE TABLE crm_follow_record (
    record_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '记录ID',
    customer_id INT NOT NULL COMMENT '客户ID',
    follow_type INT DEFAULT 0 COMMENT '跟进方式 0电话 1面谈 2微信 3邮件',
    follow_content TEXT COMMENT '跟进内容',
    customer_needs TEXT COMMENT '客户需求',
    next_plan TEXT COMMENT '下一步计划',
    follow_status INT DEFAULT 0 COMMENT '跟进状态 0初步 1需求 2方案 3谈判 4成交 5失败',
    next_follow_time DATETIME COMMENT '下次跟进时间',
    follow_user_id INT COMMENT '跟进人ID',
    attachments VARCHAR(500) COMMENT '附件',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT DEFAULT 0 COMMENT '删除标记',
    FOREIGN KEY (customer_id) REFERENCES crm_customer(customer_id),
    FOREIGN KEY (follow_user_id) REFERENCES crm_user(user_id)
) COMMENT '跟进记录表';

-- 售后服务记录表
DROP TABLE IF EXISTS crm_service_record;
CREATE TABLE crm_service_record (
    record_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '记录ID',
    customer_id INT NOT NULL COMMENT '客户ID',
    service_type INT DEFAULT 0 COMMENT '服务类型',
    service_content TEXT COMMENT '服务内容',
    service_user_id INT COMMENT '服务人员ID',
    customer_feedback TEXT COMMENT '客户反馈',
    satisfaction INT DEFAULT 0 COMMENT '满意度 1-5分',
    service_status INT DEFAULT 0 COMMENT '服务状态 0处理中 1已完成 2已关闭',
    close_time DATETIME COMMENT '关闭时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT DEFAULT 0 COMMENT '删除标记',
    FOREIGN KEY (customer_id) REFERENCES crm_customer(customer_id),
    FOREIGN KEY (service_user_id) REFERENCES crm_user(user_id)
) COMMENT '售后服务记录表';

-- 销售漏斗表
DROP TABLE IF EXISTS crm_sales_funnel;
CREATE TABLE crm_sales_funnel (
    funnel_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '漏斗ID',
    customer_id INT NOT NULL COMMENT '客户ID',
    stage INT DEFAULT 0 COMMENT '阶段 0初步 1需求 2方案 3谈判 4成交',
    amount DECIMAL(10,2) COMMENT '金额',
    probability INT DEFAULT 0 COMMENT '成交概率',
    expected_close_date DATETIME COMMENT '预计成交日期',
    description TEXT COMMENT '描述',
    owner_id INT COMMENT '负责人ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT DEFAULT 0 COMMENT '删除标记',
    FOREIGN KEY (customer_id) REFERENCES crm_customer(customer_id),
    FOREIGN KEY (owner_id) REFERENCES crm_user(user_id)
) COMMENT '销售漏斗表';

-- 初始化数据

-- 插入默认用户 密码: 123456 (BCrypt加密)
INSERT INTO crm_user (username, password, real_name, phone, email, role, status) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '系统管理员', '13800138000', 'admin@easycrm.com', 'admin', 1),
('sales1', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '销售员张三', '13800138001', 'zhangsan@easycrm.com', 'user', 1),
('sales2', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '销售员李四', '13800138002', 'lisi@easycrm.com', 'user', 1);

-- 插入客户等级
INSERT INTO crm_customer_grade (grade_name, grade_level, min_amount, max_amount, discount_rate, privileges, grade_color) VALUES
('普通客户', 1, 0, 9999.99, 1.00, '基础服务', '#909399'),
('重点客户', 2, 10000, 49999.99, 0.95, '优先服务+95折', '#ff9800'),
('VIP客户', 3, 50000, 999999.99, 0.90, '专属服务+9折', '#f44336');

-- 插入客户标签
INSERT INTO crm_customer_tag (tag_name, tag_color, tag_type) VALUES
('重点客户', '#f44336', 0),
('待跟进', '#ff9800', 1),
('高意向', '#4caf50', 2),
('需要报价', '#2196f3', 3),
('已成交', '#67c23a', 4);

-- 插入测试客户数据
INSERT INTO crm_customer (customer_name, contact_person, phone, wechat, email, company_name, industry, customer_type, source_channel, region, grade_id, status, owner_id, total_amount, follow_count) VALUES
('科技创新有限公司', '王总', '13900000001', 'wang139', 'wang@tech.com', '科技创新有限公司', '互联网', 2, 0, '北京', 2, 2, 2, 80000.00, 15),
('智能制造股份公司', '李经理', '13900000002', 'li139', 'li@smart.com', '智能制造股份公司', '制造业', 1, 1, '上海', 2, 1, 2, 35000.00, 8),
('金融服务集团', '张总', '13900000003', 'zhang139', 'zhang@finance.com', '金融服务集团', '金融', 2, 2, '深圳', 3, 2, 2, 120000.00, 22),
('物流运输公司', '刘经理', '13900000004', 'liu139', 'liu@logistics.com', '物流运输公司', '物流', 0, 3, '广州', 1, 0, 2, 0, 3),
('教育培训机构', '陈校长', '13900000005', 'chen139', 'chen@edu.com', '教育培训机构', '教育', 1, 0, '杭州', 2, 1, 2, 25000.00, 6),
('医药生物科技', '赵总', '13900000006', 'zhao139', 'zhao@bio.com', '医药生物科技', '医疗', 2, 4, '成都', 3, 2, 2, 65000.00, 12),
('建筑装饰公司', '孙经理', '13900000007', 'sun139', 'sun@build.com', '建筑装饰公司', '建筑', 0, 1, '武汉', 1, 0, 2, 0, 2),
('餐饮连锁品牌', '周总', '13900000008', 'zhou139', 'zhou@food.com', '餐饮连锁品牌', '餐饮', 1, 2, '西安', 2, 1, 2, 18000.00, 5);

-- 插入跟进记录
INSERT INTO crm_follow_record (customer_id, follow_type, follow_content, customer_needs, next_plan, follow_status, next_follow_time, follow_user_id) VALUES
(1, 1, '上门拜访客户，讨论新产品合作方案', '希望了解最新产品功能和价格', '准备详细的产品方案和报价', 2, DATE_ADD(NOW(), INTERVAL 3 DAY), 2),
(1, 0, '电话跟进，确认合同细节', '对合同条款有些疑问', '安排法务审核合同', 3, DATE_ADD(NOW(), INTERVAL 1 DAY), 2),
(2, 1, '现场演示产品功能', '产品功能符合需求，但价格偏高', '准备折扣方案申请', 2, DATE_ADD(NOW(), INTERVAL 5 DAY), 2),
(3, 2, '微信沟通售后服务', '希望能获得更多技术支持', '安排技术人员对接', 4, DATE_ADD(NOW(), INTERVAL 7 DAY), 2),
(4, 0, '电话初步接触', '初步表达了合作意向', '发送产品资料', 1, DATE_ADD(NOW(), INTERVAL 2 DAY), 2),
(5, 1, '面谈了解培训需求', '需要定制化的企业培训方案', '准备培训方案和报价', 2, DATE_ADD(NOW(), INTERVAL 4 DAY), 3);

-- 插入销售漏斗数据
INSERT INTO crm_sales_funnel (customer_id, stage, amount, probability, expected_close_date, description, owner_id) VALUES
(1, 3, 80000.00, 70, DATE_ADD(NOW(), INTERVAL 15 DAY), '商务谈判阶段，预计本月成交', 2),
(2, 2, 35000.00, 50, DATE_ADD(NOW(), INTERVAL 30 DAY), '方案报价阶段，等待客户反馈', 2),
(3, 4, 120000.00, 100, DATE_SUB(NOW(), INTERVAL 10 DAY), '已成交项目', 2),
(4, 1, 50000.00, 30, DATE_ADD(NOW(), INTERVAL 45 DAY), '需求确认阶段', 2),
(5, 2, 25000.00, 50, DATE_ADD(NOW(), INTERVAL 20 DAY), '方案报价阶段', 3);

SET FOREIGN_KEY_CHECKS = 1;

COMMIT;
