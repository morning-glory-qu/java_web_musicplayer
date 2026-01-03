/*
 Navicat Premium Data Transfer

 Source Server         : test
 Source Server Type    : MySQL
 Source Server Version : 50726
 Source Host           : localhost:3307
 Source Schema         : music

 Target Server Type    : MySQL
 Target Server Version : 50726
 File Encoding         : 65001

 Date: 07/01/2025 15:11:02
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin`  (
  `id` int(11) NOT NULL,
  `username` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `password` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of admin
-- ----------------------------
INSERT INTO `admin` VALUES (1, 'admin', '123456');

-- ----------------------------
-- Table structure for cart
-- ----------------------------
DROP TABLE IF EXISTS `cart`;
CREATE TABLE `cart`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `mid` int(11) NULL DEFAULT NULL,
  `uid` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of cart
-- ----------------------------
INSERT INTO `cart` VALUES (1, 3, 5);
INSERT INTO `cart` VALUES (2, 4, 5);

-- ----------------------------
-- Table structure for comments
-- ----------------------------
DROP TABLE IF EXISTS `comments`;
CREATE TABLE `comments`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `content` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `pid` int(11) NULL DEFAULT NULL,
  `uid` int(11) NULL DEFAULT NULL,
  `times` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of comments
-- ----------------------------

-- ----------------------------
-- Table structure for music
-- ----------------------------
DROP TABLE IF EXISTS `music`;
CREATE TABLE `music`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `names` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `creater` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `times` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `opencount` int(11) NULL DEFAULT 0,
  `downcount` int(11) NULL DEFAULT 0,
  `alltime` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `img` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `url` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `type` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 13 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of music
-- ----------------------------
INSERT INTO `music` VALUES (2, '江南', '林俊杰', '2021-12-12 21:36', 0, 0, '4:27', '4fa6042c-db24-4ef3-9386-623b713458f4.jpeg', '15b8be17-ca8a-4c85-bf86-79274230ccc1.mp3', '流行');
INSERT INTO `music` VALUES (3, '花海', '周杰伦', '2021-12-12 21:39', 1, 2, '4:3', '9df48700-67a6-4bd2-a77c-912b2d92d403.jpeg', '2ae94248-146f-45a4-9343-ca38df860ff8.mp3', '流行');
INSERT INTO `music` VALUES (4, '花海', '周杰伦', '2021-12-12 21:39', 1, 1, '4:3', '9df48700-67a6-4bd2-a77c-912b2d92d403.jpeg', '2ae94248-146f-45a4-9343-ca38df860ff8.mp3', '流行');
INSERT INTO `music` VALUES (5, '花海', '周杰伦', '2021-12-12 21:39', 1, 1, '4:3', '9df48700-67a6-4bd2-a77c-912b2d92d403.jpeg', '2ae94248-146f-45a4-9343-ca38df860ff8.mp3', '流行');
INSERT INTO `music` VALUES (6, '花海', '周杰伦', '2021-12-12 21:39', 5, 1, '4:3', '9df48700-67a6-4bd2-a77c-912b2d92d403.jpeg', '2ae94248-146f-45a4-9343-ca38df860ff8.mp3', '流行');
INSERT INTO `music` VALUES (7, '花海', '周杰伦', '2021-12-12 21:39', 0, 1, '4:3', '9df48700-67a6-4bd2-a77c-912b2d92d403.jpeg', '2ae94248-146f-45a4-9343-ca38df860ff8.mp3', '流行');
INSERT INTO `music` VALUES (8, '花海', '周杰伦', '2021-12-12 21:39', 0, 1, '4:3', '9df48700-67a6-4bd2-a77c-912b2d92d403.jpeg', '2ae94248-146f-45a4-9343-ca38df860ff8.mp3', '流行');
INSERT INTO `music` VALUES (9, '花海', '周杰伦', '2021-12-12 21:39', 0, 1, '4:3', '9df48700-67a6-4bd2-a77c-912b2d92d403.jpeg', '2ae94248-146f-45a4-9343-ca38df860ff8.mp3', '流行');
INSERT INTO `music` VALUES (10, '花海', '周杰伦', '2021-12-12 21:39', 0, 1, '4:3', '9df48700-67a6-4bd2-a77c-912b2d92d403.jpeg', '2ae94248-146f-45a4-9343-ca38df860ff8.mp3', '流行');
INSERT INTO `music` VALUES (11, '花海', '周杰伦', '2021-12-12 21:39', 0, 1, '4:3', '9df48700-67a6-4bd2-a77c-912b2d92d403.jpeg', '2ae94248-146f-45a4-9343-ca38df860ff8.mp3', '流行');
INSERT INTO `music` VALUES (12, '花海', '周杰伦', '2021-12-12 21:39', 0, 1, '4:3', '9df48700-67a6-4bd2-a77c-912b2d92d403.jpeg', '2ae94248-146f-45a4-9343-ca38df860ff8.mp3', '流行');

-- ----------------------------
-- Table structure for person
-- ----------------------------
DROP TABLE IF EXISTS `person`;
CREATE TABLE `person`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `names` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `img` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `details` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of person
-- ----------------------------
INSERT INTO `person` VALUES (1, '周杰伦', '03828095-4bce-4d36-a14c-533148c16566.jpeg', '周杰伦（Jay Chou），1979年1月18日出生于台湾省新北市，祖籍福建省泉州市永春县，中国台湾流行乐男歌手、音乐人、演员、导演、编剧，毕业于淡江中学。');
INSERT INTO `person` VALUES (2, '林俊杰', '7d118dff-830c-4850-a0a7-c3a154336ed9.jpeg', '林俊杰（JJ Lin），1981年3月27日出生于新加坡，祖籍中国福建省厦门市同安区1，华语流行乐男歌手、音乐人、潮牌主理人');

-- ----------------------------
-- Table structure for type
-- ----------------------------
DROP TABLE IF EXISTS `type`;
CREATE TABLE `type`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `names` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of type
-- ----------------------------
INSERT INTO `type` VALUES (1, '摇滚');
INSERT INTO `type` VALUES (2, 'DJ');
INSERT INTO `type` VALUES (3, '流行');
INSERT INTO `type` VALUES (4, '电音');

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `stno` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `pwd` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `email` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `time` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `sums` double(11, 2) NULL DEFAULT NULL,
  `img` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (5, '001', '123456', '张三2', 'zhangsan@qq.com', '2025-01-03 16:54', 0.00, 'c80cdd1d-e7df-4d65-9dfa-64358267e409.jpeg');
INSERT INTO `user` VALUES (6, '002', '123456', '李四2', '114@qq.com', '2025-01-03 16:54', 0.00, '9615bfba-409d-41b8-8427-831da64d16f8.jpeg');

SET FOREIGN_KEY_CHECKS = 1;
