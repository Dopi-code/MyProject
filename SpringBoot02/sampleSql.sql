-- 1. 기존 테이블이 존재하면 삭제
DROP TABLE IF EXISTS coffee;

-- 2. Coffee 엔티티(@Entity) 구조에 맞춰 테이블 생성
CREATE TABLE coffee (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        coffee_name VARCHAR(50) NOT NULL UNIQUE,
                        count INT NOT NULL
);

-- 3. 모든 메뉴의 count를 10으로 초기 데이터 삽입
INSERT INTO coffee (coffee_name, count) VALUES
                                            ('Americano', 10),
                                            ('Cafe Latte', 10),
                                            ('Vanilla Latte', 10),
                                            ('Cappuccino', 10),
                                            ('Cafe Mocha', 10),
                                            ('Caramel Macchiato', 10),
                                            ('Espresso', 10),
                                            ('Cold Brew', 10),
                                            ('Flat White', 10),
                                            ('Einspanner', 10);