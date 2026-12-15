/*
 Navicat Premium Data Transfer

 Source Server         : mysql570
 Source Server Type    : MySQL
 Source Server Version : 50723
 Source Host           : localhost:3306
 Source Schema         : nursinghomesystem

 Target Server Type    : MySQL
 Target Server Version : 50723
 File Encoding         : 65001

 Date: 10/07/2024 00:15:49
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for dictionary
-- ----------------------------
DROP TABLE IF EXISTS `dictionary`;
CREATE TABLE `dictionary`  (
  `id` int(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `dic_code` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '字段',
  `dic_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '字段名',
  `code_index` int(11) NULL DEFAULT NULL COMMENT '编码',
  `index_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '编码名字  Search111 ',
  `super_id` int(11) NULL DEFAULT NULL COMMENT '父字段id',
  `beizhu` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` timestamp(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 143 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '字典表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of dictionary
-- ----------------------------
INSERT INTO `dictionary` VALUES (3, 'status_types', '寝室状态', 2, '已分配', NULL, NULL, '2023-02-16 15:19:14');
INSERT INTO `dictionary` VALUES (4, 'status_types', '寝室状态', 1, '未分配', NULL, NULL, '2023-02-16 15:19:14');
INSERT INTO `dictionary` VALUES (13, 'xuqiudai_types', '需求状态', 1, '未提交', NULL, NULL, '2023-02-16 15:19:15');
INSERT INTO `dictionary` VALUES (14, 'xuqiudai_types', '需求状态', 2, '已提交', NULL, NULL, '2023-02-16 15:19:15');
INSERT INTO `dictionary` VALUES (15, 'jiashuyijian_types', '类型', 1, '已处理', NULL, NULL, '2023-02-16 15:19:15');
INSERT INTO `dictionary` VALUES (16, 'jiashuyijian_types', '类型', 2, '未处理', NULL, NULL, '2023-02-16 15:19:15');
INSERT INTO `dictionary` VALUES (23, 'yanzheng_types', '严重程度', 1, '轻度', NULL, NULL, '2023-02-16 15:19:15');
INSERT INTO `dictionary` VALUES (24, 'yanzheng_types', '严重程度', 2, '中度', NULL, NULL, '2023-02-16 15:19:15');
INSERT INTO `dictionary` VALUES (28, 'sex_types', '性别', 1, '男', NULL, NULL, '2023-02-16 15:19:15');
INSERT INTO `dictionary` VALUES (29, 'sex_types', '性别', 2, '女', NULL, NULL, '2023-02-16 15:19:15');
INSERT INTO `dictionary` VALUES (32, 'jiankang_types', '健康状态', 1, '健康良好', NULL, NULL, '2023-02-16 15:19:15');
INSERT INTO `dictionary` VALUES (33, 'jiankang_types', '健康状态', 2, '轻微不适', NULL, NULL, '2023-02-16 15:19:15');
INSERT INTO `dictionary` VALUES (34, 'jiankang_types', '健康状态', 3, '中度疾病', NULL, NULL, '2023-02-16 15:19:15');
INSERT INTO `dictionary` VALUES (38, 'baojing_types', '健康报警', 1, '健康良好', NULL, '', '2024-06-24 19:50:39');
INSERT INTO `dictionary` VALUES (39, 'baojing_types', '健康报警', 2, '轻微不适', NULL, '', '2024-06-24 19:50:53');
INSERT INTO `dictionary` VALUES (40, 'baojing_types', '健康报警', 3, '中度疾病', NULL, '', '2024-06-24 19:51:06');
INSERT INTO `dictionary` VALUES (41, 'baojing_types', '健康报警', 4, '重度疾病', NULL, '', '2024-06-24 19:51:23');
INSERT INTO `dictionary` VALUES (42, 'baojing_types', '健康报警', 5, '长期护理需要', NULL, '', '2024-06-24 19:51:36');
INSERT INTO `dictionary` VALUES (43, 'baojing_types', '健康报警', 6, '精神健康问题', NULL, '', '2024-06-24 19:51:49');
INSERT INTO `dictionary` VALUES (44, 'baojing_types', '健康报警', 7, '行动不便', NULL, '', '2024-06-24 19:52:01');
INSERT INTO `dictionary` VALUES (45, 'baojing_types', '健康报警', 8, '失智症', NULL, '', '2024-06-24 19:52:16');
INSERT INTO `dictionary` VALUES (46, 'baojing_types', '健康报警', 9, '视力障碍', NULL, '', '2024-06-24 19:52:27');
INSERT INTO `dictionary` VALUES (47, 'baojing_types', '健康报警', 10, '听力障碍', NULL, '', '2024-06-24 19:52:43');
INSERT INTO `dictionary` VALUES (48, 'baojing_types', '健康报警', 11, '语言沟通障碍', NULL, '', '2024-06-24 19:52:55');
INSERT INTO `dictionary` VALUES (49, 'fangke_types', '来访目的', 1, '亲情探访', NULL, '', '2024-06-24 19:53:20');
INSERT INTO `dictionary` VALUES (50, 'fangke_types', '来访目的', 2, '医疗咨询', NULL, '', '2024-06-24 19:53:32');
INSERT INTO `dictionary` VALUES (51, 'fangke_types', '来访目的', 3, '法律事务', NULL, '', '2024-06-24 19:53:42');
INSERT INTO `dictionary` VALUES (52, 'fangke_types', '来访目的', 4, '财务安排', NULL, '', '2024-06-24 19:53:53');
INSERT INTO `dictionary` VALUES (53, 'fangke_types', '来访目的', 5, '生活需求讨论', NULL, '', '2024-06-24 19:54:05');
INSERT INTO `dictionary` VALUES (54, 'fangke_types', '来访目的', 6, '心理支持', NULL, '', '2024-06-24 19:54:48');
INSERT INTO `dictionary` VALUES (55, 'fangke_types', '来访目的', 7, '紧急情况响应', NULL, '', '2024-06-24 19:55:02');
INSERT INTO `dictionary` VALUES (56, 'fangke_types', '来访目的', 8, '参与活动或庆祝', NULL, '', '2024-06-24 19:55:25');
INSERT INTO `dictionary` VALUES (57, 'fangke_types', '来访目的', 9, '转院或出院手续', NULL, '', '2024-06-24 19:55:38');
INSERT INTO `dictionary` VALUES (58, 'fangke_types', '来访目的', 10, '其他杂项事宜', NULL, '', '2024-06-24 19:55:52');
INSERT INTO `dictionary` VALUES (59, 'meishi_types', '食物类型', 1, '主食（米饭、面条、馒头、面包）', NULL, '', '2024-06-24 19:57:06');
INSERT INTO `dictionary` VALUES (60, 'meishi_types', '食物类型', 2, '肉类（鸡肉、牛肉、猪肉、羊肉）', NULL, '', '2024-06-24 19:57:37');
INSERT INTO `dictionary` VALUES (61, 'meishi_types', '食物类型', 3, '海鲜（鱼、虾、蟹、贝类）', NULL, '', '2024-06-24 19:57:55');
INSERT INTO `dictionary` VALUES (62, 'meishi_types', '食物类型', 4, '蔬菜（叶菜类、根茎类、瓜果类）', NULL, '', '2024-06-24 19:58:21');
INSERT INTO `dictionary` VALUES (63, 'meishi_types', '食物类型', 5, '水果（苹果、香蕉、橙子、葡萄等）', NULL, '', '2024-06-24 19:58:42');
INSERT INTO `dictionary` VALUES (64, 'meishi_types', '食物类型', 6, '豆制品（豆腐、豆浆、豆类制品）', NULL, '', '2024-06-24 19:59:02');
INSERT INTO `dictionary` VALUES (65, 'meishi_types', '食物类型', 7, '奶制品（牛奶、酸奶、奶酪）', NULL, '', '2024-06-24 19:59:21');
INSERT INTO `dictionary` VALUES (66, 'meishi_types', '食物类型', 8, '饮料（水、果汁、茶、咖啡）', NULL, '', '2024-06-24 19:59:40');
INSERT INTO `dictionary` VALUES (67, 'meishi_types', '食物类型', 9, '零食（糖果、饼干、坚果）', NULL, '', '2024-06-24 20:00:04');
INSERT INTO `dictionary` VALUES (68, 'meishi_types', '食物类型', 10, '特殊饮食(低盐、低糖、流质食品、全营养配方)', NULL, '', '2024-06-24 20:00:27');
INSERT INTO `dictionary` VALUES (69, 'news_types', '公告类型', 1, '日常通知', NULL, '', '2024-06-24 20:01:02');
INSERT INTO `dictionary` VALUES (70, 'news_types', '公告类型', 2, '活动安排', NULL, '', '2024-06-24 20:01:14');
INSERT INTO `dictionary` VALUES (71, 'news_types', '公告类型', 3, '健康提示', NULL, '', '2024-06-24 20:01:33');
INSERT INTO `dictionary` VALUES (72, 'news_types', '公告类型', 4, '安全警示', NULL, '', '2024-06-24 20:01:43');
INSERT INTO `dictionary` VALUES (73, 'news_types', '公告类型', 5, '政策变动', NULL, '', '2024-06-24 20:01:53');
INSERT INTO `dictionary` VALUES (74, 'news_types', '公告类型', 6, '维护通知', NULL, '', '2024-06-24 20:02:06');
INSERT INTO `dictionary` VALUES (75, 'news_types', '公告类型', 7, '家属交流', NULL, '', '2024-06-24 20:02:21');
INSERT INTO `dictionary` VALUES (76, 'news_types', '公告类型', 8, '人事变动', NULL, '', '2024-06-24 20:02:33');
INSERT INTO `dictionary` VALUES (77, 'news_types', '公告类型', 9, '财务信息', NULL, '', '2024-06-24 20:02:45');
INSERT INTO `dictionary` VALUES (78, 'qinshi_types', '寝室类型', 1, '单人标准间（一楼）', NULL, '', '2024-06-24 20:10:18');
INSERT INTO `dictionary` VALUES (79, 'qinshi_types', '寝室类型', 2, '单人标准间（二楼）', NULL, '', '2024-06-24 20:10:28');
INSERT INTO `dictionary` VALUES (80, 'qinshi_types', '寝室类型', 3, '护理型单人间（一楼）', NULL, '', '2024-06-24 20:10:39');
INSERT INTO `dictionary` VALUES (81, 'qinshi_types', '寝室类型', 4, '护理型单人间（二楼）', NULL, '', '2024-06-24 20:10:49');
INSERT INTO `dictionary` VALUES (82, 'tijian_types', '体检项目', 1, '常规检查（包括血压、心率、体重、身高等）', NULL, '', '2024-06-24 20:11:33');
INSERT INTO `dictionary` VALUES (83, 'tijian_types', '体检项目', 2, '血液检查（包括血常规、血糖、血脂等）', NULL, '', '2024-06-24 20:11:46');
INSERT INTO `dictionary` VALUES (84, 'tijian_types', '体检项目', 3, '尿液检查', NULL, '', '2024-06-24 20:11:57');
INSERT INTO `dictionary` VALUES (85, 'tijian_types', '体检项目', 4, '便检', NULL, '', '2024-06-24 20:12:08');
INSERT INTO `dictionary` VALUES (86, 'tijian_types', '体检项目', 5, '影像学检查（包括X光片、超声波检查等）', NULL, '', '2024-06-24 20:12:21');
INSERT INTO `dictionary` VALUES (87, 'tijian_types', '体检项目', 6, '眼科检查（视力、眼底等）', NULL, '', '2024-06-24 20:12:34');
INSERT INTO `dictionary` VALUES (88, 'tijian_types', '体检项目', 7, '耳鼻喉检查', NULL, '', '2024-06-24 20:12:54');
INSERT INTO `dictionary` VALUES (89, 'tijian_types', '体检项目', 8, '心电图', NULL, '', '2024-06-24 20:14:02');
INSERT INTO `dictionary` VALUES (90, 'tijian_types', '体检项目', 9, '肺功能检查', NULL, '', '2024-06-24 20:14:15');
INSERT INTO `dictionary` VALUES (91, 'waichu_types', '外出目的', 1, '购物', NULL, '', '2024-06-24 20:14:41');
INSERT INTO `dictionary` VALUES (92, 'waichu_types', '外出目的', 2, '探亲访友', NULL, '', '2024-06-24 20:14:52');
INSERT INTO `dictionary` VALUES (93, 'waichu_types', '外出目的', 3, '参加社交活动', NULL, '', '2024-06-24 20:15:01');
INSERT INTO `dictionary` VALUES (94, 'waichu_types', '外出目的', 4, '进行宗教活动', NULL, '', '2024-06-24 20:15:11');
INSERT INTO `dictionary` VALUES (95, 'waichu_types', '外出目的', 5, '前往医院或健康检查', NULL, '', '2024-06-24 20:15:22');
INSERT INTO `dictionary` VALUES (96, 'waichu_types', '外出目的', 6, '旅游', NULL, '', '2024-06-24 20:15:32');
INSERT INTO `dictionary` VALUES (97, 'waichu_types', '外出目的', 7, '参加养老院组织的外出活动', NULL, '', '2024-06-24 20:15:46');
INSERT INTO `dictionary` VALUES (98, 'waichu_types', '外出目的', 8, '个人事务处理（如银行、律师会见等）', NULL, '', '2024-06-24 20:15:58');
INSERT INTO `dictionary` VALUES (99, 'shigu_types', '事故类型', 1, '跌倒事故', NULL, '', '2024-06-24 20:16:35');
INSERT INTO `dictionary` VALUES (100, 'shigu_types', '事故类型', 2, '医疗事故', NULL, '', '2024-06-24 20:16:47');
INSERT INTO `dictionary` VALUES (101, 'shigu_types', '事故类型', 3, '走失事故', NULL, '', '2024-06-24 20:16:56');
INSERT INTO `dictionary` VALUES (102, 'shigu_types', '事故类型', 4, '食物中毒', NULL, '', '2024-06-24 20:17:08');
INSERT INTO `dictionary` VALUES (103, 'shigu_types', '事故类型', 5, '药物过敏反应', NULL, '', '2024-06-24 20:17:16');
INSERT INTO `dictionary` VALUES (104, 'shigu_types', '事故类型', 6, '内部冲突（老人之间或老人与员工之间）', NULL, '', '2024-06-24 20:17:27');
INSERT INTO `dictionary` VALUES (105, 'shigu_types', '事故类型', 7, '自然灾害（如火灾、地震）', NULL, '', '2024-06-24 20:17:36');
INSERT INTO `dictionary` VALUES (106, 'shigu_types', '事故类型', 8, '设备故障（如电梯停运、供暖中断）', NULL, '', '2024-06-24 20:17:47');
INSERT INTO `dictionary` VALUES (107, 'yaowu_types', '药物类型', 1, '心血管药物(包括抗高血压药、抗凝药、抗心律失常药等）', NULL, '', '2024-06-24 20:21:38');
INSERT INTO `dictionary` VALUES (108, 'yaowu_types', '药物类型', 2, '糖尿病药物（包括胰岛素、口服降糖药等)', NULL, '', '2024-06-24 20:21:56');
INSERT INTO `dictionary` VALUES (109, 'yaowu_types', '药物类型', 3, '神经系统药物(包括抗抑郁药、抗焦虑药、帕金森病药等）', NULL, '', '2024-06-24 20:22:19');
INSERT INTO `dictionary` VALUES (110, 'yaowu_types', '药物类型', 4, '疼痛管理药物(包括非处方止痛药、阿片类药物等)', NULL, '', '2024-06-24 20:22:48');
INSERT INTO `dictionary` VALUES (111, 'yaowu_types', '药物类型', 5, '消化系统药物(包括胃酸抑制剂、助消化药等)', NULL, '', '2024-06-24 20:23:05');
INSERT INTO `dictionary` VALUES (112, 'yaowu_types', '药物类型', 6, '呼吸系统药物（包括哮喘用药、抗COPD药物等)', NULL, '', '2024-06-24 20:23:23');
INSERT INTO `dictionary` VALUES (113, 'yaowu_types', '药物类型', 7, '营养补充剂（包括维生素、矿物质、膳食纤维等）', NULL, '', '2024-06-24 20:23:39');
INSERT INTO `dictionary` VALUES (114, 'yaowu_types', '药物类型', 8, '抗炎/抗感染药物（包括非甾体抗炎药（NSAIDs）、抗生素等）', NULL, '', '2024-06-24 20:23:57');
INSERT INTO `dictionary` VALUES (115, 'yaowu_types', '药物类型', 9, '内分泌药物（包括激素替代治疗药物等）', NULL, '', '2024-06-24 20:24:57');
INSERT INTO `dictionary` VALUES (116, 'yaowu_types', '药物类型', 10, '抗癌药物（包括化疗药物、靶向治疗药物等）', NULL, '', '2024-06-24 20:25:17');
INSERT INTO `dictionary` VALUES (117, 'jiashu_types', '家属身份', 1, '直系亲属', NULL, '', '2024-06-24 20:27:23');
INSERT INTO `dictionary` VALUES (118, 'jiashu_types', '家属身份', 2, '配偶', NULL, '', '2024-06-24 20:27:32');
INSERT INTO `dictionary` VALUES (119, 'jiashu_types', '家属身份', 3, '其他亲属', NULL, '', '2024-06-24 20:27:41');
INSERT INTO `dictionary` VALUES (120, 'jiashu_types', '家属身份', 4, '法定监护人', NULL, '', '2024-06-24 20:27:55');
INSERT INTO `dictionary` VALUES (121, 'jiashu_types', '家属身份', 5, '朋友', NULL, '', '2024-06-24 20:28:04');
INSERT INTO `dictionary` VALUES (122, 'jiashu_types', '家属身份', 6, '前照护人员', NULL, '', '2024-06-24 20:28:24');
INSERT INTO `dictionary` VALUES (123, 'jiashu_types', '家属身份', 7, '专业代理人', NULL, '', '2024-06-24 20:28:35');
INSERT INTO `dictionary` VALUES (124, 'jiashu_types', '家属身份', 8, '生活助理', NULL, '', '2024-06-24 20:28:45');
INSERT INTO `dictionary` VALUES (125, 'jiashu_types', '家属身份', 9, '医疗代理人', NULL, '', '2024-06-24 20:28:54');
INSERT INTO `dictionary` VALUES (126, 'jiashu_types', '家属身份', 10, '社工', NULL, '', '2024-06-24 20:29:03');
INSERT INTO `dictionary` VALUES (127, 'jiankang_types', '健康状态', 4, '重度疾病', NULL, '', '2024-06-26 19:55:11');
INSERT INTO `dictionary` VALUES (128, 'yanzheng_types', '严重程度', 3, '重度', NULL, '', '2024-06-27 11:20:32');
INSERT INTO `dictionary` VALUES (133, 'yinshixihao_types', '食物类型', 1, '主食（米饭、面条、馒头、面包）', NULL, '', '2024-06-29 19:45:20');
INSERT INTO `dictionary` VALUES (134, 'yinshixihao_types', '食物类型', 2, '肉类（鸡肉、牛肉、猪肉、羊肉）', NULL, '', '2024-06-29 19:45:32');
INSERT INTO `dictionary` VALUES (135, 'yinshixihao_types', '食物类型', 3, '海鲜（鱼、虾、蟹、贝类）', NULL, '', '2024-06-29 19:45:42');
INSERT INTO `dictionary` VALUES (136, 'yinshixihao_types', '食物类型', 4, '蔬菜（叶菜类、根茎类、瓜果类）', NULL, '', '2024-06-29 19:45:51');
INSERT INTO `dictionary` VALUES (137, 'yinshixihao_types', '食物类型', 5, '水果（苹果、香蕉、橙子、葡萄等）', NULL, '', '2024-06-29 19:45:59');
INSERT INTO `dictionary` VALUES (138, 'yinshixihao_types', '食物类型', 6, '豆制品（豆腐、豆浆、豆类制品）', NULL, '', '2024-06-29 19:46:14');
INSERT INTO `dictionary` VALUES (139, 'yinshixihao_types', '食物类型', 7, '奶制品（牛奶、酸奶、奶酪）', NULL, '', '2024-06-29 19:46:33');
INSERT INTO `dictionary` VALUES (140, 'yinshixihao_types', '食物类型', 8, '饮料（水、果汁、茶、咖啡）', NULL, '', '2024-06-29 19:46:55');
INSERT INTO `dictionary` VALUES (141, 'yinshixihao_types', '食物类型', 9, '零食（糖果、饼干、坚果）', NULL, '', '2024-06-29 19:47:03');
INSERT INTO `dictionary` VALUES (142, 'yinshixihao_types', '食物类型', 10, '特殊饮食(低盐、低糖、流质食品、全营养配方)', NULL, '', '2024-06-29 19:47:21');

-- ----------------------------
-- Table structure for fangke
-- ----------------------------
DROP TABLE IF EXISTS `fangke`;
CREATE TABLE `fangke`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键 ',
  `fangke_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '标题  Search111 ',
  `fangke_mingc` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '来访人名称',
  `fangke_phone` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '来访人联系方式',
  `fangke_types` int(11) NULL DEFAULT NULL COMMENT '来访目的 Search111',
  `fangke_time` timestamp(0) NULL DEFAULT NULL COMMENT '来访时间',
  `huilia_time` timestamp(0) NULL DEFAULT NULL COMMENT '离开时间',
  `yonghu_id` int(11) NULL DEFAULT NULL COMMENT '老人',
  `fangke_text` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `fangke_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '详情',
  `fangke_delete` int(11) NULL DEFAULT NULL COMMENT '逻辑删除',
  `create_time` timestamp(0) NULL DEFAULT NULL COMMENT '创建时间  show1 show2 photoShow homeMain',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '访客信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of fangke
-- ----------------------------
INSERT INTO `fangke` VALUES (1, '标题1', '来访人名称1', '17703786901', 1, '2023-02-16 15:19:21', '2023-02-16 15:19:21', 3, '备注1', '详情1', 1, '2023-02-16 15:19:21');
INSERT INTO `fangke` VALUES (2, '标题2', '来访人名称2', '17703786902', 2, '2023-02-16 15:19:21', '2023-02-16 15:19:21', 1, '备注2', '详情2', 2, '2023-02-16 15:19:21');
INSERT INTO `fangke` VALUES (3, '标题3', '来访人名称3', '17703786903', 1, '2023-02-16 15:19:21', '2023-02-16 15:19:21', 2, '备注3', '详情3', 2, '2023-02-16 15:19:21');
INSERT INTO `fangke` VALUES (4, '标题4', '来访人名称4', '17703786904', 2, '2023-02-16 15:19:21', '2023-02-16 15:19:21', 1, '备注4', '详情4', 2, '2023-02-16 15:19:21');
INSERT INTO `fangke` VALUES (5, '标题5', '来访人名称5', '17703786905', 1, '2023-02-16 15:19:21', '2023-02-16 15:19:21', 1, '备注5', '详情5', 2, '2023-02-16 15:19:21');

-- ----------------------------
-- Table structure for jiashu
-- ----------------------------
DROP TABLE IF EXISTS `jiashu`;
CREATE TABLE `jiashu`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键 ',
  `username` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '账号',
  `password` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '密码',
  `jiashu_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '家属名称  Search111 ',
  `jiashu_photo` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '家属照片',
  `sex_types` int(11) NULL DEFAULT NULL COMMENT '性别 Search111 ',
  `jiashu_phone` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  `jiashu_email` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `jiashu_types` int(11) NULL DEFAULT NULL COMMENT '身份',
  `jiashu_delete` int(11) NULL DEFAULT NULL COMMENT '逻辑删除',
  `create_time` timestamp(0) NULL DEFAULT NULL COMMENT '创建时间  show1 show2 photoShow',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '家属' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiashu
-- ----------------------------
INSERT INTO `jiashu` VALUES (1, '111111', '123456', '张成', 'upload/1720539965626.jpg', 1, '17703786901', '1883576873@qq.com', 1, 1, '2023-02-16 15:19:21');
INSERT INTO `jiashu` VALUES (2, '222222', '123456', '刘江', 'upload/1720538792153.jpg', 1, '17703786902', '223243546@qq.com', 1, 1, '2024-06-27 11:23:29');
INSERT INTO `jiashu` VALUES (3, '333333', '123456', '陈娜', 'upload/jiashu3.jpg', 2, '17703786903', '33468668684@qq.com', 1, 1, '2023-02-16 15:19:21');
INSERT INTO `jiashu` VALUES (4, '444444', '123456', '李奔', 'upload/1719967805151.jpg', 1, '14568965457', '34567657658@qq.com', 1, 1, '2024-06-25 10:24:55');
INSERT INTO `jiashu` VALUES (5, '555555', '123456', '王刚', 'upload/1720538809536.jpg', 1, '14567894537', '14545755436@qq.com', 1, 1, '2024-06-25 10:27:48');
INSERT INTO `jiashu` VALUES (6, '666666', '123456', '周鹏', 'upload/1720538824502.jpeg', 1, '15698776545', '1561456985@qq.com', 4, 1, '2024-06-25 10:33:30');

-- ----------------------------
-- Table structure for jiashuyijian
-- ----------------------------
DROP TABLE IF EXISTS `jiashuyijian`;
CREATE TABLE `jiashuyijian`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键 ',
  `jiashuyijian_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '标题  Search111 ',
  `jiashuyijian_types` int(11) NULL DEFAULT NULL COMMENT '类型 Search111-',
  `jiashu_id` int(11) NULL DEFAULT NULL COMMENT '家属',
  `jiashuyijian_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '详细信息',
  `jiashuyijian_delete` int(11) NULL DEFAULT NULL COMMENT '逻辑删除',
  `create_time` timestamp(0) NULL DEFAULT NULL COMMENT '创建时间  show1 show2 photoShow homeMain',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '家属意见' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiashuyijian
-- ----------------------------
INSERT INTO `jiashuyijian` VALUES (1, '123', 1, 1, '<p>1234</p>', 2, '2023-02-16 16:31:34');

-- ----------------------------
-- Table structure for meishi
-- ----------------------------
DROP TABLE IF EXISTS `meishi`;
CREATE TABLE `meishi`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键 ',
  `meishi_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '食物名称  Search111 ',
  `meishi_photo` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '食物照片',
  `meishi_types` int(11) NULL DEFAULT NULL COMMENT '食物类型 Search111',
  `meishi_new_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '价格',
  `meishi_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '食物介绍 ',
  `meishi_delete` int(11) NULL DEFAULT NULL COMMENT '逻辑删除',
  `create_time` timestamp(0) NULL DEFAULT NULL COMMENT '创建时间  show1 show2 photoShow homeMain',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '食物' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of meishi
-- ----------------------------
INSERT INTO `meishi` VALUES (1, '食物名称1', 'upload/meishi1.jpg', 1, 467.90, '食物介绍1', 1, '2023-02-16 15:19:21');
INSERT INTO `meishi` VALUES (2, '食物名称2', 'upload/meishi2.jpg', 1, 77.84, '食物介绍2', 1, '2023-02-16 15:19:21');
INSERT INTO `meishi` VALUES (3, '食物名称3', 'upload/meishi3.jpg', 1, 396.16, '食物介绍3', 1, '2023-02-16 15:19:21');
INSERT INTO `meishi` VALUES (4, '食物名称4', 'upload/meishi4.jpg', 2, 218.37, '食物介绍4', 1, '2023-02-16 15:19:21');
INSERT INTO `meishi` VALUES (5, '食物名称5', 'upload/meishi5.jpg', 2, 445.12, '食物介绍5', 1, '2023-02-16 15:19:21');

-- ----------------------------
-- Table structure for news
-- ----------------------------
DROP TABLE IF EXISTS `news`;
CREATE TABLE `news`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `news_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '公告信息标题  Search111 ',
  `news_types` int(11) NULL DEFAULT NULL COMMENT '公告类型  Search111 ',
  `news_photo` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '公告信息图片',
  `insert_time` timestamp(0) NULL DEFAULT NULL COMMENT '添加时间',
  `news_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '公告详情',
  `create_time` timestamp(0) NULL DEFAULT NULL COMMENT '创建时间 show1 show2 nameShow',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '公告信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of news
-- ----------------------------
INSERT INTO `news` VALUES (1, '关于调整冬季作息时间的通知', 1, 'upload/news1.jpg', '2023-02-16 15:19:21', '<h1>标题：关于调整冬季作息时间的通知</h1><h2>尊敬的各位长者及工作人员：</h2><h2>随着季节的更迭，为了更好地适应冬季气候特点，确保大家的健康与舒适，本养老院决定自即日起调整冬季作息时间。具体调整为：早餐时间提前至7:00-8:00，晚间熄灯时间调整为21:00。请各位长者根据新的作息时间合理安排个人活动，工作人员也将相应调整服务时间，确保各项服务不受影响。</h2>', '2023-02-16 15:19:21');
INSERT INTO `news` VALUES (2, '重阳节敬老活动预告', 2, 'upload/news2.jpg', '2023-02-16 15:19:21', '<h2>标题：重阳节敬老活动预告</h2><p><strong>亲爱的长者及家属们：</strong></p><p><strong>金秋送爽，又逢重阳佳节，为弘扬尊老爱老的传统美德，我养老院特于10月14日（星期四）举办“情暖重阳，孝满金年”主题活动。活动包括：书法绘画展示、养生讲座、传统戏曲欣赏及亲子互动游戏等。诚邀所有长者及其家属参与，共享天伦之乐。请有意参加者于10月12日前至前台报名。</strong></p>', '2023-02-16 15:19:21');
INSERT INTO `news` VALUES (3, '秋季养生小贴士', 3, 'upload/news3.jpg', '2023-02-16 15:19:21', '<h2>标题：秋季养生小贴士</h2><p><strong>尊敬的长者们：</strong></p><p><strong>秋风起，天气渐凉，正值换季之时，请注意保暖，以防感冒。建议每日适量增加步行，增强体质；饮食上宜多吃润肺食物，如梨、百合等，减少辛辣刺激性食品摄入。同时，保持室内空气流通，定期开窗通风，预防呼吸道疾病。祝您身体健康，安享金秋。</strong></p>', '2023-02-16 15:19:21');
INSERT INTO `news` VALUES (4, '关于加强冬季防火安全的通知', 4, 'upload/news4.jpg', '2023-02-16 15:19:21', '<h2>标题：关于加强冬季防火安全的通知</h2><p><strong>全体人员请注意：</strong></p><p><strong>冬季来临，气温下降，用电用火增多，火灾风险也随之增加。为确保养老院安全，现提醒各位严格遵守用电规定，不使用大功率电器，不在房间内私自接线。同时，严禁在房间内存放易燃物品。我们将组织消防演练，请大家积极参与，学习逃生技能，共同营造安全的生活环境。</strong></p>', '2023-02-16 15:19:21');
INSERT INTO `news` VALUES (5, '关于养老补贴政策调整的通知', 5, 'upload/news5.jpg', '2023-02-16 15:19:21', '<h2><strong>标题：关于养老补贴政策调整的通知</strong></h2><p><strong>各位长者及家属：</strong></p><p><strong>根据最新发布的养老补贴政策，自下月起，符合条件的长者将享受到更加完善的补贴福利，包括生活补助、医疗援助及个性化服务补贴的增加。具体条件及申请流程，请咨询前台或访问我们的官方网站获取详细信息。我们将协助每位长者完成相关手续，确保权益得到充分保障。</strong></p>', '2023-02-16 15:19:21');
INSERT INTO `news` VALUES (6, '关于养老院设施升级维护的通知', 6, 'upload/1719966031099.png', '2024-06-29 20:07:06', '<h2><strong>标题：关于养老院设施升级维护的通知</strong></h2><p><strong>尊敬的长者及家属：</strong></p><p><strong>为了提供更加安全、舒适的居住环境，本养老院将于下周一对电梯系统进行全面检修，预计维护时间为早8:00至下午17:00。期间电梯暂停使用，请各位长者尽量减少外出，或提前告知工作人员协助安排。给您带来的不便，我们深表歉意，并感谢您的理解与配合。</strong></p>', '2024-06-29 20:07:06');
INSERT INTO `news` VALUES (7, '家属开放日邀请函', 7, 'upload/1719966381191.png', '2024-06-29 20:07:50', '<h2><strong>标题：家属开放日邀请函</strong></h2><p><strong>亲爱的家属们：</strong></p><p><strong>为了增进家庭与养老院之间的沟通与了解，我们定于本月最后一个周日（28日）举办家属开放日活动。届时，您不仅可以深入了解长者的日常生活，还可以参与互动游戏，与长者共度欢乐时光。此外，我们设有专门的咨询环节，解答您的任何疑问。期待您的到来，共同构建温馨和谐的家庭氛围。</strong></p>', '2024-06-29 20:07:50');
INSERT INTO `news` VALUES (8, '关于新任护理部主任任命的通知', 8, 'upload/1719966397763.png', '2024-06-29 20:08:58', '<h2><strong>标题：关于新任护理部主任任命的通知</strong></h2><p><strong>全体员工及长者们：</strong></p><p><strong>经过综合考量与选拔，我们高兴地宣布，李雪梅女士将自即日起担任本养老院护理部主任一职。李主任拥有多年养老服务经验，专业能力强，富有爱心与责任感。我们相信，在她的带领下，护理团队将为长者提供更加优质、贴心的服务。请全体成员给予支持与配合，共同迎接更加美好的未来。</strong></p>', '2024-06-29 20:08:58');
INSERT INTO `news` VALUES (9, '《2024年度费用调整说明》', 9, 'upload/1719966411206.png', '2024-06-29 20:10:00', '<h2><strong>标题：2024年度费用调整说明</strong></h2><p><strong>尊敬的长者及家属：</strong></p><p><strong>鉴于运营成本的变动及服务质量的持续提升，经慎重考虑，本养老院将于2024年起对服务费用进行适度调整。具体调整方案及详细费用清单已上传至养老院官网及公告栏，请各位登录查询。我们承诺，所有调整均旨在优化服务品质，确保长者获得更佳的生活体验。如有疑问，欢迎随时咨询财务部门。感谢您对我们工作的理解与支持。</strong></p>', '2024-06-29 20:10:00');

-- ----------------------------
-- Table structure for qinshi
-- ----------------------------
DROP TABLE IF EXISTS `qinshi`;
CREATE TABLE `qinshi`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键 ',
  `qinshi_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '寝室位置  Search111 ',
  `qinshi_types` int(11) NULL DEFAULT NULL COMMENT '寝室类型 Search111',
  `status_types` int(11) NULL DEFAULT NULL COMMENT '寝室状态 Search111',
  `qinshi_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '寝室详情 ',
  `qinshi_delete` int(11) NULL DEFAULT NULL COMMENT '逻辑删除',
  `create_time` timestamp(0) NULL DEFAULT NULL COMMENT '创建时间  show1 show2 photoShow homeMain',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 38 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '寝室信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qinshi
-- ----------------------------
INSERT INTO `qinshi` VALUES (1, '103', 1, 1, '<p>寝室详情1</p>', 1, '2023-02-16 15:19:21');
INSERT INTO `qinshi` VALUES (2, '201', 2, 1, '<p>寝室详情2</p>', 1, '2023-02-16 15:19:21');
INSERT INTO `qinshi` VALUES (6, '101', 1, 1, '<p>101</p>', 1, '2024-06-26 20:04:32');
INSERT INTO `qinshi` VALUES (7, '102', 1, 1, '<p><strong>102</strong></p>', 1, '2024-06-26 20:05:20');
INSERT INTO `qinshi` VALUES (8, '204', 2, 1, '<p>204</p>', 1, '2024-06-27 09:48:09');
INSERT INTO `qinshi` VALUES (11, '104', 1, 1, '<p><strong>104</strong></p><p><br></p>', 1, '2024-06-29 19:15:30');
INSERT INTO `qinshi` VALUES (12, '105', 1, 1, '<p>105</p>', 1, '2024-06-29 19:15:56');
INSERT INTO `qinshi` VALUES (13, '106', 1, 1, '<p>106</p>', 1, '2024-06-29 19:16:09');
INSERT INTO `qinshi` VALUES (14, '107', 1, 1, '<p>107</p>', 1, '2024-06-29 19:16:21');
INSERT INTO `qinshi` VALUES (15, '108', 1, 1, '<p>108</p>', 1, '2024-06-29 19:16:33');
INSERT INTO `qinshi` VALUES (16, '109', 1, 1, '<p>109</p>', 1, '2024-06-29 19:16:44');
INSERT INTO `qinshi` VALUES (17, '110', 1, 1, '<p>110</p>', 1, '2024-06-29 19:17:02');
INSERT INTO `qinshi` VALUES (18, '202', 2, 1, '<p>202</p>', 1, '2024-06-29 19:17:38');
INSERT INTO `qinshi` VALUES (19, '203', 2, 1, '<p>203</p>', 1, '2024-06-29 19:17:48');
INSERT INTO `qinshi` VALUES (21, '205', 2, 1, '<p>205</p>', 1, '2024-06-29 19:19:19');
INSERT INTO `qinshi` VALUES (22, '206', 2, 1, '<p>206</p>', 1, '2024-06-29 19:23:39');
INSERT INTO `qinshi` VALUES (23, '207', 2, 1, '<p>207</p>', 1, '2024-06-29 19:23:52');
INSERT INTO `qinshi` VALUES (24, '208', 2, 1, '<p>208</p>', 1, '2024-06-29 19:24:05');
INSERT INTO `qinshi` VALUES (25, '209', 2, 1, '<p>209</p>', 1, '2024-06-29 19:24:17');
INSERT INTO `qinshi` VALUES (26, '210', 2, 1, '<p>210</p>', 1, '2024-06-29 19:24:29');
INSERT INTO `qinshi` VALUES (27, '111', 3, 1, '<p>111</p>', 1, '2024-06-29 19:24:56');
INSERT INTO `qinshi` VALUES (28, '112', 3, 1, '<p>112</p>', 1, '2024-06-29 19:25:56');
INSERT INTO `qinshi` VALUES (29, '113', 3, 1, '<p>113</p>', 1, '2024-06-29 19:26:06');
INSERT INTO `qinshi` VALUES (30, '114', 3, 1, '<p>114</p>', 1, '2024-06-29 19:26:17');
INSERT INTO `qinshi` VALUES (31, '115', 3, 1, '<p>115</p>', 1, '2024-06-29 19:26:26');
INSERT INTO `qinshi` VALUES (32, '116', 3, 1, '<p>116</p>', 1, '2024-06-29 19:26:59');
INSERT INTO `qinshi` VALUES (33, '117', 3, 1, '<p>117</p>', 1, '2024-06-29 19:27:21');
INSERT INTO `qinshi` VALUES (34, '118', 3, 1, '<p>118</p>', 1, '2024-06-29 19:27:31');
INSERT INTO `qinshi` VALUES (35, '119', 3, 1, '<p>119</p>', 1, '2024-06-29 19:27:44');
INSERT INTO `qinshi` VALUES (36, '120', 3, 2, '<p>120</p>', 1, '2024-06-29 19:27:53');
INSERT INTO `qinshi` VALUES (37, '508', 4, 1, '<p>890</p>', 1, '2024-06-30 15:09:36');

-- ----------------------------
-- Table structure for qinshifenpei
-- ----------------------------
DROP TABLE IF EXISTS `qinshifenpei`;
CREATE TABLE `qinshifenpei`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键 ',
  `yonghu_id` int(11) NULL DEFAULT NULL COMMENT '老人',
  `qinshi_id` int(11) NULL DEFAULT NULL COMMENT '寝室',
  `insert_time` timestamp(0) NULL DEFAULT NULL COMMENT '分配时间',
  `create_time` timestamp(0) NULL DEFAULT NULL COMMENT '创建时间  show1 show2 photoShow homeMain',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '寝室分配信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qinshifenpei
-- ----------------------------
INSERT INTO `qinshifenpei` VALUES (13, 3, 36, '2024-07-09 23:33:13', '2024-07-09 23:33:13');

-- ----------------------------
-- Table structure for shigu
-- ----------------------------
DROP TABLE IF EXISTS `shigu`;
CREATE TABLE `shigu`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键 ',
  `shigu_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '标题  Search111 ',
  `shigu_time` timestamp(0) NULL DEFAULT NULL COMMENT '事故时间',
  `shigu_address` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '地点',
  `shigu_types` int(11) NULL DEFAULT NULL COMMENT '事故类型 Search111',
  `yanzheng_types` int(11) NULL DEFAULT NULL COMMENT '严重程度 Search111',
  `yonghu_id` int(11) NULL DEFAULT NULL COMMENT '老人',
  `shigu_text` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `shigu_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '详情',
  `shigu_delete` int(11) NULL DEFAULT NULL COMMENT '逻辑删除',
  `create_time` timestamp(0) NULL DEFAULT NULL COMMENT '创建时间  show1 show2 photoShow homeMain',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '老人事故信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of shigu
-- ----------------------------
INSERT INTO `shigu` VALUES (1, '标题1', '2023-02-16 15:19:21', '地点1', 2, 1, 2, '备注1', '详情1', 2, '2023-02-16 15:19:21');
INSERT INTO `shigu` VALUES (2, '标题2', '2023-02-16 15:19:21', '地点2', 2, 2, 3, '备注2', '详情2', 1, '2023-02-16 15:19:21');
INSERT INTO `shigu` VALUES (3, '标题3', '2023-02-16 15:19:21', '地点3', 1, 2, 1, '备注3', '详情3', 2, '2023-02-16 15:19:21');
INSERT INTO `shigu` VALUES (4, '标题4', '2023-02-16 15:19:21', '地点4', 1, 1, 2, '备注4', '详情4', 2, '2023-02-16 15:19:21');
INSERT INTO `shigu` VALUES (5, '标题5', '2023-02-16 15:19:21', '地点5', 2, 2, 1, '备注5', '<p>阴雨天路滑导致跌倒。</p>', 2, '2023-02-16 15:19:21');

-- ----------------------------
-- Table structure for tijian
-- ----------------------------
DROP TABLE IF EXISTS `tijian`;
CREATE TABLE `tijian`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键 ',
  `tijian_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '标题  Search111 ',
  `tijian_types` int(11) NULL DEFAULT NULL COMMENT '体检项目 Search111',
  `tijian_file` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '体检文件',
  `tijian_new_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '体检价格',
  `tijian_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '体检项目介绍',
  `tijian_delete` int(11) NULL DEFAULT NULL COMMENT '逻辑删除',
  `create_time` timestamp(0) NULL DEFAULT NULL COMMENT '创建时间  show1 show2 photoShow homeMain',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '体检' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for token
-- ----------------------------
DROP TABLE IF EXISTS `token`;
CREATE TABLE `token`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户名',
  `tablename` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '表名',
  `role` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '角色',
  `token` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '新增时间',
  `expiratedtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '过期时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = 'token表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of token
-- ----------------------------
INSERT INTO `token` VALUES (1, 1, 'admin', 'users', '管理员', '97083609116498594595970039437393', '2023-02-16 14:31:43', '2024-07-10 00:54:59');
INSERT INTO `token` VALUES (6, 3, '111111', 'yonghu', '老人', '41517484604302509460001969878373', '2024-06-25 19:10:18', '2024-07-10 00:52:26');
INSERT INTO `token` VALUES (7, 5, '555555', 'yonghu', '老人', '9yj87n4lpn962dbtrzm2maxt3ovt5n60', '2024-06-25 19:39:05', '2024-06-25 20:39:06');
INSERT INTO `token` VALUES (8, 1, '111111', 'jiashu', '家属', '03153413252358807255485283796564', '2024-06-27 10:16:55', '2024-07-10 00:36:54');

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `role` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '管理员' COMMENT '角色',
  `addtime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '新增时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '管理员' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (1, 'admin', '123456', '管理员', '2024-06-08 00:00:00');
INSERT INTO `users` VALUES (2, 'admin2', '123456', '管理员', '2024-06-26 11:13:15');

-- ----------------------------
-- Table structure for waichu
-- ----------------------------
DROP TABLE IF EXISTS `waichu`;
CREATE TABLE `waichu`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键 ',
  `waichu_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '标题  Search111 ',
  `waichu_types` int(11) NULL DEFAULT NULL COMMENT '外出目的 Search111',
  `waichu_time` timestamp(0) NULL DEFAULT NULL COMMENT '外出时间',
  `huilia_time` timestamp(0) NULL DEFAULT NULL COMMENT '回来时间',
  `yonghu_id` int(11) NULL DEFAULT NULL COMMENT '老人',
  `waichu_text` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `waichu_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '详情',
  `waichu_delete` int(11) NULL DEFAULT NULL COMMENT '逻辑删除',
  `create_time` timestamp(0) NULL DEFAULT NULL COMMENT '创建时间  show1 show2 photoShow homeMain',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '老人外出信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of waichu
-- ----------------------------
INSERT INTO `waichu` VALUES (1, '外出跳广场舞', 1, '2024-06-24 19:33:31', '2024-06-24 22:33:36', 1, '备注5', '<p>外出跳广场舞</p>', 2, '2023-02-16 15:19:21');
INSERT INTO `waichu` VALUES (2, '购物', 1, '2024-07-03 10:38:11', '2024-07-03 11:38:18', 3, '放心', '<p>放心</p>', 1, '2024-07-03 10:39:27');

-- ----------------------------
-- Table structure for xuqiudai
-- ----------------------------
DROP TABLE IF EXISTS `xuqiudai`;
CREATE TABLE `xuqiudai`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键 ',
  `yaowu_id` int(11) NULL DEFAULT NULL COMMENT '药物',
  `yonghu_id` int(11) NULL DEFAULT NULL COMMENT '老人',
  `xuqiudai_kucun_number` int(11) NULL DEFAULT NULL COMMENT '需求数量',
  `xuqiudai_types` int(11) NULL DEFAULT NULL COMMENT '需求状态 Search111',
  `insert_time` timestamp(0) NULL DEFAULT NULL COMMENT '添加时间',
  `create_time` timestamp(0) NULL DEFAULT NULL COMMENT '创建时间  show1 show2 photoShow homeMain',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '需求袋' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xuqiudai
-- ----------------------------
INSERT INTO `xuqiudai` VALUES (1, 28, 3, 1, 1, '2024-07-09 23:43:54', '2024-07-09 23:43:54');

-- ----------------------------
-- Table structure for yaowu
-- ----------------------------
DROP TABLE IF EXISTS `yaowu`;
CREATE TABLE `yaowu`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键 ',
  `yaowu_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '药物名称  Search111 ',
  `yaowu_types` int(11) NULL DEFAULT NULL COMMENT '药物类型 Search111',
  `yaowu_kucun_number` int(11) NULL DEFAULT NULL COMMENT '药物数量',
  `yaowu_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '药物介绍 ',
  `yaowu_delete` int(11) NULL DEFAULT NULL COMMENT '逻辑删除',
  `create_time` timestamp(0) NULL DEFAULT NULL COMMENT '创建时间  show1 show2 photoShow homeMain',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 38 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '药物' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of yaowu
-- ----------------------------
INSERT INTO `yaowu` VALUES (1, '华法林', 1, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">一种口服抗凝药，用于预防血栓形成。</strong></p>', 1, '2023-02-16 15:19:21');
INSERT INTO `yaowu` VALUES (2, '阿司匹林', 1, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">低剂量的阿司匹林常用于预防心脏病和中风。</strong></p>', 1, '2023-02-16 15:19:21');
INSERT INTO `yaowu` VALUES (3, '氨氯地平', 1, 100, '<p><span style=\"color: rgb(67, 67, 107);\">通过放松血管壁来降低血压。</span></p>', 1, '2023-02-16 15:19:21');
INSERT INTO `yaowu` VALUES (4, '依那普利', 1, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">通过减少血管紧张素II的生成来降低血压。</strong></p>', 1, '2023-02-16 15:19:21');
INSERT INTO `yaowu` VALUES (5, '氢氯噻嗪', 1, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">通过增加尿液排泄来降低血压</strong></p>', 1, '2023-02-16 16:02:12');
INSERT INTO `yaowu` VALUES (6, '门冬胰岛素', 2, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">快速作用胰岛素，用于餐前注射，快速降低血糖。</strong></p>', 1, '2024-06-25 09:31:09');
INSERT INTO `yaowu` VALUES (7, '甘精胰岛素', 2, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">长效胰岛素，用于提供基础胰岛素水平。</strong></p>', 1, '2024-06-25 09:31:47');
INSERT INTO `yaowu` VALUES (8, '二甲双胍', 2, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">降低肝脏产生的葡萄糖量，并提高肌肉对胰岛素的敏感性。</strong></p>', 1, '2024-06-25 09:33:35');
INSERT INTO `yaowu` VALUES (9, '格列本脲', 2, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">刺激胰腺分泌更多的胰岛素。</strong></p>', 1, '2024-06-25 09:34:13');
INSERT INTO `yaowu` VALUES (10, '舍曲林', 3, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于治疗抑郁症</strong></p>', 1, '2024-06-25 09:36:42');
INSERT INTO `yaowu` VALUES (11, '阿米替林', 3, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">通过影响多种神经递质来改善情绪。</strong></p>', 1, '2024-06-25 09:37:27');
INSERT INTO `yaowu` VALUES (12, '阿普唑仑', 3, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于短期治疗焦虑症。</strong></p>', 1, '2024-06-25 09:38:02');
INSERT INTO `yaowu` VALUES (13, '布洛芬', 4, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于缓解轻到中度的疼痛和炎症。</strong></p>', 1, '2024-06-25 09:38:39');
INSERT INTO `yaowu` VALUES (14, '对乙酰氨基酚（扑热息痛）', 4, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于缓解轻到中度的疼痛和退烧。(非处方止痛药)</strong></p>', 1, '2024-06-25 09:39:42');
INSERT INTO `yaowu` VALUES (15, '可待因', 4, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于治疗中度到重度的疼痛。(阿片类药物)</strong></p>', 1, '2024-06-25 09:41:03');
INSERT INTO `yaowu` VALUES (16, '吗啡', 4, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于治疗严重的疼痛，通常在医生的监督下使用.</strong></p>', 1, '2024-06-25 09:42:53');
INSERT INTO `yaowu` VALUES (17, '奥美拉唑', 5, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">质子泵抑制剂（PPIs）,用于减少胃酸的产生，治疗胃溃疡和胃食管反流病。(胃酸抑制剂)</strong></p>', 1, '2024-06-25 09:44:08');
INSERT INTO `yaowu` VALUES (18, '雷尼替丁', 5, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于减少胃酸的产生。</strong></p>', 1, '2024-06-25 09:44:34');
INSERT INTO `yaowu` VALUES (19, '健胃消食片', 5, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">药物属于中成药，通常用于帮助消化和缓解消化不良的症状</strong></p>', 1, '2024-06-25 09:46:36');
INSERT INTO `yaowu` VALUES (20, '胃蛋白酶颗粒', 5, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">药物属于中成药，通常用于帮助消化和缓解消化不良的症状。</strong></p>', 1, '2024-06-25 09:49:06');
INSERT INTO `yaowu` VALUES (21, '布地奈德', 6, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">吸入性皮质类固醇，用于长期控制哮喘症状。</strong></p>', 1, '2024-06-25 09:50:00');
INSERT INTO `yaowu` VALUES (22, '福莫特罗', 6, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">长效β2受体激动剂，用于预防哮喘发作。</strong></p>', 1, '2024-06-25 09:50:47');
INSERT INTO `yaowu` VALUES (23, '铋福酸', 6, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于放松气道肌肉，改善呼吸。</strong></p>', 1, '2024-06-25 09:51:22');
INSERT INTO `yaowu` VALUES (24, '罗氟司特', 6, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于减少COPD急性加重的频率。</strong></p>', 1, '2024-06-25 09:51:56');
INSERT INTO `yaowu` VALUES (25, '维生素D和维生素B12', 7, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于补充饮食中可能缺乏的营养素。</strong></p>', 1, '2024-06-25 09:52:40');
INSERT INTO `yaowu` VALUES (26, '钙和镁', 7, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于维持骨骼健康和神经功能。</strong></p>', 1, '2024-06-25 09:53:16');
INSERT INTO `yaowu` VALUES (27, '麦麸和菊粉', 7, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于促进肠道健康和预防便秘。</strong></p>', 1, '2024-06-25 09:53:57');
INSERT INTO `yaowu` VALUES (28, '阿莫西林', 8, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于治疗细菌感染。</strong></p>', 1, '2024-06-27 09:46:11');
INSERT INTO `yaowu` VALUES (29, '阿奇霉素', 8, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于治疗细菌感染。</strong></p>', 1, '2024-06-25 09:55:50');
INSERT INTO `yaowu` VALUES (30, '左甲状腺素钠', 9, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于治疗甲状腺功能低下。</strong></p>', 1, '2024-06-25 09:58:01');
INSERT INTO `yaowu` VALUES (31, '雌二醇', 9, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于缓解更年期症状。</strong></p>', 1, '2024-06-25 09:59:01');
INSERT INTO `yaowu` VALUES (32, '环磷酰胺', 10, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">烷化剂，用于治疗多种癌症。</strong></p>', 1, '2024-06-25 09:59:46');
INSERT INTO `yaowu` VALUES (33, '甲氨蝶呤', 10, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">抗代谢药，用于治疗某些类型的癌症</strong></p>', 1, '2024-06-25 10:00:27');
INSERT INTO `yaowu` VALUES (34, '紫杉醇', 10, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">抗微管药物，</strong><strong>用于治疗乳腺癌和卵巢癌。</strong></p><p><br></p>', 1, '2024-06-25 10:01:15');
INSERT INTO `yaowu` VALUES (35, '伊马替尼', 10, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于治疗慢性髓性白血病。</strong></p>', 1, '2024-06-25 10:01:58');
INSERT INTO `yaowu` VALUES (36, '帕博利珠单抗', 10, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于治疗某些类型的癌症。</strong></p>', 1, '2024-06-25 10:02:31');
INSERT INTO `yaowu` VALUES (37, '奥拉帕尼', 10, 100, '<p><strong style=\"color: rgb(67, 67, 107);\">用于治疗BRCA基因突变相关的卵巢癌。</strong></p>', 1, '2024-06-25 10:02:57');

-- ----------------------------
-- Table structure for yinshixihao
-- ----------------------------
DROP TABLE IF EXISTS `yinshixihao`;
CREATE TABLE `yinshixihao`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键 ',
  `yinshixihao_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '食物名称  Search111 ',
  `yinshixihao_photo` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '食物照片',
  `yinshixihao_types` int(11) NULL DEFAULT NULL COMMENT '食物类型 Search111',
  `yonghu_id` int(11) NULL DEFAULT NULL COMMENT '老人',
  `yinshixihao_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '食物介绍 ',
  `yinshixihao_delete` int(11) NULL DEFAULT NULL COMMENT '逻辑删除',
  `create_time` timestamp(0) NULL DEFAULT NULL COMMENT '创建时间  show1 show2 photoShow homeMain',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '饮食喜好' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of yinshixihao
-- ----------------------------
INSERT INTO `yinshixihao` VALUES (1, '食物名称1', 'upload/meishi1.jpg', 2, 1, '食物介绍1', 2, '2023-02-16 15:19:21');
INSERT INTO `yinshixihao` VALUES (2, '食物名称2', 'upload/meishi2.jpg', 1, 1, '食物介绍2', 2, '2023-02-16 15:19:21');
INSERT INTO `yinshixihao` VALUES (3, '食物名称3', 'upload/meishi3.jpg', 2, 1, '食物介绍3', 2, '2023-02-16 15:19:21');
INSERT INTO `yinshixihao` VALUES (4, '食物名称4', 'upload/meishi4.jpg', 2, 3, '食物介绍4', 2, '2023-02-16 15:19:21');
INSERT INTO `yinshixihao` VALUES (5, '食物名称5', 'upload/meishi5.jpg', 1, 2, '食物介绍5', 2, '2023-02-16 15:19:21');
INSERT INTO `yinshixihao` VALUES (6, '豆腐', 'upload/1720540249597.jpg', 6, 3, '<p>豆腐.....</p>', 1, '2024-07-09 23:50:56');

-- ----------------------------
-- Table structure for yonghu
-- ----------------------------
DROP TABLE IF EXISTS `yonghu`;
CREATE TABLE `yonghu`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '账号',
  `password` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '密码',
  `yonghu_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '老人姓名 Search111 ',
  `yonghu_photo` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '头像',
  `sex_types` int(11) NULL DEFAULT NULL COMMENT '性别 Search111 ',
  `jiankang_types` int(11) NULL DEFAULT NULL COMMENT '健康状态 Search111 ',
  `yonghu_age` int(11) NULL DEFAULT NULL COMMENT '年龄',
  `yonghu_phone` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '紧急联系方式',
  `yonghu_address` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '住址',
  `baojing_types` int(11) NULL DEFAULT NULL COMMENT '健康报警 Search111 ',
  `jiashu_id` int(11) NULL DEFAULT NULL COMMENT '家属',
  `yonghu_delete` int(11) NULL DEFAULT 1 COMMENT '假删',
  `insert_time` timestamp(0) NULL DEFAULT NULL COMMENT '添加时间',
  `create_time` timestamp(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '老人' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of yonghu
-- ----------------------------
INSERT INTO `yonghu` VALUES (3, '111111', '123456', '张桂芬', 'upload/1720538678013.webp', 2, 3, 50, '17703786903', '北京市朝阳区新源南路20号', 7, 1, 1, '2023-02-16 15:19:21', '2023-02-16 15:19:21');
INSERT INTO `yonghu` VALUES (5, '555555', '123456', '王芳', 'upload/1720538696582.jpeg', 1, 2, 68, '13456778976', '成都市武侯区天府大道中段199号', 10, 5, 1, '2024-06-25 10:30:41', '2024-06-25 10:30:41');
INSERT INTO `yonghu` VALUES (6, '666666', '123456', '周建新', 'upload/1720538717106.jpeg', 1, 3, 76, '19823662589', '南京市玄武区中山东路188号', 9, 6, 1, '2024-06-25 10:35:02', '2024-06-25 10:35:02');
INSERT INTO `yonghu` VALUES (8, '333333', '123456', '陈大为', 'upload/1720538733237.jpeg', 1, 3, 72, '17703786901', '广州市天河区珠江新城华夏路666号', 7, 3, 1, '2024-06-29 19:09:41', '2024-06-29 19:09:41');
INSERT INTO `yonghu` VALUES (9, '444444', '123456', '李晓红', 'upload/1720538749820.webp', 2, 3, 76, '14457865456', '深圳市南山区科技中一路100号', 10, 4, 1, '2024-06-29 19:11:34', '2024-06-29 19:11:34');
INSERT INTO `yonghu` VALUES (10, '222222', '123456', '刘文彬', 'upload/1720538767421.jpeg', 1, 3, 75, '17703786902', '上海市浦东新区张江高科技园区晨晖路888号', 7, 2, 1, '2024-06-29 19:34:10', '2024-06-29 19:34:10');

SET FOREIGN_KEY_CHECKS = 1;
