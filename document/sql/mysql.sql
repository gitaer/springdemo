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



