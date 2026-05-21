-- =============================================
-- 中介房源管理系统 - 数据库初始化脚本
-- 数据库: MySQL 8.0+
-- 字符集: utf8mb4
-- =============================================

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- 创建数据库
CREATE DATABASE IF NOT EXISTS `rms_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `rms_db`;

-- =============================================
-- 1. 系统用户表 (中介/管理员)
-- =============================================
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `password` varchar(100) NOT NULL COMMENT '加密密码(BCrypt)',
  `real_name` varchar(50) DEFAULT NULL COMMENT '真实姓名',
  `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
  `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
  `role` tinyint DEFAULT '1' COMMENT '角色: 1-中介, 2-管理员',
  `status` tinyint DEFAULT '1' COMMENT '状态: 1-正常, 0-禁用',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`),
  KEY `idx_phone` (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统用户表';

-- =============================================
-- 2. 房源信息表
-- =============================================
DROP TABLE IF EXISTS `house_info`;
CREATE TABLE `house_info` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `agent_id` bigint NOT NULL COMMENT '所属中介ID(数据隔离)',
  `title` varchar(100) NOT NULL COMMENT '房源标题',
  `price` decimal(10,2) NOT NULL COMMENT '租金(元/月)',
  `area` decimal(10,2) DEFAULT NULL COMMENT '建筑面积(平米)',
  `address` varchar(255) NOT NULL COMMENT '详细地址',
  `community` varchar(100) DEFAULT NULL COMMENT '小区名称',
  `district` varchar(50) DEFAULT NULL COMMENT '行政区',
  `city` varchar(50) DEFAULT NULL COMMENT '城市',
  `layout` varchar(50) DEFAULT NULL COMMENT '户型(如: 2室1厅1卫)',
  `floor` int DEFAULT NULL COMMENT '所在楼层',
  `total_floor` int DEFAULT NULL COMMENT '总楼层',
  `orientation` varchar(20) DEFAULT NULL COMMENT '朝向(南北通透/东/南/西/北)',
  `decoration` varchar(20) DEFAULT NULL COMMENT '装修情况(毛坯/简装/精装/豪装)',
  `elevator` tinyint DEFAULT '0' COMMENT '是否有电梯: 0-无, 1-有',
  `status` tinyint DEFAULT '1' COMMENT '状态: 1-上架, 0-下架, -1-已租',
  `description` text COMMENT '房源描述/备注',
  `share_code` varchar(32) DEFAULT NULL COMMENT '分享唯一码',
  `view_count` int DEFAULT '0' COMMENT '浏览次数',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_agent_id` (`agent_id`),
  KEY `idx_status` (`status`),
  KEY `idx_share_code` (`share_code`),
  KEY `idx_city` (`city`),
  KEY `idx_price` (`price`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='房源信息表';

-- =============================================
-- 3. 房源图片/视频表
-- =============================================
DROP TABLE IF EXISTS `house_media`;
CREATE TABLE `house_media` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `house_id` bigint NOT NULL COMMENT '房源ID',
  `url` varchar(500) NOT NULL COMMENT '媒体URL(图片/视频)',
  `type` tinyint DEFAULT '1' COMMENT '类型: 1-图片, 2-视频',
  `sort` int DEFAULT '0' COMMENT '排序值(越小越靠前)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_house_id` (`house_id`),
  KEY `idx_sort` (`sort`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='房源媒体表';

-- =============================================
-- 4. 标签字典表
-- =============================================
DROP TABLE IF EXISTS `tag`;
CREATE TABLE `tag` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(50) NOT NULL COMMENT '标签名称',
  `category` varchar(20) DEFAULT 'common' COMMENT '标签分类: common-通用, location-位置, facility-设施',
  `color` varchar(20) DEFAULT '#409EFF' COMMENT '标签显示颜色',
  `sort` int DEFAULT '0' COMMENT '排序值',
  `status` tinyint DEFAULT '1' COMMENT '状态: 1-启用, 0-禁用',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='标签字典表';

-- =============================================
-- 5. 房源-标签关联表
-- =============================================
DROP TABLE IF EXISTS `house_tag_rel`;
CREATE TABLE `house_tag_rel` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `house_id` bigint NOT NULL COMMENT '房源ID',
  `tag_id` bigint NOT NULL COMMENT '标签ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_house_tag` (`house_id`,`tag_id`),
  KEY `idx_tag_id` (`tag_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='房源标签关联表';

-- =============================================
-- 6. 租赁合同表
-- =============================================
DROP TABLE IF EXISTS `lease_contract`;
CREATE TABLE `lease_contract` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `contract_no` varchar(50) DEFAULT NULL COMMENT '合同编号',
  `house_id` bigint NOT NULL COMMENT '房源ID',
  `agent_id` bigint NOT NULL COMMENT '中介ID',
  `tenant_name` varchar(50) NOT NULL COMMENT '承租人姓名',
  `tenant_phone` varchar(20) NOT NULL COMMENT '承租人电话',
  `tenant_id_card` varchar(20) DEFAULT NULL COMMENT '承租人身份证号',
  `tenant_email` varchar(100) DEFAULT NULL COMMENT '承租人邮箱',
  `emergency_contact` varchar(50) DEFAULT NULL COMMENT '紧急联系人',
  `emergency_phone` varchar(20) DEFAULT NULL COMMENT '紧急联系电话',
  `start_date` date NOT NULL COMMENT '起租日期',
  `end_date` date NOT NULL COMMENT '结束日期',
  `rent_amount` decimal(10,2) NOT NULL COMMENT '月租金(元)',
  `payment_method` varchar(20) DEFAULT '押一付三' COMMENT '支付方式: 押一付三/押一付一/半年付/年付',
  `deposit` decimal(10,2) DEFAULT '0.00' COMMENT '押金(元)',
  `agency_fee` decimal(10,2) DEFAULT '0.00' COMMENT '中介费(元)',
  `remark` text COMMENT '合同备注',
  `status` tinyint DEFAULT '1' COMMENT '状态: 1-进行中, 2-已到期, 3-已退租, 4-已违约',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_contract_no` (`contract_no`),
  KEY `idx_house_id` (`house_id`),
  KEY `idx_agent_id` (`agent_id`),
  KEY `idx_tenant_phone` (`tenant_phone`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='租赁合同表';

-- =============================================
-- 初始化数据
-- =============================================

-- 插入默认管理员账号 (密码: admin123, BCrypt加密后)
INSERT INTO `sys_user` (`username`, `password`, `real_name`, `phone`, `role`, `status`) 
VALUES ('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '系统管理员', '13800138000', 2, 1);

-- 插入测试中介账号 (密码: agent123)
INSERT INTO `sys_user` (`username`, `password`, `real_name`, `phone`, `role`, `status`) 
VALUES ('agent001', '$2a$10$XoLvF5C2dz9.8J3KqW8ZQuYHN7z8J5KqW8ZQuYHN7z8J5KqW8ZQu', '张三', '13900139001', 1, 1);

-- 插入常用标签
INSERT INTO `tag` (`name`, `category`, `color`, `sort`) VALUES
('近地铁', 'location', '#409EFF', 1),
('学区房', 'location', '#67C23A', 2),
('精装修', 'facility', '#E6A23C', 3),
('拎包入住', 'facility', '#F56C6C', 4),
('南北通透', 'common', '#909399', 5),
('随时看房', 'common', '#409EFF', 6),
('集中供暖', 'facility', '#67C23A', 7),
('独立卫生间', 'facility', '#E6A23C', 8),
('阳台', 'facility', '#F56C6C', 9),
('首次出租', 'common', '#909399', 10);

SET FOREIGN_KEY_CHECKS = 1;

-- =============================================
-- 完成提示
-- =============================================
SELECT '数据库初始化完成！' AS message;
