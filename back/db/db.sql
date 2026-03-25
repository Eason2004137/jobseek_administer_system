/*
SQLyog Community v13.1.6 (64 bit)
MySQL - 8.0.26 : Database - springboot7vYzg9
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`springboot7vYzg9` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `springboot7vYzg9`;

/*Table structure for table `sys_dict_data` */

DROP TABLE IF EXISTS `sys_dict_data`;

CREATE TABLE `sys_dict_data` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
  `dict_type_id` bigint NOT NULL COMMENT '字典类型ID',
  `dict_label` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '字典标签',
  `dict_value` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '字典值',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `sort` int DEFAULT NULL COMMENT '排序',
  `version` int DEFAULT NULL COMMENT '版本号',
  `deleted` tinyint DEFAULT NULL COMMENT '删除标识  0：正常   1：已删除',
  `creator` bigint DEFAULT NULL COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=48 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='字典数据';

/*Data for the table `sys_dict_data` */

insert  into `sys_dict_data`(`id`,`dict_type_id`,`dict_label`,`dict_value`,`remark`,`sort`,`version`,`deleted`,`creator`,`create_time`,`updater`,`update_time`) values 
(1,1,'停用','0','',1,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(2,1,'正常','1','',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(3,2,'男','0','',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(4,2,'女','1','',1,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(5,2,'未知','2','',2,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(6,3,'正常','1','',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(7,3,'停用','0','',1,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53');

/*Table structure for table `sys_dict_type` */

DROP TABLE IF EXISTS `sys_dict_type`;

CREATE TABLE `sys_dict_type` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '字典类型',
  `dict_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '字典名称',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `sort` int DEFAULT NULL COMMENT '排序',
  `version` int DEFAULT NULL COMMENT '版本号',
  `deleted` tinyint DEFAULT NULL COMMENT '删除标识  0：正常   1：已删除',
  `creator` bigint DEFAULT NULL COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='字典类型';

/*Data for the table `sys_dict_type` */

insert  into `sys_dict_type`(`id`,`dict_type`,`dict_name`,`remark`,`sort`,`version`,`deleted`,`creator`,`create_time`,`updater`,`update_time`) values 
(1,'post_status','岗位管理','状态',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(2,'user_gender','用户管理','性别',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(3,'user_status','用户管理','状态',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53');

/*Table structure for table `sys_menu` */

DROP TABLE IF EXISTS `sys_menu`;

CREATE TABLE `sys_menu` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
  `pid` bigint DEFAULT NULL COMMENT '上级ID，一级菜单为0',
  `name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '菜单名称',
  `url` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '菜单URL',
  `authority` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '授权标识(多个用逗号分隔，如：sys:menu:list,sys:menu:save)',
  `type` tinyint DEFAULT NULL COMMENT '类型   0：菜单   1：按钮   2：接口',
  `open_style` tinyint DEFAULT NULL COMMENT '打开方式   0：内部   1：外部',
  `icon` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '菜单图标',
  `sort` int DEFAULT NULL COMMENT '排序',
  `version` int DEFAULT NULL COMMENT '版本号',
  `deleted` tinyint DEFAULT NULL COMMENT '删除标识  0：正常   1：已删除',
  `creator` bigint DEFAULT NULL COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_pid` (`pid`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=53 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='菜单管理';

/*Data for the table `sys_menu` */

insert  into `sys_menu`(`id`,`pid`,`name`,`url`,`authority`,`type`,`open_style`,`icon`,`sort`,`version`,`deleted`,`creator`,`create_time`,`updater`,`update_time`) values 
(1,0,'系统设置',NULL,NULL,0,0,'icon-setting',1,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(2,1,'菜单管理','sys/menu/index',NULL,0,0,'icon-menu',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(3,2,'查看','','sys:menu:list',1,0,'',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(4,2,'新增','','sys:menu:save',1,0,'',1,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(5,2,'修改','','sys:menu:update,sys:menu:info',1,0,'',2,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(6,2,'删除','','sys:menu:delete',1,0,'',3,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(7,1,'数据字典','sys/dict/type','',0,0,'icon-insertrowabove',1,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(8,7,'查询','','sys:dict:page',1,0,'',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(9,7,'新增','','sys:dict:save',1,0,'',2,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(10,7,'修改','','sys:dict:update,sys:dict:info',1,0,'',1,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(11,7,'删除','','sys:dict:delete',1,0,'',3,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(12,0,'权限管理','','',0,0,'icon-safetycertificate',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(13,12,'岗位管理','sys/post/index','',0,0,'icon-addteam',2,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(14,13,'查询','','sys:post:page',1,0,'',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(15,13,'新增','','sys:post:save',1,0,'',1,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(16,13,'修改','','sys:post:update,sys:post:info',1,0,'',2,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(17,13,'删除','','sys:post:delete',1,0,'',3,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(18,12,'机构管理','sys/org/index','',0,0,'icon-team',1,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(19,18,'查询','','sys:org:list',1,0,'',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(20,18,'新增','','sys:org:save',1,0,'',1,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(21,18,'修改','','sys:org:update,sys:org:info',1,0,'',2,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(22,18,'删除','','sys:org:delete',1,0,'',3,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(23,12,'角色管理','sys/role/index','',0,0,'icon-team',3,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(24,23,'查询','','sys:role:page',1,0,'',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(25,23,'新增','','sys:role:save,sys:role:menu,sys:org:list',1,0,'',1,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(26,23,'修改','','sys:role:update,sys:role:info,sys:role:menu,sys:org:list',1,0,'',2,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(27,23,'删除','','sys:role:delete',1,0,'',3,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(28,12,'用户管理','sys/user/index','',0,0,'icon-user',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(29,28,'查询','','sys:user:page',1,0,'',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(30,28,'新增','','sys:user:save,sys:role:list',1,0,'',1,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(31,28,'修改','','sys:user:update,sys:user:info,sys:role:list',1,0,'',2,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(32,28,'删除','','sys:user:delete',1,0,'',3,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53');

/*Table structure for table `sys_oauth_client` */

DROP TABLE IF EXISTS `sys_oauth_client`;

CREATE TABLE `sys_oauth_client` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
  `client_id` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '客户端id',
  `client_secret` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '客户端密钥',
  `resource_ids` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '资源ids',
  `scope` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '授权范围',
  `authorized_grant_types` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '授权类型',
  `web_server_redirect_uri` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '回调地址',
  `authorities` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '权限标识',
  `access_token_validity` int DEFAULT NULL COMMENT '访问令牌有效期',
  `refresh_token_validity` int DEFAULT NULL COMMENT '刷新令牌有效期',
  `additional_information` varchar(4096) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '附加信息',
  `autoapprove` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '自动授权',
  `version` int DEFAULT NULL COMMENT '版本号',
  `deleted` tinyint DEFAULT NULL COMMENT '删除标识  0：正常   1：已删除',
  `creator` bigint DEFAULT NULL COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='客户端管理';

/*Data for the table `sys_oauth_client` */

insert  into `sys_oauth_client`(`id`,`client_id`,`client_secret`,`resource_ids`,`scope`,`authorized_grant_types`,`web_server_redirect_uri`,`authorities`,`access_token_validity`,`refresh_token_validity`,`additional_information`,`autoapprove`,`version`,`deleted`,`creator`,`create_time`,`updater`,`update_time`) values 
(1,'web','123456','','all','[\"authorization_code\",\"password\",\"implicit\",\"client_credentials\",\"refresh_token\"]','',NULL,43200,604800,NULL,'true',0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53');

/*Table structure for table `sys_org` */

DROP TABLE IF EXISTS `sys_org`;

CREATE TABLE `sys_org` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
  `pid` bigint DEFAULT NULL COMMENT '上级ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '机构名称',
  `sort` int DEFAULT NULL COMMENT '排序',
  `version` int DEFAULT NULL COMMENT '版本号',
  `deleted` tinyint DEFAULT NULL COMMENT '删除标识  0：正常   1：已删除',
  `creator` bigint DEFAULT NULL COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_pid` (`pid`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='机构管理';

/*Data for the table `sys_org` */

insert  into `sys_org`(`id`,`pid`,`name`,`sort`,`version`,`deleted`,`creator`,`create_time`,`updater`,`update_time`) values 
(1,0,'分0',0,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(2,1,'分1',0,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53');

/*Table structure for table `sys_post` */

DROP TABLE IF EXISTS `sys_post`;

CREATE TABLE `sys_post` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
  `post_code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '岗位编码',
  `post_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '岗位名称',
  `sort` int DEFAULT NULL COMMENT '排序',
  `status` tinyint DEFAULT NULL COMMENT '状态  0：停用   1：正常',
  `version` int DEFAULT NULL COMMENT '版本号',
  `deleted` tinyint DEFAULT NULL COMMENT '删除标识  0：正常   1：已删除',
  `creator` bigint DEFAULT NULL COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='岗位管理';

/*Data for the table `sys_post` */

/*Table structure for table `sys_role` */

DROP TABLE IF EXISTS `sys_role`;

CREATE TABLE `sys_role` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '角色名称',
  `remark` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '备注',
  `data_scope` tinyint DEFAULT NULL COMMENT '数据范围  0：全部数据  1：本部门及子部门数据  2：本部门数据  3：本人数据  4：自定义数据',
  `org_id` bigint DEFAULT NULL COMMENT '机构ID',
  `version` int DEFAULT NULL COMMENT '版本号',
  `deleted` tinyint DEFAULT NULL COMMENT '删除标识  0：正常   1：已删除',
  `creator` bigint DEFAULT NULL COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_org_id` (`org_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='角色管理';

/*Data for the table `sys_role` */

insert  into `sys_role`(`id`,`name`,`remark`,`data_scope`,`org_id`,`version`,`deleted`,`creator`,`create_time`,`updater`,`update_time`) values 
(1,'test1','test1',4,NULL,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(2,'test2','test2',4,NULL,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(3,'运营','运行',4,NULL,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(4,'技术','技术',4,NULL,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53');

/*Table structure for table `sys_role_data_scope` */

DROP TABLE IF EXISTS `sys_role_data_scope`;

CREATE TABLE `sys_role_data_scope` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
  `role_id` bigint DEFAULT NULL COMMENT '角色ID',
  `org_id` bigint DEFAULT NULL COMMENT '机构ID',
  `version` int DEFAULT NULL COMMENT '版本号',
  `deleted` tinyint DEFAULT NULL COMMENT '删除标识  0：正常   1：已删除',
  `creator` bigint DEFAULT NULL COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_role_id` (`role_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='角色数据权限';

/*Data for the table `sys_role_data_scope` */

insert  into `sys_role_data_scope`(`id`,`role_id`,`org_id`,`version`,`deleted`,`creator`,`create_time`,`updater`,`update_time`) values 
(1,1,1,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(2,2,1,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(3,3,1,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(4,4,1,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53');

/*Table structure for table `sys_role_menu` */

DROP TABLE IF EXISTS `sys_role_menu`;

CREATE TABLE `sys_role_menu` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
  `role_id` bigint DEFAULT NULL COMMENT '角色ID',
  `menu_id` bigint DEFAULT NULL COMMENT '菜单ID',
  `version` int DEFAULT NULL COMMENT '版本号',
  `deleted` tinyint DEFAULT NULL COMMENT '删除标识  0：正常   1：已删除',
  `creator` bigint DEFAULT NULL COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_role_id` (`role_id`) USING BTREE,
  KEY `idx_menu_id` (`menu_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=152 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='角色菜单关系';

/*Data for the table `sys_role_menu` */

insert  into `sys_role_menu`(`id`,`role_id`,`menu_id`,`version`,`deleted`,`creator`,`create_time`,`updater`,`update_time`) values 
(1,1,12,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(2,1,28,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(3,1,29,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(4,1,30,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(5,1,31,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(6,1,32,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(7,1,18,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(8,1,19,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(9,1,20,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(10,1,21,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(11,1,22,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(12,1,13,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(13,1,14,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(14,1,15,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(15,1,16,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(16,1,17,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(17,1,23,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(18,1,24,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(19,1,25,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(20,1,26,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(21,1,27,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(22,1,33,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(23,1,34,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(24,1,35,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(25,1,36,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(26,1,37,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(27,1,38,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(28,1,40,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(29,1,39,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(30,1,41,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(31,1,42,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(32,1,43,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(33,1,44,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(34,1,45,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(35,1,1,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(36,1,2,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(37,1,3,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(38,1,4,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(39,1,5,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(40,1,6,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(41,1,7,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(42,1,8,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(43,1,10,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(44,1,9,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(45,1,11,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(46,2,12,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(47,2,28,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(48,2,29,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(49,2,30,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(50,2,31,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(51,2,32,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(52,2,18,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(53,2,19,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(54,2,20,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(55,2,21,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(56,2,22,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(57,2,13,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(58,2,14,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(59,2,15,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(60,2,16,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(61,2,17,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(62,2,23,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(63,2,24,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(64,2,25,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(65,2,26,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(66,2,27,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(67,2,33,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(68,2,34,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(69,2,35,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(70,2,36,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(71,2,37,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(72,2,38,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(73,2,40,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(74,2,39,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(75,2,41,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(76,2,42,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(77,2,43,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(78,2,44,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(79,2,45,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(80,3,46,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(81,3,33,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(82,3,34,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(83,3,35,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(84,3,36,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(85,3,37,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(86,3,51,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(87,3,52,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(88,3,50,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(89,3,45,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(90,3,49,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(91,3,44,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(92,3,48,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(93,3,43,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(94,3,47,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(95,3,38,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(96,3,40,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(97,3,39,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(98,3,41,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(99,3,42,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(100,4,46,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(101,4,33,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(102,4,34,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(103,4,35,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(104,4,36,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(105,4,37,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(106,4,51,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(107,4,52,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(108,4,50,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(109,4,45,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(110,4,12,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(111,4,28,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(112,4,29,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(113,4,30,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(114,4,31,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(115,4,32,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(116,4,18,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(117,4,19,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(118,4,20,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(119,4,21,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(120,4,22,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(121,4,13,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(122,4,14,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(123,4,15,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(124,4,16,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(125,4,17,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(126,4,23,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(127,4,24,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(128,4,25,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(129,4,26,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(130,4,27,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(131,4,49,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(132,4,44,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(133,4,48,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(134,4,43,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(135,4,47,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(136,4,38,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(137,4,40,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(138,4,39,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(139,4,41,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(140,4,42,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(141,4,1,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(142,4,2,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(143,4,3,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(144,4,4,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(145,4,5,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(146,4,6,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(147,4,7,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(148,4,8,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(149,4,10,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(150,4,9,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53'),
(151,4,11,0,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53');

/*Table structure for table `sys_user` */

DROP TABLE IF EXISTS `sys_user`;

CREATE TABLE `sys_user` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '密码',
  `real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '姓名',
  `avatar` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '头像',
  `gender` tinyint DEFAULT NULL COMMENT '性别   0：男   1：女   2：未知',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '邮箱',
  `mobile` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '手机号',
  `org_id` bigint DEFAULT NULL COMMENT '机构ID',
  `super_admin` tinyint DEFAULT NULL COMMENT '超级管理员   0：否   1：是',
  `status` tinyint DEFAULT NULL COMMENT '状态  0：停用   1：正常',
  `version` int DEFAULT NULL COMMENT '版本号',
  `deleted` tinyint DEFAULT NULL COMMENT '删除标识  0：正常   1：已删除',
  `creator` bigint DEFAULT NULL COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=10011 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='用户管理';

/*Data for the table `sys_user` */

insert  into `sys_user`(`id`,`username`,`password`,`real_name`,`avatar`,`gender`,`email`,`mobile`,`org_id`,`super_admin`,`status`,`version`,`deleted`,`creator`,`create_time`,`updater`,`update_time`) values 
(10000,'admin','{bcrypt}$2a$10$sbex4kSpd2DZzM3valO/EuOut5oaNRCPhZbzrjnQmy0mD6koUrHXq','admin','https://img2.baidu.com/it/u=4204116490,1762036766&fm=253&fmt=auto&app=120&f=JPEG?w=800&h=800',0,'admin@126.com','17352565689',NULL,1,1,2,0,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53');

/*Table structure for table `sys_user_post` */

DROP TABLE IF EXISTS `sys_user_post`;

CREATE TABLE `sys_user_post` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint DEFAULT NULL COMMENT '用户ID',
  `post_id` bigint DEFAULT NULL COMMENT '岗位ID',
  `version` int DEFAULT NULL COMMENT '版本号',
  `deleted` tinyint DEFAULT NULL COMMENT '删除标识  0：正常   1：已删除',
  `creator` bigint DEFAULT NULL COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_user_id` (`user_id`) USING BTREE,
  KEY `idx_post_id` (`post_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='用户岗位关系';

/*Data for the table `sys_user_post` */

insert  into `sys_user_post`(`id`,`user_id`,`post_id`,`version`,`deleted`,`creator`,`create_time`,`updater`,`update_time`) values 
(1,10001,1,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53');

/*Table structure for table `sys_user_role` */

DROP TABLE IF EXISTS `sys_user_role`;

CREATE TABLE `sys_user_role` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
  `role_id` bigint DEFAULT NULL COMMENT '角色ID',
  `user_id` bigint DEFAULT NULL COMMENT '用户ID',
  `version` int DEFAULT NULL COMMENT '版本号',
  `deleted` tinyint DEFAULT NULL COMMENT '删除标识  0：正常   1：已删除',
  `creator` bigint DEFAULT NULL COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `updater` bigint DEFAULT NULL COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_role_id` (`role_id`) USING BTREE,
  KEY `idx_user_id` (`user_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci ROW_FORMAT=DYNAMIC COMMENT='用户角色关系';

/*Data for the table `sys_user_role` */

insert  into `sys_user_role`(`id`,`role_id`,`user_id`,`version`,`deleted`,`creator`,`create_time`,`updater`,`update_time`) values 
(1,1,10001,0,1,10000,'2024-11-25 13:32:53',10000,'2024-11-25 13:32:53');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

DROP TABLE IF EXISTS `resume`;
CREATE TABLE `resume` (
    `id` int PRIMARY KEY auto_increment COMMENT '主键ID' ,
    `user_id` int  COMMENT '关联的求职者用户ID' ,
    `personal_summary` varchar(255)   COMMENT '个人简介' ,
    `education_background` varchar(255)   COMMENT '教育背景(JSON格式存储)' ,
    `work_experience` varchar(255)   COMMENT '工作经历(JSON格式存储)' ,
    `skills` varchar(255)   COMMENT '技能列表' ,
    `create_time` datetime  COMMENT '创建时间' ,
    `update_time` datetime  COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='求职者简历表';


-- 初始化菜单
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES (1, '求职者简历表', 'web/resume/index', NULL, 0, 0, 'icon-menu', 0, 0, 0, 10000, now(), 10000, now());

-- 菜单ID
set @menuId = @@identity;

INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '查看', '', 'web:resume:page', 1, 0, '', 0, 0, 0, 10000, now(), 10000, now());
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '新增', '', 'web:resume:save', 1, 0, '', 1, 0, 0, 10000, now(), 10000, now());
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '修改', '', 'web:resume:update,web:resume:info', 1, 0, '', 2, 0, 0, 10000, now(), 10000, now());
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '删除', '', 'web:resume:delete', 1, 0, '', 3, 0, 0, 10000, now(), 10000, now());

DROP TABLE IF EXISTS `job_posting`;
CREATE TABLE `job_posting` (
    `id` int PRIMARY KEY auto_increment COMMENT '主键ID' ,
    `company_id` int  COMMENT '关联的企业用户ID' ,
    `job_title` varchar(255)   COMMENT '职位名称' ,
    `job_description` varchar(255)   COMMENT '职位描述' ,
    `requirements` varchar(255)   COMMENT '职位要求' ,
    `salary_range` varchar(255)   COMMENT '薪资范围' ,
    `work_location` varchar(255)   COMMENT '工作地点' ,
    `status` tinyint  COMMENT '状态(1-发布中 2-已下架 3-已招满)' ,
    `create_time` datetime  COMMENT '创建时间' ,
    `update_time` datetime  COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='招聘职位表';


-- 初始化菜单
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES (1, '招聘职位表', 'web/jobPosting/index', NULL, 0, 0, 'icon-menu', 0, 0, 0, 10000, now(), 10000, now());

-- 菜单ID
set @menuId = @@identity;

INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '查看', '', 'web:jobPosting:page', 1, 0, '', 0, 0, 0, 10000, now(), 10000, now());
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '新增', '', 'web:jobPosting:save', 1, 0, '', 1, 0, 0, 10000, now(), 10000, now());
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '修改', '', 'web:jobPosting:update,web:jobPosting:info', 1, 0, '', 2, 0, 0, 10000, now(), 10000, now());
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '删除', '', 'web:jobPosting:delete', 1, 0, '', 3, 0, 0, 10000, now(), 10000, now());

DROP TABLE IF EXISTS `job_application`;
CREATE TABLE `job_application` (
    `id` int PRIMARY KEY auto_increment COMMENT '主键ID' ,
    `job_id` int  COMMENT '关联的职位ID' ,
    `resume_id` int  COMMENT '关联的简历ID' ,
    `applicant_id` int  COMMENT '求职者用户ID' ,
    `application_time` datetime  COMMENT '投递时间' ,
    `application_status` tinyint  COMMENT '投递状态(0-待处理 1-已查看 2-已拒绝 3-面试中 4-已录用 5-已放弃)' ,
    `cover_letter` varchar(255)   COMMENT '求职信'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='职位投递记录表';


-- 初始化菜单
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES (1, '职位投递记录表', 'web/jobApplication/index', NULL, 0, 0, 'icon-menu', 0, 0, 0, 10000, now(), 10000, now());

-- 菜单ID
set @menuId = @@identity;

INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '查看', '', 'web:jobApplication:page', 1, 0, '', 0, 0, 0, 10000, now(), 10000, now());
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '新增', '', 'web:jobApplication:save', 1, 0, '', 1, 0, 0, 10000, now(), 10000, now());
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '修改', '', 'web:jobApplication:update,web:jobApplication:info', 1, 0, '', 2, 0, 0, 10000, now(), 10000, now());
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '删除', '', 'web:jobApplication:delete', 1, 0, '', 3, 0, 0, 10000, now(), 10000, now());

DROP TABLE IF EXISTS `interview_notice`;
CREATE TABLE `interview_notice` (
    `id` int PRIMARY KEY auto_increment COMMENT '主键ID' ,
    `application_id` int  COMMENT '关联的投递记录ID' ,
    `interview_time` datetime  COMMENT '面试时间' ,
    `interview_location` varchar(255)   COMMENT '面试地点' ,
    `interviewer_name` varchar(255)   COMMENT '面试官姓名' ,
    `interviewer_contact` varchar(255)   COMMENT '面试官联系方式' ,
    `notice_status` tinyint  COMMENT '通知状态(0-未发送 1-已发送 2-已确认 3-已拒绝)' ,
    `notice_content` varchar(255)   COMMENT '通知内容' ,
    `create_time` datetime  COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='面试通知表';


-- 初始化菜单
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES (1, '面试通知表', 'web/interviewNotice/index', NULL, 0, 0, 'icon-menu', 0, 0, 0, 10000, now(), 10000, now());

-- 菜单ID
set @menuId = @@identity;

INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '查看', '', 'web:interviewNotice:page', 1, 0, '', 0, 0, 0, 10000, now(), 10000, now());
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '新增', '', 'web:interviewNotice:save', 1, 0, '', 1, 0, 0, 10000, now(), 10000, now());
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '修改', '', 'web:interviewNotice:update,web:interviewNotice:info', 1, 0, '', 2, 0, 0, 10000, now(), 10000, now());
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '删除', '', 'web:interviewNotice:delete', 1, 0, '', 3, 0, 0, 10000, now(), 10000, now());

DROP TABLE IF EXISTS `company_profile`;
CREATE TABLE `company_profile` (
    `id` int PRIMARY KEY auto_increment COMMENT '主键ID' ,
    `user_id` int  COMMENT '关联的企业用户ID' ,
    `company_name` varchar(255)   COMMENT '企业名称' ,
    `company_description` varchar(255)   COMMENT '企业简介' ,
    `industry` varchar(255)   COMMENT '所属行业' ,
    `company_size` varchar(255)   COMMENT '企业规模' ,
    `company_logo` varchar(255)   COMMENT '企业LogoURL' ,
    `contact_person` varchar(255)   COMMENT '联系人' ,
    `contact_phone` varchar(255)   COMMENT '联系电话' ,
    `company_address` varchar(255)   COMMENT '企业地址' ,
    `create_time` datetime  COMMENT '创建时间' ,
    `update_time` datetime  COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='企业信息表';


-- 初始化菜单
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES (1, '企业信息表', 'web/companyProfile/index', NULL, 0, 0, 'icon-menu', 0, 0, 0, 10000, now(), 10000, now());

-- 菜单ID
set @menuId = @@identity;

INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '查看', '', 'web:companyProfile:page', 1, 0, '', 0, 0, 0, 10000, now(), 10000, now());
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '新增', '', 'web:companyProfile:save', 1, 0, '', 1, 0, 0, 10000, now(), 10000, now());
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '修改', '', 'web:companyProfile:update,web:companyProfile:info', 1, 0, '', 2, 0, 0, 10000, now(), 10000, now());
INSERT INTO sys_menu (pid, name, url, authority, type, open_style, icon, sort, version, deleted, creator, create_time, updater, update_time) VALUES ((SELECT @menuId), '删除', '', 'web:companyProfile:delete', 1, 0, '', 3, 0, 0, 10000, now(), 10000, now());
