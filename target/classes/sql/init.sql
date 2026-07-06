-- ============================================================
-- 东软颐养中心管理系统 - 数据库初始化脚本
-- ============================================================
CREATE DATABASE IF NOT EXISTS elderly_care
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE elderly_care;

-- 1. 系统用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    username    VARCHAR(50)  NOT NULL UNIQUE COMMENT '登录账号',
    password    VARCHAR(100) NOT NULL COMMENT '登录密码',
    name        VARCHAR(50)  NOT NULL COMMENT '显示姓名',
    role        VARCHAR(20)  NOT NULL DEFAULT '健康管家' COMMENT '角色',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户';

-- 2. 客户（老人）信息表
CREATE TABLE IF NOT EXISTS customer (
    id                BIGINT       AUTO_INCREMENT PRIMARY KEY,
    name              VARCHAR(50)  NOT NULL COMMENT '姓名',
    age               INT                   DEFAULT NULL COMMENT '年龄',
    gender            VARCHAR(10)           DEFAULT NULL COMMENT '性别：男/女',
    id_card           VARCHAR(20)           DEFAULT NULL COMMENT '身份证号',
    birth_date        DATE                  DEFAULT NULL COMMENT '出生日期',
    admission_date    DATE                  DEFAULT NULL COMMENT '入院日期',
    room              VARCHAR(20)           DEFAULT NULL COMMENT '房间号',
    bed               VARCHAR(20)           DEFAULT NULL COMMENT '床号',
    level             VARCHAR(20)  NOT NULL DEFAULT '二级护理' COMMENT '护理级别',
    status            VARCHAR(20)  NOT NULL DEFAULT '入住' COMMENT '状态：入住/外出/退住',
    bed_state         VARCHAR(20)           DEFAULT NULL COMMENT '床位占用状态',
    contact           VARCHAR(30)           DEFAULT NULL COMMENT '家属联系方式',
    diet              VARCHAR(100)          DEFAULT NULL COMMENT '饮食要求',
    diet_type_id    BIGINT                DEFAULT NULL COMMENT '膳食分类ID',
    health_status     VARCHAR(30)           DEFAULT '良好' COMMENT '健康状态：良好/一般/慢性病/需监护/病危',
    medical_history   TEXT                  DEFAULT NULL COMMENT '既往病史',
    allergies         VARCHAR(200)          DEFAULT NULL COMMENT '过敏史',
    emergency_contact VARCHAR(50)           DEFAULT NULL COMMENT '紧急联系人',
    emergency_phone   VARCHAR(30)           DEFAULT NULL COMMENT '紧急联系电话',
    notes             TEXT                  DEFAULT NULL COMMENT '备注',
    create_time       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户信息';

-- 3. 床位表
CREATE TABLE IF NOT EXISTS bed (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    room        VARCHAR(20)  NOT NULL COMMENT '房间号',
    bed_num     VARCHAR(20)  NOT NULL COMMENT '床号',
    status      VARCHAR(20)  NOT NULL DEFAULT '空闲' COMMENT '状态：空闲/占用',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_room_bed (room, bed_num)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='床位';

-- 4. 护理记录表
CREATE TABLE IF NOT EXISTS nursing_record (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    customer_id BIGINT       NOT NULL COMMENT '客户ID',
    content     TEXT                  DEFAULT NULL COMMENT '护理内容',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    operator    VARCHAR(50)           DEFAULT NULL COMMENT '操作人',
    KEY idx_customer (customer_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='护理记录';

-- 5. 操作日志表
CREATE TABLE IF NOT EXISTS operation_log (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    customer_id BIGINT                DEFAULT NULL COMMENT '关联客户ID',
    log_text    TEXT                  DEFAULT NULL COMMENT '日志内容',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    operator    VARCHAR(50)           DEFAULT NULL COMMENT '操作人',
    KEY idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志';

-- 6. 膳食分类表
CREATE TABLE IF NOT EXISTS diet_type (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(50)  NOT NULL COMMENT '分类名称',
    description VARCHAR(200) DEFAULT NULL COMMENT '描述',
    suitable_for VARCHAR(200) DEFAULT NULL COMMENT '适用人群',
    sort_order  INT          DEFAULT 0 COMMENT '排序',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='膳食分类';


-- 为已有数据库添加新字段（如果不存在）
ALTER TABLE customer ADD COLUMN IF NOT EXISTS gender VARCHAR(10) DEFAULT NULL COMMENT '性别：男/女' AFTER age;
ALTER TABLE customer ADD COLUMN IF NOT EXISTS id_card VARCHAR(20) DEFAULT NULL COMMENT '身份证号' AFTER gender;
ALTER TABLE customer ADD COLUMN IF NOT EXISTS birth_date DATE DEFAULT NULL COMMENT '出生日期' AFTER id_card;
ALTER TABLE customer ADD COLUMN IF NOT EXISTS admission_date DATE DEFAULT NULL COMMENT '入院日期' AFTER birth_date;
ALTER TABLE customer ADD COLUMN IF NOT EXISTS health_status VARCHAR(30) DEFAULT '良好' COMMENT '健康状态：良好/一般/慢性病/需监护/病危' AFTER diet;
ALTER TABLE customer ADD COLUMN IF NOT EXISTS diet_type_id BIGINT DEFAULT NULL COMMENT '膳食分类ID' AFTER diet;
ALTER TABLE customer ADD COLUMN IF NOT EXISTS health_status VARCHAR(30) DEFAULT '良好' COMMENT '健康状态：良好/一般/慢性病/需监护/病危' AFTER diet_type_id;
ALTER TABLE customer ADD COLUMN IF NOT EXISTS medical_history TEXT DEFAULT NULL COMMENT '既往病史' AFTER health_status;
ALTER TABLE customer ADD COLUMN IF NOT EXISTS allergies VARCHAR(200) DEFAULT NULL COMMENT '过敏史' AFTER medical_history;
ALTER TABLE customer ADD COLUMN IF NOT EXISTS emergency_contact VARCHAR(50) DEFAULT NULL COMMENT '紧急联系人' AFTER allergies;
ALTER TABLE customer ADD COLUMN IF NOT EXISTS emergency_phone VARCHAR(30) DEFAULT NULL COMMENT '紧急联系电话' AFTER emergency_contact;
ALTER TABLE customer ADD COLUMN IF NOT EXISTS notes TEXT DEFAULT NULL COMMENT '备注' AFTER emergency_phone;

-- ============================================================
-- 初始数据
-- ============================================================
INSERT INTO sys_user (username, password, name, role) VALUES
('admin', '123456', '系统管理员', '管理员'),
('zhang', '123456', '张护士', '健康管家'),
('li', '123456', '李护工', '护工');

INSERT INTO bed (room, bed_num, status) VALUES
('101', '01', '空闲'), ('101', '02', '空闲'),
('102', '01', '空闲'), ('102', '02', '空闲'),
('103', '01', '空闲'), ('103', '02', '空闲'),
('104', '01', '空闲'), ('104', '02', '空闲'),
('105', '01', '空闲'), ('105', '02', '空闲'),
('201', '01', '空闲'), ('201', '02', '空闲'),
('202', '01', '空闲'), ('202', '02', '空闲'),
('203', '01', '空闲'), ('203', '02', '空闲'),
('204', '01', '空闲'), ('204', '02', '空闲'),
('205', '01', '空闲'), ('205', '02', '空闲');
INSERT INTO diet_type (name, description, suitable_for, sort_order) VALUES
('普通饮食', '正常饮食，均衡营养', '无特殊需求的老人', 1),
('软食', '软烂易咀嚼的食物', '咀嚼功能较差的老人', 2),
('半流质', '粥、糊状食物', '吞咽功能轻度障碍', 3),
('流质', '液状食物', '吞咽困难或术后恢复', 4),
('低盐饮食', '控制钠盐摄入，每日食盐不超过3g', '高血压患者', 5),
('糖尿病饮食', '控制糖分和碳水化合物摄入', '糖尿病患者', 6),
('低脂饮食', '减少脂肪摄入', '高血脂、肥胖患者', 7),
('高蛋白饮食', '增加蛋白质摄入', '营养不良、康复期患者', 8);

INSERT INTO customer (name, age, gender, id_card, birth_date, admission_date, room, bed, level, status, bed_state, contact, diet, diet_type_id, health_status, medical_history, allergies, emergency_contact, emergency_phone) VALUES
('张三', 80, '男', '110101194501011234', '1945-01-01', '2024-06-15', '301', '01', '一级护理', '入住', '已占', '13800138000', '软烂饭食', 2, '慢性病', '高血压、糖尿病', '无', '张小明', '13900138001'),
('李四', 76, '女', '110101194801021235', '1948-02-01', '2024-07-20', '205', '02', '二级护理', '入住', '已占', '13900139000', '低盐饮食', 5, '良好', '无', '青霉素过敏', '李大勇', '13800139001');

UPDATE bed SET status = '占用' WHERE (room, bed_num) IN (('301','01'), ('205','02'));

INSERT INTO nursing_record (customer_id, content, operator) VALUES
(1, '每日测血压，正常', '张护士'),
(2, '协助翻身，皮肤完好', '李护工');

INSERT INTO operation_log (customer_id, log_text, operator) VALUES
(1, '张三办理入住手续，分配房间301-01', '系统管理员'),
(2, '李四办理入住手续，分配房间205-02', '系统管理员');
