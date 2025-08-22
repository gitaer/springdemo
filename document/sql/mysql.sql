CREATE TABLE comments (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          username VARCHAR(50) NOT NULL,
                          email VARCHAR(100) NOT NULL,
                          content TEXT NOT NULL,
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          avatar_color VARCHAR(7) DEFAULT '#6c757d'
)comment "评论区";

ALTER TABLE comments
ADD COLUMN user_id INT NULL;

ALTER TABLE comments
    ADD CONSTRAINT fk_tb_user
        FOREIGN KEY (user_id) REFERENCES tb_user(id);
/*增加外键*/

ALTER TABLE comments
    ADD INDEX idx_user_id (user_id);
/*外键创造索引*/

-- 插入5条示例评论
INSERT INTO comments (username, email, content, created_at, avatar_color)
VALUES
    ('张三', 'zhangsan@example.com', '这个产品设计得真棒！用户体验非常好。', '2023-10-01 09:15:00', '#ff6b6b'),
    ('李四', 'lisi@example.com', '我用了这个服务已经三个月了，非常稳定可靠，强烈推荐！', '2023-10-02 14:30:00', '#48dbfb'),
    ('王五', 'wangwu@example.com', '功能很全面，但界面设计可以再优化一下，有些按钮不太明显。', '2023-10-03 11:45:00', '#1dd1a1'),
    ('赵六', 'zhaoliu@example.com', '客服响应速度很快，解决了我的问题，给五星好评！', '2023-10-04 16:20:00', '#feca57'),
    ('钱七', 'qianqi@example.com', '价格合理，性价比高，比市场上同类产品好很多。', '2023-10-05 10:05:00', '#5f27cd'),
    ('孙八', 'sunba@example.com', '教程文档写得很清晰，新手也能快速上手使用。', '2023-10-06 13:40:00', '#ff9ff3'),
    ('周九', 'zhoujiu@example.com', 'API设计得很优雅，集成到我们系统只用了不到一天时间。', '2023-10-07 15:25:00', '#54a0ff'),
    ('吴十', 'wushi@example.com', '希望增加导出功能，这样方便我们做数据分析。', '2023-10-08 17:50:00', '#00d2d3');

-- 如果表已存在，修改 content 列类型
ALTER TABLE comments
    MODIFY content TEXT NOT NULL;