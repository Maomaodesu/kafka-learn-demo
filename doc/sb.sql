/*
SQLyog Community v13.1.6 (64 bit)
MySQL - 5.7.40 : Database - small-boss-dev
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`small-boss-dev` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_german2_ci */;

USE `small-boss-dev`;

/*Table structure for table `sb_ali_pay_config` */

DROP TABLE IF EXISTS `sb_ali_pay_config`;

CREATE TABLE `sb_ali_pay_config` (
                                     `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                     `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                                     `app_id` varchar(200) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL COMMENT '应用id',
                                     `private_key` varchar(4000) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL COMMENT '应用私钥',
                                     `alipay_public_key` varchar(2000) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL COMMENT '支付宝公钥',
                                     `create_time` datetime DEFAULT NULL,
                                     `update_time` datetime DEFAULT NULL,
                                     PRIMARY KEY (`id`),
                                     UNIQUE KEY `un` (`merchant_id`),
                                     KEY `key` (`merchant_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_commodity` */

DROP TABLE IF EXISTS `sb_commodity`;

CREATE TABLE `sb_commodity` (
                                `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                                `name` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL COMMENT '名称',
                                `head_url` varchar(800) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL COMMENT '头图',
                                `is_charge` tinyint(1) DEFAULT '1' COMMENT '是否收费',
                                `price` decimal(10,2) DEFAULT '0.00' COMMENT '价格',
                                `type` varchar(20) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL COMMENT '类型',
                                `description` text CHARACTER SET utf8 COLLATE utf8_unicode_ci COMMENT '描述',
                                `content` varchar(500) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL COMMENT '内容',
                                `views` int(11) DEFAULT '0' COMMENT '浏览量',
                                `is_delist` tinyint(1) DEFAULT '0' COMMENT '是否下架',
                                `is_delete` tinyint(1) DEFAULT '0' COMMENT '是否删除',
                                `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                PRIMARY KEY (`id`),
                                KEY `key` (`merchant_id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_commodity_comment` */

DROP TABLE IF EXISTS `sb_commodity_comment`;

CREATE TABLE `sb_commodity_comment` (
                                        `id` bigint(20) NOT NULL,
                                        `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                                        `item_id` bigint(20) NOT NULL COMMENT '条目id',
                                        `user_id` bigint(20) NOT NULL COMMENT '评论用户id',
                                        `parent_id` bigint(20) DEFAULT NULL COMMENT '他的父级评论id',
                                        `content` varchar(1000) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL COMMENT '内容',
                                        `is_publisher` tinyint(1) DEFAULT '0' COMMENT '是否为发布者',
                                        `like_count` int(11) DEFAULT '0' COMMENT '点赞数',
                                        `is_delete` tinyint(1) DEFAULT '0' COMMENT '是否删除',
                                        `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                        PRIMARY KEY (`id`),
                                        KEY `k` (`item_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_commodity_order` */

DROP TABLE IF EXISTS `sb_commodity_order`;

CREATE TABLE `sb_commodity_order` (
                                      `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                      `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                      `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                                      `commodity_id` bigint(20) NOT NULL COMMENT '商品id',
                                      `order_number` varchar(32) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '订单编号',
                                      `callback_url` varchar(500) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '回调url',
                                      `offset_code` varchar(12) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '抵消码',
                                      `money` decimal(10,2) NOT NULL COMMENT '金额',
                                      `money_explain` varchar(50) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '价格说明（优惠扣减说明等...）',
                                      `pay_type` int(1) NOT NULL COMMENT '支付渠道（1：支付宝、2：微信）',
                                      `pay_status` int(1) NOT NULL COMMENT '支付状态（0：未付款，1：已付款）',
                                      `expire_time` datetime NOT NULL COMMENT '过期时间',
                                      `qr_code` varchar(200) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '支付二维码',
                                      `is_evaluate` tinyint(1) DEFAULT '0' COMMENT '用户是否评价过true：已评价，false：未评价',
                                      `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                      `creator` varchar(32) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '创建人',
                                      `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                      `updater` varchar(32) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '修改人',
                                      PRIMARY KEY (`id`),
                                      UNIQUE KEY `uk` (`user_id`,`merchant_id`,`commodity_id`),
                                      UNIQUE KEY `uk-order-number` (`order_number`),
                                      KEY `key` (`order_number`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_commodity_type` */

DROP TABLE IF EXISTS `sb_commodity_type`;

CREATE TABLE `sb_commodity_type` (
                                     `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                     `name` varchar(10) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL COMMENT '商品类型名称',
                                     `create_time` datetime DEFAULT NULL,
                                     PRIMARY KEY (`id`),
                                     UNIQUE KEY `un` (`name`),
                                     KEY `key` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_coupon` */

DROP TABLE IF EXISTS `sb_coupon`;

CREATE TABLE `sb_coupon` (
                             `id` bigint(20) NOT NULL,
                             `remark` varchar(50) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '备注',
                             `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                             `commodity_id` bigint(20) NOT NULL COMMENT '商品id',
                             `money` decimal(10,2) NOT NULL COMMENT '优惠金额',
                             `number` int(4) NOT NULL COMMENT '数量',
                             `start_time` datetime NOT NULL COMMENT '开始时间',
                             `end_time` datetime NOT NULL COMMENT '过期时间',
                             `coupon_status` tinyint(1) DEFAULT '1' COMMENT '优惠券状态',
                             `share_image_url` varchar(500) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '优惠券分享图url',
                             `is_effective` tinyint(1) DEFAULT '1' COMMENT '是否有效，1有效，0无效',
                             `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                             `update_time` datetime DEFAULT NULL COMMENT '有效时间',
                             PRIMARY KEY (`id`),
                             KEY `key` (`commodity_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_coupon_log_0` */

DROP TABLE IF EXISTS `sb_coupon_log_0`;

CREATE TABLE `sb_coupon_log_0` (
                                   `id` bigint(20) NOT NULL,
                                   `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                   `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                                   `coupon_id` bigint(20) NOT NULL COMMENT '优惠卷id',
                                   `offset_code` varchar(12) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '抵消码',
                                   `log_status` tinyint(1) DEFAULT '1' COMMENT '使用状态，0 未使用，1 使用中（已生成二维码但未支付），3 已支付',
                                   `order_number` varchar(32) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '订单编号',
                                   `create_time` datetime DEFAULT NULL,
                                   `update_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un` (`user_id`,`coupon_id`),
                                   KEY `key` (`coupon_id`),
                                   KEY `key02` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_coupon_log_1` */

DROP TABLE IF EXISTS `sb_coupon_log_1`;

CREATE TABLE `sb_coupon_log_1` (
                                   `id` bigint(20) NOT NULL,
                                   `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                   `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                                   `coupon_id` bigint(20) NOT NULL COMMENT '优惠卷id',
                                   `offset_code` varchar(12) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '抵消码',
                                   `log_status` tinyint(1) DEFAULT '1' COMMENT '使用状态，0 未使用，1 使用中（已生成二维码但未支付），3 已支付',
                                   `order_number` varchar(32) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '订单编号',
                                   `create_time` datetime DEFAULT NULL,
                                   `update_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un` (`user_id`,`coupon_id`),
                                   KEY `key` (`coupon_id`),
                                   KEY `key02` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_coupon_log_2` */

DROP TABLE IF EXISTS `sb_coupon_log_2`;

CREATE TABLE `sb_coupon_log_2` (
                                   `id` bigint(20) NOT NULL,
                                   `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                   `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                                   `coupon_id` bigint(20) NOT NULL COMMENT '优惠卷id',
                                   `offset_code` varchar(12) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '抵消码',
                                   `log_status` tinyint(1) DEFAULT '1' COMMENT '使用状态，0 未使用，1 使用中（已生成二维码但未支付），3 已支付',
                                   `order_number` varchar(32) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '订单编号',
                                   `create_time` datetime DEFAULT NULL,
                                   `update_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un` (`user_id`,`coupon_id`),
                                   KEY `key` (`coupon_id`),
                                   KEY `key02` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_coupon_log_3` */

DROP TABLE IF EXISTS `sb_coupon_log_3`;

CREATE TABLE `sb_coupon_log_3` (
                                   `id` bigint(20) NOT NULL,
                                   `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                   `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                                   `coupon_id` bigint(20) NOT NULL COMMENT '优惠卷id',
                                   `offset_code` varchar(12) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '抵消码',
                                   `log_status` tinyint(1) DEFAULT '1' COMMENT '使用状态，0 未使用，1 使用中（已生成二维码但未支付），3 已支付',
                                   `order_number` varchar(32) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '订单编号',
                                   `create_time` datetime DEFAULT NULL,
                                   `update_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un` (`user_id`,`coupon_id`),
                                   KEY `key` (`coupon_id`),
                                   KEY `key02` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_coupon_log_4` */

DROP TABLE IF EXISTS `sb_coupon_log_4`;

CREATE TABLE `sb_coupon_log_4` (
                                   `id` bigint(20) NOT NULL,
                                   `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                   `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                                   `coupon_id` bigint(20) NOT NULL COMMENT '优惠卷id',
                                   `offset_code` varchar(12) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '抵消码',
                                   `log_status` tinyint(1) DEFAULT '1' COMMENT '使用状态，0 未使用，1 使用中（已生成二维码但未支付），3 已支付',
                                   `order_number` varchar(32) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '订单编号',
                                   `create_time` datetime DEFAULT NULL,
                                   `update_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un` (`user_id`,`coupon_id`),
                                   KEY `key` (`coupon_id`),
                                   KEY `key02` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_coupon_log_5` */

DROP TABLE IF EXISTS `sb_coupon_log_5`;

CREATE TABLE `sb_coupon_log_5` (
                                   `id` bigint(20) NOT NULL,
                                   `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                   `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                                   `coupon_id` bigint(20) NOT NULL COMMENT '优惠卷id',
                                   `offset_code` varchar(12) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '抵消码',
                                   `log_status` tinyint(1) DEFAULT '1' COMMENT '使用状态，0 未使用，1 使用中（已生成二维码但未支付），3 已支付',
                                   `order_number` varchar(32) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '订单编号',
                                   `create_time` datetime DEFAULT NULL,
                                   `update_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un` (`user_id`,`coupon_id`),
                                   KEY `key` (`coupon_id`),
                                   KEY `key02` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_coupon_log_6` */

DROP TABLE IF EXISTS `sb_coupon_log_6`;

CREATE TABLE `sb_coupon_log_6` (
                                   `id` bigint(20) NOT NULL,
                                   `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                   `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                                   `coupon_id` bigint(20) NOT NULL COMMENT '优惠卷id',
                                   `offset_code` varchar(12) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '抵消码',
                                   `log_status` tinyint(1) DEFAULT '1' COMMENT '使用状态，0 未使用，1 使用中（已生成二维码但未支付），3 已支付',
                                   `order_number` varchar(32) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '订单编号',
                                   `create_time` datetime DEFAULT NULL,
                                   `update_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un` (`user_id`,`coupon_id`),
                                   KEY `key` (`coupon_id`),
                                   KEY `key02` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_coupon_log_7` */

DROP TABLE IF EXISTS `sb_coupon_log_7`;

CREATE TABLE `sb_coupon_log_7` (
                                   `id` bigint(20) NOT NULL,
                                   `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                   `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                                   `coupon_id` bigint(20) NOT NULL COMMENT '优惠卷id',
                                   `offset_code` varchar(12) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '抵消码',
                                   `log_status` tinyint(1) DEFAULT '1' COMMENT '使用状态，0 未使用，1 使用中（已生成二维码但未支付），3 已支付',
                                   `order_number` varchar(32) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '订单编号',
                                   `create_time` datetime DEFAULT NULL,
                                   `update_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un` (`user_id`,`coupon_id`),
                                   KEY `key` (`coupon_id`),
                                   KEY `key02` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_coupon_log_8` */

DROP TABLE IF EXISTS `sb_coupon_log_8`;

CREATE TABLE `sb_coupon_log_8` (
                                   `id` bigint(20) NOT NULL,
                                   `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                   `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                                   `coupon_id` bigint(20) NOT NULL COMMENT '优惠卷id',
                                   `offset_code` varchar(12) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '抵消码',
                                   `log_status` tinyint(1) DEFAULT '1' COMMENT '使用状态，0 未使用，1 使用中（已生成二维码但未支付），3 已支付',
                                   `order_number` varchar(32) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '订单编号',
                                   `create_time` datetime DEFAULT NULL,
                                   `update_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un` (`user_id`,`coupon_id`),
                                   KEY `key` (`coupon_id`),
                                   KEY `key02` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_coupon_log_9` */

DROP TABLE IF EXISTS `sb_coupon_log_9`;

CREATE TABLE `sb_coupon_log_9` (
                                   `id` bigint(20) NOT NULL,
                                   `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                   `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                                   `coupon_id` bigint(20) NOT NULL COMMENT '优惠卷id',
                                   `offset_code` varchar(12) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '抵消码',
                                   `log_status` tinyint(1) DEFAULT '1' COMMENT '使用状态，0 未使用，1 使用中（已生成二维码但未支付），3 已支付',
                                   `order_number` varchar(32) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '订单编号',
                                   `create_time` datetime DEFAULT NULL,
                                   `update_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un` (`user_id`,`coupon_id`),
                                   KEY `key` (`coupon_id`),
                                   KEY `key02` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_ip_black_list` */

DROP TABLE IF EXISTS `sb_ip_black_list`;

CREATE TABLE `sb_ip_black_list` (
                                    `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                    `ip` varchar(20) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL COMMENT 'ip',
                                    `explain` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL COMMENT '说明',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    PRIMARY KEY (`id`),
                                    UNIQUE KEY `un` (`ip`),
                                    KEY `key` (`ip`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_like_0` */

DROP TABLE IF EXISTS `sb_like_0`;

CREATE TABLE `sb_like_0` (
                             `id` bigint(20) NOT NULL,
                             `item_id` bigint(20) NOT NULL COMMENT '点赞条目id',
                             `user_id` bigint(20) NOT NULL COMMENT '用户id',
                             `like` tinyint(1) NOT NULL COMMENT '是否点赞，true点赞，false未点赞',
                             `create_time` datetime DEFAULT NULL,
                             `update_time` datetime DEFAULT NULL,
                             PRIMARY KEY (`id`),
                             UNIQUE KEY `un` (`item_id`,`user_id`),
                             KEY `k` (`item_id`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_like_1` */

DROP TABLE IF EXISTS `sb_like_1`;

CREATE TABLE `sb_like_1` (
                             `id` bigint(20) NOT NULL,
                             `item_id` bigint(20) NOT NULL COMMENT '点赞条目id',
                             `user_id` bigint(20) NOT NULL COMMENT '用户id',
                             `like` tinyint(1) NOT NULL COMMENT '是否点赞，true点赞，false未点赞',
                             `create_time` datetime DEFAULT NULL,
                             `update_time` datetime DEFAULT NULL,
                             PRIMARY KEY (`id`),
                             UNIQUE KEY `un` (`item_id`,`user_id`),
                             KEY `k` (`item_id`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_like_2` */

DROP TABLE IF EXISTS `sb_like_2`;

CREATE TABLE `sb_like_2` (
                             `id` bigint(20) NOT NULL,
                             `item_id` bigint(20) NOT NULL COMMENT '点赞条目id',
                             `user_id` bigint(20) NOT NULL COMMENT '用户id',
                             `like` tinyint(1) NOT NULL COMMENT '是否点赞，true点赞，false未点赞',
                             `create_time` datetime DEFAULT NULL,
                             `update_time` datetime DEFAULT NULL,
                             PRIMARY KEY (`id`),
                             UNIQUE KEY `un` (`item_id`,`user_id`),
                             KEY `k` (`item_id`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_like_3` */

DROP TABLE IF EXISTS `sb_like_3`;

CREATE TABLE `sb_like_3` (
                             `id` bigint(20) NOT NULL,
                             `item_id` bigint(20) NOT NULL COMMENT '点赞条目id',
                             `user_id` bigint(20) NOT NULL COMMENT '用户id',
                             `like` tinyint(1) NOT NULL COMMENT '是否点赞，true点赞，false未点赞',
                             `create_time` datetime DEFAULT NULL,
                             `update_time` datetime DEFAULT NULL,
                             PRIMARY KEY (`id`),
                             UNIQUE KEY `un` (`item_id`,`user_id`),
                             KEY `k` (`item_id`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_like_4` */

DROP TABLE IF EXISTS `sb_like_4`;

CREATE TABLE `sb_like_4` (
                             `id` bigint(20) NOT NULL,
                             `item_id` bigint(20) NOT NULL COMMENT '点赞条目id',
                             `user_id` bigint(20) NOT NULL COMMENT '用户id',
                             `like` tinyint(1) NOT NULL COMMENT '是否点赞，true点赞，false未点赞',
                             `create_time` datetime DEFAULT NULL,
                             `update_time` datetime DEFAULT NULL,
                             PRIMARY KEY (`id`),
                             UNIQUE KEY `un` (`item_id`,`user_id`),
                             KEY `k` (`item_id`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_like_5` */

DROP TABLE IF EXISTS `sb_like_5`;

CREATE TABLE `sb_like_5` (
                             `id` bigint(20) NOT NULL,
                             `item_id` bigint(20) NOT NULL COMMENT '点赞条目id',
                             `user_id` bigint(20) NOT NULL COMMENT '用户id',
                             `like` tinyint(1) NOT NULL COMMENT '是否点赞，true点赞，false未点赞',
                             `create_time` datetime DEFAULT NULL,
                             `update_time` datetime DEFAULT NULL,
                             PRIMARY KEY (`id`),
                             UNIQUE KEY `un` (`item_id`,`user_id`),
                             KEY `k` (`item_id`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_like_6` */

DROP TABLE IF EXISTS `sb_like_6`;

CREATE TABLE `sb_like_6` (
                             `id` bigint(20) NOT NULL,
                             `item_id` bigint(20) NOT NULL COMMENT '点赞条目id',
                             `user_id` bigint(20) NOT NULL COMMENT '用户id',
                             `like` tinyint(1) NOT NULL COMMENT '是否点赞，true点赞，false未点赞',
                             `create_time` datetime DEFAULT NULL,
                             `update_time` datetime DEFAULT NULL,
                             PRIMARY KEY (`id`),
                             UNIQUE KEY `un` (`item_id`,`user_id`),
                             KEY `k` (`item_id`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_like_7` */

DROP TABLE IF EXISTS `sb_like_7`;

CREATE TABLE `sb_like_7` (
                             `id` bigint(20) NOT NULL,
                             `item_id` bigint(20) NOT NULL COMMENT '点赞条目id',
                             `user_id` bigint(20) NOT NULL COMMENT '用户id',
                             `like` tinyint(1) NOT NULL COMMENT '是否点赞，true点赞，false未点赞',
                             `create_time` datetime DEFAULT NULL,
                             `update_time` datetime DEFAULT NULL,
                             PRIMARY KEY (`id`),
                             UNIQUE KEY `un` (`item_id`,`user_id`),
                             KEY `k` (`item_id`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_like_8` */

DROP TABLE IF EXISTS `sb_like_8`;

CREATE TABLE `sb_like_8` (
                             `id` bigint(20) NOT NULL,
                             `item_id` bigint(20) NOT NULL COMMENT '点赞条目id',
                             `user_id` bigint(20) NOT NULL COMMENT '用户id',
                             `like` tinyint(1) NOT NULL COMMENT '是否点赞，true点赞，false未点赞',
                             `create_time` datetime DEFAULT NULL,
                             `update_time` datetime DEFAULT NULL,
                             PRIMARY KEY (`id`),
                             UNIQUE KEY `un` (`item_id`,`user_id`),
                             KEY `k` (`item_id`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_like_9` */

DROP TABLE IF EXISTS `sb_like_9`;

CREATE TABLE `sb_like_9` (
                             `id` bigint(20) NOT NULL,
                             `item_id` bigint(20) NOT NULL COMMENT '点赞条目id',
                             `user_id` bigint(20) NOT NULL COMMENT '用户id',
                             `like` tinyint(1) NOT NULL COMMENT '是否点赞，true点赞，false未点赞',
                             `create_time` datetime DEFAULT NULL,
                             `update_time` datetime DEFAULT NULL,
                             PRIMARY KEY (`id`),
                             UNIQUE KEY `un` (`item_id`,`user_id`),
                             KEY `k` (`item_id`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_merchant` */

DROP TABLE IF EXISTS `sb_merchant`;

CREATE TABLE `sb_merchant` (
                               `id` bigint(20) NOT NULL AUTO_INCREMENT,
                               `user_id` bigint(20) NOT NULL COMMENT '用户id',
                               `merchant_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL COMMENT '商户名称',
                               `phone` varchar(11) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL COMMENT '商户联系方式',
                               `merchant_type` varchar(20) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL COMMENT '商户类型：商户的类型，例如餐饮、零售、服务等',
                               `intro` varchar(500) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL COMMENT '商户简介',
                               `expiration_time` date NOT NULL COMMENT '过期时间',
                               `status` int(11) NOT NULL COMMENT '状态（有效、过期、封禁）',
                               `mark` double(3,1) DEFAULT '0.0' COMMENT '评分',
  `head_view_url` varchar(500) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL COMMENT '头图',
  `other` varchar(500) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL COMMENT '其他（类似于扩展）',
  `create_time` datetime DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `un` (`user_id`),
  UNIQUE KEY `un02` (`phone`),
  KEY `key` (`user_id`),
  KEY `key02` (`phone`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_merchant_buy_log` */

DROP TABLE IF EXISTS `sb_merchant_buy_log`;

CREATE TABLE `sb_merchant_buy_log` (
                                       `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                       `user_id` bigint(20) NOT NULL COMMENT '用户 id',
                                       `order_number` varchar(64) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL COMMENT '订单编号',
                                       `service_year` int(11) NOT NULL COMMENT '开通年限',
                                       `money` decimal(10,2) NOT NULL COMMENT '金额',
                                       `pay_status` int(11) NOT NULL COMMENT '支付状态',
                                       `pay_type` int(11) NOT NULL COMMENT '支付类型',
                                       `callback_url` varchar(500) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL COMMENT '回调url，定时任务回查订单状态，便于成功回调',
                                       `qr_code` varchar(200) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL COMMENT '支付二维码',
                                       `qr_code_expiration_time` datetime NOT NULL COMMENT '二维码过期时间',
                                       `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                       `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                       PRIMARY KEY (`id`),
                                       UNIQUE KEY `un` (`order_number`),
                                       KEY `key` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_post` */

DROP TABLE IF EXISTS `sb_post`;

CREATE TABLE `sb_post` (
                           `id` bigint(20) NOT NULL,
                           `user_id` bigint(20) NOT NULL COMMENT '用户id',
                           `content` varchar(1000) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '内容',
                           `img_url_list` json DEFAULT NULL COMMENT '图片列表',
                           `like_count` int(4) DEFAULT '0' COMMENT '点赞数',
                           `is_delete` tinyint(1) DEFAULT '0' COMMENT '是否删除',
                           `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                           PRIMARY KEY (`id`),
                           KEY `k` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_post_comment_child` */

DROP TABLE IF EXISTS `sb_post_comment_child`;

CREATE TABLE `sb_post_comment_child` (
                                         `id` bigint(20) NOT NULL,
                                         `item_id` bigint(20) NOT NULL COMMENT '条目id',
                                         `parent_id` bigint(20) NOT NULL COMMENT '父评论id，也即第一级评论',
                                         `reply_id` bigint(20) DEFAULT NULL COMMENT '被回复的评论id（没有则是回复父级评论，有则是回复这个人的评论）',
                                         `user_id` bigint(20) NOT NULL COMMENT '评论人id',
                                         `content` varchar(1000) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '内容',
                                         `like_count` int(4) DEFAULT '0' COMMENT '点赞数',
                                         `is_publisher` tinyint(1) DEFAULT '0' COMMENT '是否为发布者',
                                         `is_delete` tinyint(1) DEFAULT '0' COMMENT '是否删除',
                                         `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                         PRIMARY KEY (`id`),
                                         KEY `k01` (`parent_id`),
                                         KEY `k02` (`item_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_post_comment_parent` */

DROP TABLE IF EXISTS `sb_post_comment_parent`;

CREATE TABLE `sb_post_comment_parent` (
                                          `id` bigint(20) NOT NULL,
                                          `item_id` bigint(20) NOT NULL COMMENT '条目id',
                                          `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                          `content` varchar(1000) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '内容',
                                          `like_count` int(4) DEFAULT '0' COMMENT '点赞数',
                                          `is_publisher` tinyint(1) DEFAULT '0' COMMENT '是否为发布者',
                                          `is_delete` tinyint(1) DEFAULT '0' COMMENT '是否删除',
                                          `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                          PRIMARY KEY (`id`),
                                          KEY `k01` (`item_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_sms_log` */

DROP TABLE IF EXISTS `sb_sms_log`;

CREATE TABLE `sb_sms_log` (
                              `id` bigint(20) NOT NULL AUTO_INCREMENT,
                              `phone` varchar(11) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL COMMENT '号码',
                              `status` int(11) NOT NULL COMMENT '发送状态',
                              `remark` varchar(200) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL COMMENT '备注',
                              `create_time` datetime DEFAULT NULL COMMENT '发送时间',
                              PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=20 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_sys_outbox` */

DROP TABLE IF EXISTS `sb_sys_outbox`;

CREATE TABLE `sb_sys_outbox` (
                                 `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                 `content` varchar(2000) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '内容',
                                 `create_time` datetime DEFAULT NULL,
                                 PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_url_key` */

DROP TABLE IF EXISTS `sb_url_key`;

CREATE TABLE `sb_url_key` (
                              `id` bigint(20) NOT NULL AUTO_INCREMENT,
                              `key` varchar(64) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL COMMENT 'key',
                              `url` varchar(200) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL COMMENT '资源url',
                              `user_id` bigint(20) DEFAULT NULL COMMENT '上传用户',
                              `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                              `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                              PRIMARY KEY (`id`),
                              KEY `key` (`key`)
) ENGINE=InnoDB AUTO_INCREMENT=44 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user` */

DROP TABLE IF EXISTS `sb_user`;

CREATE TABLE `sb_user` (
                           `id` bigint(20) NOT NULL AUTO_INCREMENT,
                           `phone` varchar(15) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '电话',
                           `password` varchar(200) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '密码',
                           `avatar_url` varchar(500) COLLATE utf8mb4_german2_ci DEFAULT 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132' COMMENT '头像',
                           `nick_name` varchar(50) COLLATE utf8mb4_german2_ci DEFAULT '默认用户' COMMENT '昵称',
                           `openid` varchar(200) COLLATE utf8mb4_german2_ci DEFAULT NULL,
                           `session_key` varchar(200) COLLATE utf8mb4_german2_ci DEFAULT NULL,
                           `unionid` varchar(200) COLLATE utf8mb4_german2_ci DEFAULT NULL,
                           `sex` tinyint(1) DEFAULT '1' COMMENT '性别，0女1男',
                           `intro` varchar(256) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '简介',
                           `create_time` datetime DEFAULT NULL,
                           `update_time` datetime DEFAULT NULL,
                           PRIMARY KEY (`id`),
                           UNIQUE KEY `un_1` (`phone`),
                           UNIQUE KEY `un_2` (`openid`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_commodity` */

DROP TABLE IF EXISTS `sb_user_commodity`;

CREATE TABLE `sb_user_commodity` (
                                     `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                     `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                     `merchant_id` bigint(20) NOT NULL COMMENT '商户id',
                                     `commodity_id` bigint(20) NOT NULL COMMENT '商品id',
                                     `money` decimal(10,2) NOT NULL COMMENT '金额',
                                     `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                     PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follow_0` */

DROP TABLE IF EXISTS `sb_user_follow_0`;

CREATE TABLE `sb_user_follow_0` (
                                    `id` bigint(20) NOT NULL,
                                    `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                    `follow_user_id` bigint(20) NOT NULL COMMENT '关注的用户id',
                                    `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                    PRIMARY KEY (`id`),
                                    UNIQUE KEY `un` (`user_id`,`follow_user_id`),
                                    KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follow_1` */

DROP TABLE IF EXISTS `sb_user_follow_1`;

CREATE TABLE `sb_user_follow_1` (
                                    `id` bigint(20) NOT NULL,
                                    `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                    `follow_user_id` bigint(20) NOT NULL COMMENT '关注的用户id',
                                    `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                    PRIMARY KEY (`id`),
                                    UNIQUE KEY `un` (`user_id`,`follow_user_id`),
                                    KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follow_2` */

DROP TABLE IF EXISTS `sb_user_follow_2`;

CREATE TABLE `sb_user_follow_2` (
                                    `id` bigint(20) NOT NULL,
                                    `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                    `follow_user_id` bigint(20) NOT NULL COMMENT '关注的用户id',
                                    `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                    PRIMARY KEY (`id`),
                                    UNIQUE KEY `un` (`user_id`,`follow_user_id`),
                                    KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follow_3` */

DROP TABLE IF EXISTS `sb_user_follow_3`;

CREATE TABLE `sb_user_follow_3` (
                                    `id` bigint(20) NOT NULL,
                                    `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                    `follow_user_id` bigint(20) NOT NULL COMMENT '关注的用户id',
                                    `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                    PRIMARY KEY (`id`),
                                    UNIQUE KEY `un` (`user_id`,`follow_user_id`),
                                    KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follow_4` */

DROP TABLE IF EXISTS `sb_user_follow_4`;

CREATE TABLE `sb_user_follow_4` (
                                    `id` bigint(20) NOT NULL,
                                    `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                    `follow_user_id` bigint(20) NOT NULL COMMENT '关注的用户id',
                                    `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                    PRIMARY KEY (`id`),
                                    UNIQUE KEY `un` (`user_id`,`follow_user_id`),
                                    KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follow_5` */

DROP TABLE IF EXISTS `sb_user_follow_5`;

CREATE TABLE `sb_user_follow_5` (
                                    `id` bigint(20) NOT NULL,
                                    `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                    `follow_user_id` bigint(20) NOT NULL COMMENT '关注的用户id',
                                    `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                    PRIMARY KEY (`id`),
                                    UNIQUE KEY `un` (`user_id`,`follow_user_id`),
                                    KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follow_6` */

DROP TABLE IF EXISTS `sb_user_follow_6`;

CREATE TABLE `sb_user_follow_6` (
                                    `id` bigint(20) NOT NULL,
                                    `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                    `follow_user_id` bigint(20) NOT NULL COMMENT '关注的用户id',
                                    `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                    PRIMARY KEY (`id`),
                                    UNIQUE KEY `un` (`user_id`,`follow_user_id`),
                                    KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follow_7` */

DROP TABLE IF EXISTS `sb_user_follow_7`;

CREATE TABLE `sb_user_follow_7` (
                                    `id` bigint(20) NOT NULL,
                                    `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                    `follow_user_id` bigint(20) NOT NULL COMMENT '关注的用户id',
                                    `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                    PRIMARY KEY (`id`),
                                    UNIQUE KEY `un` (`user_id`,`follow_user_id`),
                                    KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follow_8` */

DROP TABLE IF EXISTS `sb_user_follow_8`;

CREATE TABLE `sb_user_follow_8` (
                                    `id` bigint(20) NOT NULL,
                                    `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                    `follow_user_id` bigint(20) NOT NULL COMMENT '关注的用户id',
                                    `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                    PRIMARY KEY (`id`),
                                    UNIQUE KEY `un` (`user_id`,`follow_user_id`),
                                    KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follow_9` */

DROP TABLE IF EXISTS `sb_user_follow_9`;

CREATE TABLE `sb_user_follow_9` (
                                    `id` bigint(20) NOT NULL,
                                    `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                    `follow_user_id` bigint(20) NOT NULL COMMENT '关注的用户id',
                                    `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                    PRIMARY KEY (`id`),
                                    UNIQUE KEY `un` (`user_id`,`follow_user_id`),
                                    KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follower_0` */

DROP TABLE IF EXISTS `sb_user_follower_0`;

CREATE TABLE `sb_user_follower_0` (
                                      `id` bigint(20) NOT NULL,
                                      `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                      `follower_id` bigint(20) NOT NULL COMMENT '粉丝id',
                                      `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                      PRIMARY KEY (`id`),
                                      UNIQUE KEY `un` (`user_id`,`follower_id`),
                                      KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follower_1` */

DROP TABLE IF EXISTS `sb_user_follower_1`;

CREATE TABLE `sb_user_follower_1` (
                                      `id` bigint(20) NOT NULL,
                                      `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                      `follower_id` bigint(20) NOT NULL COMMENT '粉丝id',
                                      `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                      PRIMARY KEY (`id`),
                                      UNIQUE KEY `un` (`user_id`,`follower_id`),
                                      KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follower_2` */

DROP TABLE IF EXISTS `sb_user_follower_2`;

CREATE TABLE `sb_user_follower_2` (
                                      `id` bigint(20) NOT NULL,
                                      `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                      `follower_id` bigint(20) NOT NULL COMMENT '粉丝id',
                                      `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                      PRIMARY KEY (`id`),
                                      UNIQUE KEY `un` (`user_id`,`follower_id`),
                                      KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follower_3` */

DROP TABLE IF EXISTS `sb_user_follower_3`;

CREATE TABLE `sb_user_follower_3` (
                                      `id` bigint(20) NOT NULL,
                                      `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                      `follower_id` bigint(20) NOT NULL COMMENT '粉丝id',
                                      `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                      PRIMARY KEY (`id`),
                                      UNIQUE KEY `un` (`user_id`,`follower_id`),
                                      KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follower_4` */

DROP TABLE IF EXISTS `sb_user_follower_4`;

CREATE TABLE `sb_user_follower_4` (
                                      `id` bigint(20) NOT NULL,
                                      `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                      `follower_id` bigint(20) NOT NULL COMMENT '粉丝id',
                                      `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                      PRIMARY KEY (`id`),
                                      UNIQUE KEY `un` (`user_id`,`follower_id`),
                                      KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follower_5` */

DROP TABLE IF EXISTS `sb_user_follower_5`;

CREATE TABLE `sb_user_follower_5` (
                                      `id` bigint(20) NOT NULL,
                                      `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                      `follower_id` bigint(20) NOT NULL COMMENT '粉丝id',
                                      `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                      PRIMARY KEY (`id`),
                                      UNIQUE KEY `un` (`user_id`,`follower_id`),
                                      KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follower_6` */

DROP TABLE IF EXISTS `sb_user_follower_6`;

CREATE TABLE `sb_user_follower_6` (
                                      `id` bigint(20) NOT NULL,
                                      `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                      `follower_id` bigint(20) NOT NULL COMMENT '粉丝id',
                                      `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                      PRIMARY KEY (`id`),
                                      UNIQUE KEY `un` (`user_id`,`follower_id`),
                                      KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follower_7` */

DROP TABLE IF EXISTS `sb_user_follower_7`;

CREATE TABLE `sb_user_follower_7` (
                                      `id` bigint(20) NOT NULL,
                                      `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                      `follower_id` bigint(20) NOT NULL COMMENT '粉丝id',
                                      `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                      PRIMARY KEY (`id`),
                                      UNIQUE KEY `un` (`user_id`,`follower_id`),
                                      KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follower_8` */

DROP TABLE IF EXISTS `sb_user_follower_8`;

CREATE TABLE `sb_user_follower_8` (
                                      `id` bigint(20) NOT NULL,
                                      `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                      `follower_id` bigint(20) NOT NULL COMMENT '粉丝id',
                                      `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                      PRIMARY KEY (`id`),
                                      UNIQUE KEY `un` (`user_id`,`follower_id`),
                                      KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_follower_9` */

DROP TABLE IF EXISTS `sb_user_follower_9`;

CREATE TABLE `sb_user_follower_9` (
                                      `id` bigint(20) NOT NULL,
                                      `user_id` bigint(20) NOT NULL COMMENT '用户id',
                                      `follower_id` bigint(20) NOT NULL COMMENT '粉丝id',
                                      `status` tinyint(1) DEFAULT '1' COMMENT '状态，false未关注，true关注',
                                      PRIMARY KEY (`id`),
                                      UNIQUE KEY `un` (`user_id`,`follower_id`),
                                      KEY `key` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_inbox_0` */

DROP TABLE IF EXISTS `sb_user_inbox_0`;

CREATE TABLE `sb_user_inbox_0` (
                                   `id` bigint(20) NOT NULL,
                                   `uuid` varchar(128) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '消息数据唯一id',
                                   `message_type` tinyint(1) NOT NULL COMMENT '消息类型',
                                   `post_id` bigint(20) DEFAULT NULL COMMENT '帖子id',
                                   `item_id` bigint(20) NOT NULL COMMENT '业务数据id',
                                   `content` varchar(1000) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '内容',
                                   `service_message_type` tinyint(1) NOT NULL COMMENT '业务数据类型',
                                   `from_user_id` bigint(20) NOT NULL COMMENT '发起方的用户ID',
                                   `to_user_id` bigint(20) NOT NULL COMMENT '接收方的用户ID',
                                   `read_position_id` bigint(20) DEFAULT '0' COMMENT '用户最新读取位置ID',
                                   `create_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un01` (`uuid`),
                                   UNIQUE KEY `un02` (`item_id`,`service_message_type`,`to_user_id`),
                                   KEY `key` (`to_user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_inbox_1` */

DROP TABLE IF EXISTS `sb_user_inbox_1`;

CREATE TABLE `sb_user_inbox_1` (
                                   `id` bigint(20) NOT NULL,
                                   `uuid` varchar(128) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '消息数据唯一id',
                                   `message_type` tinyint(1) NOT NULL COMMENT '消息类型',
                                   `post_id` bigint(20) DEFAULT NULL COMMENT '帖子id',
                                   `item_id` bigint(20) NOT NULL COMMENT '业务数据id',
                                   `content` varchar(1000) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '内容',
                                   `service_message_type` tinyint(1) NOT NULL COMMENT '业务数据类型',
                                   `from_user_id` bigint(20) NOT NULL COMMENT '发起方的用户ID',
                                   `to_user_id` bigint(20) NOT NULL COMMENT '接收方的用户ID',
                                   `read_position_id` bigint(20) DEFAULT '0' COMMENT '用户最新读取位置ID',
                                   `create_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un01` (`uuid`),
                                   UNIQUE KEY `un02` (`item_id`,`service_message_type`,`to_user_id`),
                                   KEY `key` (`to_user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_inbox_2` */

DROP TABLE IF EXISTS `sb_user_inbox_2`;

CREATE TABLE `sb_user_inbox_2` (
                                   `id` bigint(20) NOT NULL,
                                   `uuid` varchar(128) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '消息数据唯一id',
                                   `message_type` tinyint(1) NOT NULL COMMENT '消息类型',
                                   `post_id` bigint(20) DEFAULT NULL COMMENT '帖子id',
                                   `item_id` bigint(20) NOT NULL COMMENT '业务数据id',
                                   `content` varchar(1000) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '内容',
                                   `service_message_type` tinyint(1) NOT NULL COMMENT '业务数据类型',
                                   `from_user_id` bigint(20) NOT NULL COMMENT '发起方的用户ID',
                                   `to_user_id` bigint(20) NOT NULL COMMENT '接收方的用户ID',
                                   `read_position_id` bigint(20) DEFAULT '0' COMMENT '用户最新读取位置ID',
                                   `create_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un01` (`uuid`),
                                   UNIQUE KEY `un02` (`item_id`,`service_message_type`,`to_user_id`),
                                   KEY `key` (`to_user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_inbox_3` */

DROP TABLE IF EXISTS `sb_user_inbox_3`;

CREATE TABLE `sb_user_inbox_3` (
                                   `id` bigint(20) NOT NULL,
                                   `uuid` varchar(128) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '消息数据唯一id',
                                   `message_type` tinyint(1) NOT NULL COMMENT '消息类型',
                                   `post_id` bigint(20) DEFAULT NULL COMMENT '帖子id',
                                   `item_id` bigint(20) NOT NULL COMMENT '业务数据id',
                                   `content` varchar(1000) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '内容',
                                   `service_message_type` tinyint(1) NOT NULL COMMENT '业务数据类型',
                                   `from_user_id` bigint(20) NOT NULL COMMENT '发起方的用户ID',
                                   `to_user_id` bigint(20) NOT NULL COMMENT '接收方的用户ID',
                                   `read_position_id` bigint(20) DEFAULT '0' COMMENT '用户最新读取位置ID',
                                   `create_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un01` (`uuid`),
                                   UNIQUE KEY `un02` (`item_id`,`service_message_type`,`to_user_id`),
                                   KEY `key` (`to_user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_inbox_4` */

DROP TABLE IF EXISTS `sb_user_inbox_4`;

CREATE TABLE `sb_user_inbox_4` (
                                   `id` bigint(20) NOT NULL,
                                   `uuid` varchar(128) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '消息数据唯一id',
                                   `message_type` tinyint(1) NOT NULL COMMENT '消息类型',
                                   `post_id` bigint(20) DEFAULT NULL COMMENT '帖子id',
                                   `item_id` bigint(20) NOT NULL COMMENT '业务数据id',
                                   `content` varchar(1000) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '内容',
                                   `service_message_type` tinyint(1) NOT NULL COMMENT '业务数据类型',
                                   `from_user_id` bigint(20) NOT NULL COMMENT '发起方的用户ID',
                                   `to_user_id` bigint(20) NOT NULL COMMENT '接收方的用户ID',
                                   `read_position_id` bigint(20) DEFAULT '0' COMMENT '用户最新读取位置ID',
                                   `create_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un01` (`uuid`),
                                   UNIQUE KEY `un02` (`item_id`,`service_message_type`,`to_user_id`),
                                   KEY `key` (`to_user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_inbox_5` */

DROP TABLE IF EXISTS `sb_user_inbox_5`;

CREATE TABLE `sb_user_inbox_5` (
                                   `id` bigint(20) NOT NULL,
                                   `uuid` varchar(128) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '消息数据唯一id',
                                   `message_type` tinyint(1) NOT NULL COMMENT '消息类型',
                                   `post_id` bigint(20) DEFAULT NULL COMMENT '帖子id',
                                   `item_id` bigint(20) NOT NULL COMMENT '业务数据id',
                                   `content` varchar(1000) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '内容',
                                   `service_message_type` tinyint(1) NOT NULL COMMENT '业务数据类型',
                                   `from_user_id` bigint(20) NOT NULL COMMENT '发起方的用户ID',
                                   `to_user_id` bigint(20) NOT NULL COMMENT '接收方的用户ID',
                                   `read_position_id` bigint(20) DEFAULT '0' COMMENT '用户最新读取位置ID',
                                   `create_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un01` (`uuid`),
                                   UNIQUE KEY `un02` (`item_id`,`service_message_type`,`to_user_id`),
                                   KEY `key` (`to_user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_inbox_6` */

DROP TABLE IF EXISTS `sb_user_inbox_6`;

CREATE TABLE `sb_user_inbox_6` (
                                   `id` bigint(20) NOT NULL,
                                   `uuid` varchar(128) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '消息数据唯一id',
                                   `message_type` tinyint(1) NOT NULL COMMENT '消息类型',
                                   `post_id` bigint(20) DEFAULT NULL COMMENT '帖子id',
                                   `item_id` bigint(20) NOT NULL COMMENT '业务数据id',
                                   `content` varchar(1000) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '内容',
                                   `service_message_type` tinyint(1) NOT NULL COMMENT '业务数据类型',
                                   `from_user_id` bigint(20) NOT NULL COMMENT '发起方的用户ID',
                                   `to_user_id` bigint(20) NOT NULL COMMENT '接收方的用户ID',
                                   `read_position_id` bigint(20) DEFAULT '0' COMMENT '用户最新读取位置ID',
                                   `create_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un01` (`uuid`),
                                   UNIQUE KEY `un02` (`item_id`,`service_message_type`,`to_user_id`),
                                   KEY `key` (`to_user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_inbox_7` */

DROP TABLE IF EXISTS `sb_user_inbox_7`;

CREATE TABLE `sb_user_inbox_7` (
                                   `id` bigint(20) NOT NULL,
                                   `uuid` varchar(128) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '消息数据唯一id',
                                   `message_type` tinyint(1) NOT NULL COMMENT '消息类型',
                                   `post_id` bigint(20) DEFAULT NULL COMMENT '帖子id',
                                   `item_id` bigint(20) NOT NULL COMMENT '业务数据id',
                                   `content` varchar(1000) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '内容',
                                   `service_message_type` tinyint(1) NOT NULL COMMENT '业务数据类型',
                                   `from_user_id` bigint(20) NOT NULL COMMENT '发起方的用户ID',
                                   `to_user_id` bigint(20) NOT NULL COMMENT '接收方的用户ID',
                                   `read_position_id` bigint(20) DEFAULT '0' COMMENT '用户最新读取位置ID',
                                   `create_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un01` (`uuid`),
                                   UNIQUE KEY `un02` (`item_id`,`service_message_type`,`to_user_id`),
                                   KEY `key` (`to_user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_inbox_8` */

DROP TABLE IF EXISTS `sb_user_inbox_8`;

CREATE TABLE `sb_user_inbox_8` (
                                   `id` bigint(20) NOT NULL,
                                   `uuid` varchar(128) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '消息数据唯一id',
                                   `message_type` tinyint(1) NOT NULL COMMENT '消息类型',
                                   `post_id` bigint(20) DEFAULT NULL COMMENT '帖子id',
                                   `item_id` bigint(20) NOT NULL COMMENT '业务数据id',
                                   `content` varchar(1000) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '内容',
                                   `service_message_type` tinyint(1) NOT NULL COMMENT '业务数据类型',
                                   `from_user_id` bigint(20) NOT NULL COMMENT '发起方的用户ID',
                                   `to_user_id` bigint(20) NOT NULL COMMENT '接收方的用户ID',
                                   `read_position_id` bigint(20) DEFAULT '0' COMMENT '用户最新读取位置ID',
                                   `create_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un01` (`uuid`),
                                   UNIQUE KEY `un02` (`item_id`,`service_message_type`,`to_user_id`),
                                   KEY `key` (`to_user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_inbox_9` */

DROP TABLE IF EXISTS `sb_user_inbox_9`;

CREATE TABLE `sb_user_inbox_9` (
                                   `id` bigint(20) NOT NULL,
                                   `uuid` varchar(128) COLLATE utf8mb4_german2_ci NOT NULL COMMENT '消息数据唯一id',
                                   `message_type` tinyint(1) NOT NULL COMMENT '消息类型',
                                   `post_id` bigint(20) DEFAULT NULL COMMENT '帖子id',
                                   `item_id` bigint(20) NOT NULL COMMENT '业务数据id',
                                   `content` varchar(1000) COLLATE utf8mb4_german2_ci DEFAULT NULL COMMENT '内容',
                                   `service_message_type` tinyint(1) NOT NULL COMMENT '业务数据类型',
                                   `from_user_id` bigint(20) NOT NULL COMMENT '发起方的用户ID',
                                   `to_user_id` bigint(20) NOT NULL COMMENT '接收方的用户ID',
                                   `read_position_id` bigint(20) DEFAULT '0' COMMENT '用户最新读取位置ID',
                                   `create_time` datetime DEFAULT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `un01` (`uuid`),
                                   UNIQUE KEY `un02` (`item_id`,`service_message_type`,`to_user_id`),
                                   KEY `key` (`to_user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*Table structure for table `sb_user_read_sys_outbox` */

DROP TABLE IF EXISTS `sb_user_read_sys_outbox`;

CREATE TABLE `sb_user_read_sys_outbox` (
                                           `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                           `sys_outbox_id` bigint(20) NOT NULL COMMENT '系统收件箱数据读取id',
                                           `user_id` bigint(20) NOT NULL COMMENT '读取的用户id',
                                           PRIMARY KEY (`id`),
                                           UNIQUE KEY `un` (`user_id`),
                                           KEY `key` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_german2_ci;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
