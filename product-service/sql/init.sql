/*!50601 SET character_set_client = utf8mb4 */;
/*!50601 SET character_set_connection = utf8mb4 */;
/*!50601 SET character_set_results = utf8mb4 */;

-- product_db
CREATE DATABASE IF NOT EXISTS product_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE product_db;

CREATE TABLE IF NOT EXISTS t_category (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    parent_id BIGINT DEFAULT 0,
    sort_order INT DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS t_product (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    stock INT DEFAULT 0,
    image_url VARCHAR(500),
    category_id BIGINT,
    status TINYINT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0,
    INDEX idx_category (category_id),
    INDEX idx_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 初始化分类数据

INSERT INTO t_category (name, sort_order) VALUES ('电子产品', 1);
INSERT INTO t_category (name, sort_order) VALUES ('服装鞋帽', 2);
INSERT INTO t_category (name, sort_order) VALUES ('图书音像', 3);
INSERT INTO t_category (name, sort_order) VALUES ('食品饮料', 4);

-- ==================== 电子产品 (category_id=1) ====================
INSERT INTO t_product (name, description, price, stock, image_url, category_id, status) VALUES
('iPhone 15 Pro Max', 'A17 Pro 芯片，钛金属设计，4800万像素主摄，支持 USB-C 接口', 9999.00, 500, 'https://picsum.photos/seed/iphone15/400/400', 1, 1),
('iPad Air M2', '11英寸 Liquid Retina 显示屏，M2 芯片，支持 Apple Pencil Pro', 4799.00, 350, 'https://picsum.photos/seed/ipadair/400/400', 1, 1),
('MacBook Air M3', '13.6英寸，M3 芯片，8GB+256GB，轻薄便携', 8999.00, 280, 'https://picsum.photos/seed/macbook/400/400', 1, 1),
('Sony WH-1000XM5 降噪耳机', '行业领先降噪，30小时续航，佩戴舒适', 2299.00, 420, 'https://picsum.photos/seed/sonyxm5/400/400', 1, 1),
('AirPods Pro 2', '自适应降噪，通透模式，个性化空间音频', 1899.00, 600, 'https://picsum.photos/seed/airpods/400/400', 1, 1),
('小米手环 8 Pro', '1.74英寸AMOLED屏，14天续航，150+运动模式', 399.00, 800, 'https://picsum.photos/seed/miband8/400/400', 1, 1),
('华为 MateBook 14', '14英寸 2K 触控屏，酷睿 Ultra 5，办公旗舰', 5699.00, 320, 'https://picsum.photos/seed/matebook/400/400', 1, 1),
('Samsung Galaxy S24 Ultra', '骁龙 8 Gen 3，钛金属框架，AI 智能助手', 9699.00, 400, 'https://picsum.photos/seed/s24ultra/400/400', 1, 1);

-- ==================== 服装鞋帽 (category_id=2) ====================
INSERT INTO t_product (name, description, price, stock, image_url, category_id, status) VALUES
('Nike Air Max 270 运动鞋', 'React 泡棉中底，270度气垫，舒适缓震', 899.00, 650, 'https://picsum.photos/seed/nike270/400/400', 2, 1),
('Adidas Ultraboost 跑鞋', 'Boost 中底科技，Primeknit 编织鞋面，极致能量反馈', 1099.00, 550, 'https://picsum.photos/seed/ultraboost/400/400', 2, 1),
('优衣库 纯棉T恤', '100% 新疆长绒棉，亲肤透气，不易变形', 79.90, 1200, 'https://picsum.photos/seed/uniqlotee/400/400', 2, 1),
('Levi''s 501 经典牛仔裤', '直筒裁剪，原色丹宁，经典复古风格', 599.00, 380, 'https://picsum.photos/seed/levis501/400/400', 2, 1),
('The North Face 羽绒服', '700蓬松度鹅绒填充，防风防水面料，冬季保暖', 2499.00, 200, 'https://picsum.photos/seed/tnfjacket/400/400', 2, 1),
('New Balance 574 复古鞋', '经典元祖灰，ENCAP 缓震技术，百搭休闲', 769.00, 450, 'https://picsum.photos/seed/nb574/400/400', 2, 1),
('FILA 斐乐运动卫衣', '纯棉加绒，宽松版型，韩版潮流', 369.00, 520, 'https://picsum.photos/seed/filahoodie/400/400', 2, 1),
('Crocs 洞洞鞋经典款', 'Croslite 材质，轻便舒适，可搭配智必星', 299.00, 700, 'https://picsum.photos/seed/crocs/400/400', 2, 1);

-- ==================== 图书音像 (category_id=3) ====================
INSERT INTO t_product (name, description, price, stock, image_url, category_id, status) VALUES
('深入理解计算机系统（第3版）', 'CSAPP 经典教材，程序员必读之书', 139.00, 150, 'https://picsum.photos/seed/csapp/400/400', 3, 1),
('三体全集（全三册）', '刘慈欣科幻巨著，雨果奖获奖作品', 93.00, 300, 'https://picsum.photos/seed/santi/400/400', 3, 1),
('活着', '余华经典作品，关于苦难与生存的故事', 45.00, 500, 'https://picsum.photos/seed/huozhe/400/400', 3, 1),
('Java 核心技术 卷I（第12版）', 'Java 入门到精通权威指南', 149.00, 180, 'https://picsum.photos/seed/javacore/400/400', 3, 1),
('哈利波特 全套7册', 'J.K.罗琳 魔法世界经典，儿童文学巅峰', 298.00, 250, 'https://picsum.photos/seed/harrypotter/400/400', 3, 1),
('算法导论（第4版）', 'CLRS 算法圣经，计算机科学必读', 128.00, 120, 'https://picsum.photos/seed/clrs/400/400', 3, 1),
('小王子 精装版', '圣埃克苏佩里经典，儿童与成人的童话', 29.90, 400, 'https://picsum.photos/seed/littleprince/400/400', 3, 1),
('周杰伦 最新专辑CD', '华语乐坛天王全新创作，含精美写真集', 158.00, 200, 'https://picsum.photos/seed/jaycd/400/400', 3, 1);

-- ==================== 食品饮料 (category_id=4) ====================
INSERT INTO t_product (name, description, price, stock, image_url, category_id, status) VALUES
('三只松鼠 巨型坚果礼盒', '10种坚果组合，每日坚果，健康零食大礼包', 169.00, 600, 'https://picsum.photos/seed/3squirrel/400/400', 4, 1),
('伊利安慕希 希腊风味酸奶（12盒）', '进口菌种发酵，浓郁顺滑，早餐搭配首选', 69.90, 1000, 'https://picsum.photos/seed/ammoxi/400/400', 4, 1),
('星巴克 美式咖啡（24罐）', '星巴克门店同款，阿拉比卡咖啡豆，提神必备', 189.00, 450, 'https://picsum.photos/seed/starbucks/400/400', 4, 1),
('百草味 麻辣牛肉干 500g', '四川麻辣风味，精选牛后腿肉，追剧小零食', 49.90, 750, 'https://picsum.photos/seed/beefjerky/400/400', 4, 1),
('农夫山泉 天然饮用水（24瓶）', '长白山水源地，弱碱性天然水', 36.90, 2000, 'https://picsum.photos/seed/nongfu/400/400', 4, 1),
('良品铺子 进口零食大礼包', '30种进口零食混搭，节日送礼佳品', 259.00, 350, 'https://picsum.photos/seed/liangpin/400/400', 4, 1),
('蒙牛 特仑苏纯牛奶（16盒）', '3.6g优质乳蛋白，源自专属牧场', 79.90, 900, 'https://picsum.photos/seed/deluxe/400/400', 4, 1),
('瑞士莲 特醇黑巧克力 70%', 'Lindt 瑞士进口，丝滑细腻，可可含量70%', 89.00, 500, 'https://picsum.photos/seed/lindt/400/400', 4, 1);

-- Seata AT mode undo_log table（product_db 参与 order+product 全局事务，必须有 undo_log）
CREATE TABLE IF NOT EXISTS undo_log (
    id BIGINT NOT NULL AUTO_INCREMENT,
    branch_id BIGINT NOT NULL,
    xid VARCHAR(128) NOT NULL,
    context VARCHAR(128) NOT NULL,
    rollback_info LONGBLOB NOT NULL,
    log_status INT NOT NULL,
    log_created DATETIME NOT NULL,
    log_modified DATETIME NOT NULL,
    ext VARCHAR(128) DEFAULT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY ux_undo_log (xid, branch_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
