-- menudb: 수업 예제 데이터베이스
-- 다시 실행하면 처음 상태로 돌아간다(앞 실습에서 바꾼 데이터, 만든 VIEW·테이블을 지우고 다시 만든다).
-- 보관 주문 테이블(tbl_order_archive)은 지우지 않는다. 보관 주문은 menudb_archive.sql이 만들고 다시 만든다.
-- 회원 12명, 주문 40건(2026-12-01 ~ 2026-12-07), 결제는 주문이 끝난 뒤 같은 날 들어온다.

CREATE DATABASE IF NOT EXISTS menudb;
USE menudb;

-- VIEW·테이블 삭제 (다른 테이블이 참조하는 테이블은 나중에 지운다)
DROP VIEW IF EXISTS v_order_detail;
DROP VIEW IF EXISTS v_customer_weekly;
DROP TABLE IF EXISTS kb_bank;
DROP TABLE IF EXISTS encore_bank;
DROP TABLE IF EXISTS tbl_payment_order CASCADE;
DROP TABLE IF EXISTS tbl_payment CASCADE;
DROP TABLE IF EXISTS tbl_order_menu CASCADE;
DROP TABLE IF EXISTS tbl_order CASCADE;
DROP TABLE IF EXISTS tbl_customer;
DROP TABLE IF EXISTS tbl_menu CASCADE;
DROP TABLE IF EXISTS tbl_category CASCADE;

-- 테이블 생성
-- category 테이블 생성
CREATE TABLE IF NOT EXISTS tbl_category
(
category_code INT AUTO_INCREMENT COMMENT '카테고리코드',
category_name VARCHAR(30) NOT NULL COMMENT '카테고리명',
ref_category_code INT COMMENT '상위카테고리코드',
CONSTRAINT pk_category_code PRIMARY KEY (category_code),
CONSTRAINT fk_ref_category_code FOREIGN KEY (ref_category_code) REFERENCES tbl_category (category_code)
) ENGINE=INNODB COMMENT '카테고리';

CREATE TABLE IF NOT EXISTS tbl_menu
(
menu_code INT AUTO_INCREMENT COMMENT '메뉴코드',
menu_name VARCHAR(30) NOT NULL COMMENT '메뉴명',
menu_price INT NOT NULL COMMENT '메뉴가격',
category_code INT NOT NULL COMMENT '카테고리코드',
orderable_status CHAR(1) NOT NULL COMMENT '주문가능상태',
CONSTRAINT pk_menu_code PRIMARY KEY (menu_code),
CONSTRAINT fk_category_code FOREIGN KEY (category_code) REFERENCES tbl_category (category_code)
) ENGINE=INNODB COMMENT '메뉴';

CREATE TABLE IF NOT EXISTS tbl_customer
(
customer_code INT AUTO_INCREMENT COMMENT '회원코드',
customer_name VARCHAR(30) NOT NULL COMMENT '회원명',
customer_grade VARCHAR(10) NOT NULL DEFAULT '일반' COMMENT '회원등급',
join_date DATE NOT NULL COMMENT '가입일',
CONSTRAINT pk_customer_code PRIMARY KEY (customer_code),
CONSTRAINT ck_customer_grade CHECK (customer_grade IN ('일반', 'VIP'))
) ENGINE=INNODB COMMENT '회원';

CREATE TABLE IF NOT EXISTS tbl_order
(
order_code INT AUTO_INCREMENT COMMENT '주문코드',
order_date DATE NOT NULL COMMENT '주문일자',
order_time TIME NOT NULL COMMENT '주문시간',
total_order_price INT NOT NULL COMMENT '총주문금액',
customer_code INT COMMENT '회원코드',
CONSTRAINT pk_order_code PRIMARY KEY (order_code),
CONSTRAINT fk_order_customer_code FOREIGN KEY (customer_code) REFERENCES tbl_customer (customer_code)
) ENGINE=INNODB COMMENT '주문';

CREATE TABLE IF NOT EXISTS tbl_order_menu
(
order_code INT NOT NULL COMMENT '주문코드',
menu_code INT NOT NULL COMMENT '메뉴코드',
order_amount INT NOT NULL COMMENT '주문수량',
CONSTRAINT pk_comp_order_menu_code PRIMARY KEY (order_code, menu_code),
CONSTRAINT fk_order_menu_order_code FOREIGN KEY (order_code) REFERENCES tbl_order (order_code),
CONSTRAINT fk_order_menu_menu_code FOREIGN KEY (menu_code) REFERENCES tbl_menu (menu_code)
) ENGINE=INNODB COMMENT '주문별메뉴';

CREATE TABLE IF NOT EXISTS tbl_payment
(
payment_code INT AUTO_INCREMENT COMMENT '결제코드',
payment_date DATE NOT NULL COMMENT '결제일',
payment_time TIME NOT NULL COMMENT '결제시간',
payment_price INT NOT NULL COMMENT '결제금액',
payment_type VARCHAR(6) NOT NULL COMMENT '결제구분',
CONSTRAINT pk_payment_code PRIMARY KEY (payment_code),
CONSTRAINT ck_payment_price CHECK (payment_price > 0),
CONSTRAINT ck_payment_type CHECK (payment_type IN ('카드', '현금'))
) ENGINE=INNODB COMMENT '결제';

CREATE TABLE IF NOT EXISTS tbl_payment_order
(
order_code INT NOT NULL COMMENT '주문코드',
payment_code INT NOT NULL COMMENT '결제코드',
CONSTRAINT pk_comp_payment_order_code PRIMARY KEY (payment_code, order_code),
CONSTRAINT fk_payment_order_order_code FOREIGN KEY (order_code) REFERENCES tbl_order (order_code),
CONSTRAINT fk_payment_order_payment_code FOREIGN KEY (payment_code) REFERENCES tbl_payment (payment_code)
) ENGINE=INNODB COMMENT '결제별주문';

-- 데이터 삽입
INSERT INTO tbl_category VALUES (null, '식사', null);
INSERT INTO tbl_category VALUES (null, '음료', null);
INSERT INTO tbl_category VALUES (null, '디저트', null);
INSERT INTO tbl_category VALUES (null, '한식', 1);
INSERT INTO tbl_category VALUES (null, '중식', 1);

INSERT INTO tbl_category VALUES (null, '일식', 1);
INSERT INTO tbl_category VALUES (null, '퓨전', 1);
INSERT INTO tbl_category VALUES (null, '커피', 2);
INSERT INTO tbl_category VALUES (null, '쥬스', 2);
INSERT INTO tbl_category VALUES (null, '기타', 2);

INSERT INTO tbl_category VALUES (null, '동양', 3);
INSERT INTO tbl_category VALUES (null, '서양', 3);

INSERT INTO tbl_menu VALUES (null, '열무김치라떼', 4500, 8, 'Y');
INSERT INTO tbl_menu VALUES (null, '우럭스무디', 5000, 10, 'Y');
INSERT INTO tbl_menu VALUES (null, '생갈치쉐이크', 6000, 10, 'Y');
INSERT INTO tbl_menu VALUES (null, '갈릭미역파르페', 7000, 10, 'Y');
INSERT INTO tbl_menu VALUES (null, '앙버터김치찜', 13000, 4, 'N');

INSERT INTO tbl_menu VALUES (null, '생마늘샐러드', 12000, 4, 'Y');
INSERT INTO tbl_menu VALUES (null, '민트미역국', 15000, 4, 'Y');
INSERT INTO tbl_menu VALUES (null, '한우딸기국밥', 20000, 4, 'Y');
INSERT INTO tbl_menu VALUES (null, '홍어마카롱', 9000, 12, 'Y');
INSERT INTO tbl_menu VALUES (null, '코다리마늘빵', 7000, 12, 'N');

INSERT INTO tbl_menu VALUES (null, '정어리빙수', 10000, 10, 'Y');
INSERT INTO tbl_menu VALUES (null, '날치알스크류바', 2000, 10, 'Y');
INSERT INTO tbl_menu VALUES (null, '직화구이젤라또', 8000, 12, 'Y');
INSERT INTO tbl_menu VALUES (null, '과메기커틀릿', 13000, 6, 'Y');
INSERT INTO tbl_menu VALUES (null, '죽방멸치튀김우동', 11000, 6, 'N');

INSERT INTO tbl_menu VALUES (null, '흑마늘아메리카노', 9000, 8, 'Y');
INSERT INTO tbl_menu VALUES (null, '아이스가리비관자육수', 6000, 10, 'Y');
INSERT INTO tbl_menu VALUES (null, '붕어빵초밥', 35000, 6, 'Y');
INSERT INTO tbl_menu VALUES (null, '까나리코코넛쥬스', 9000, 9, 'Y');
INSERT INTO tbl_menu VALUES (null, '마라깐쇼한라봉', 22000, 5, 'N');

INSERT INTO tbl_menu VALUES (null, '돌미나리백설기', 5000, 11, 'Y');

-- 회원
INSERT INTO tbl_customer (customer_name, customer_grade, join_date) VALUES ('홍길동', '일반', '2026-03-17');
INSERT INTO tbl_customer (customer_name, customer_grade, join_date) VALUES ('신사임당', '일반', '2026-06-10');
INSERT INTO tbl_customer (customer_name, customer_grade, join_date) VALUES ('강감찬', 'VIP', '2026-06-21');
INSERT INTO tbl_customer (customer_name, customer_grade, join_date) VALUES ('이순신', '일반', '2026-06-29');
INSERT INTO tbl_customer (customer_name, customer_grade, join_date) VALUES ('세종', '일반', '2026-07-02');

INSERT INTO tbl_customer (customer_name, customer_grade, join_date) VALUES ('장영실', 'VIP', '2026-07-13');
INSERT INTO tbl_customer (customer_name, customer_grade, join_date) VALUES ('허준', '일반', '2026-07-31');
INSERT INTO tbl_customer (customer_name, customer_grade, join_date) VALUES ('유관순', '일반', '2026-09-02');
INSERT INTO tbl_customer (customer_name, customer_grade, join_date) VALUES ('정약용', 'VIP', '2026-09-05');
INSERT INTO tbl_customer (customer_name, customer_grade, join_date) VALUES ('김유신', '일반', '2026-10-09');

INSERT INTO tbl_customer (customer_name, customer_grade, join_date) VALUES ('을지문덕', '일반', '2026-10-28');
INSERT INTO tbl_customer (customer_name, customer_grade, join_date) VALUES ('안중근', '일반', '2026-11-29');

-- 주문 (customer_code가 null이면 비회원 주문)
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-01', '10:44:25', 15000, 5);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-01', '10:50:02', 19000, 5);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-01', '15:53:57', 8000, 9);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-01', '20:15:25', 13000, 12);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-01', '20:27:38', 43000, 8);

INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-02', '11:00:49', 19000, 1);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-02', '11:37:56', 30000, 7);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-02', '15:42:09', 10500, 6);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-02', '17:31:09', 39000, 5);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-02', '17:40:27', 2000, 5);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-02', '17:57:28', 8000, 5);

INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-03', '13:33:06', 28000, 12);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-03', '14:25:06', 40000, null);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-03', '18:04:59', 60000, null);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-03', '18:09:25', 43000, 6);

INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-04', '10:25:11', 44000, 7);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-04', '14:23:51', 51000, 4);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-04', '14:55:47', 35000, 12);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-04', '16:37:20', 40000, 4);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-04', '17:55:46', 27000, 12);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-04', '18:11:05', 9000, 7);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-04', '19:47:08', 30000, 4);

INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-05', '10:35:50', 9000, null);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-05', '12:59:42', 8000, 1);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-05', '13:01:52', 9000, 10);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-05', '14:29:35', 10000, 4);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-05', '15:54:00', 25000, 7);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-05', '16:48:27', 16000, 7);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-05', '18:10:30', 27000, 6);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-05', '20:27:46', 21000, 8);

INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-06', '10:15:07', 30000, 8);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-06', '13:43:42', 53000, 3);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-06', '14:34:43', 24000, 1);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-06', '18:27:40', 16000, 8);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-06', '19:18:19', 35000, 5);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-06', '19:45:26', 16000, null);

INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-07', '12:56:15', 9000, 1);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-07', '15:38:27', 15000, 9);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-07', '16:26:06', 9000, 9);
INSERT INTO tbl_order (order_date, order_time, total_order_price, customer_code) VALUES ('2026-12-07', '20:52:17', 14000, null);

-- 주문별 메뉴
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (1, 16, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (1, 17, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (2, 1, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (2, 2, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (3, 13, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (4, 3, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (4, 12, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (4, 21, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (5, 2, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (5, 9, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (5, 11, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (5, 19, 1);

INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (6, 9, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (6, 11, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (7, 11, 3);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (8, 1, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (8, 3, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (9, 7, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (9, 9, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (10, 12, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (11, 13, 1);

INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (12, 9, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (12, 14, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (12, 17, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (13, 8, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (14, 2, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (14, 8, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (14, 12, 3);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (14, 16, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (15, 7, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (15, 11, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (15, 12, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (15, 17, 1);

INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (16, 9, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (16, 13, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (16, 16, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (17, 3, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (17, 11, 3);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (17, 19, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (18, 7, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (18, 13, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (18, 17, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (19, 7, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (19, 11, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (20, 2, 3);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (20, 3, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (21, 9, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (22, 3, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (22, 9, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (22, 17, 1);

INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (23, 19, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (24, 3, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (24, 12, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (25, 2, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (25, 12, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (26, 11, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (27, 14, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (27, 17, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (28, 3, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (28, 21, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (29, 3, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (29, 9, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (29, 17, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (30, 7, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (30, 17, 1);

INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (31, 3, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (31, 17, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (31, 19, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (32, 8, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (32, 14, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (33, 17, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (33, 19, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (34, 2, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (34, 3, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (35, 2, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (35, 3, 2);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (35, 9, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (35, 19, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (36, 13, 2);

INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (37, 19, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (38, 7, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (39, 16, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (40, 3, 1);
INSERT INTO tbl_order_menu (order_code, menu_code, order_amount) VALUES (40, 13, 1);

-- 결제
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-01', '10:51:23', 15000, '현금');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-01', '11:07:48', 19000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-01', '16:15:33', 8000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-01', '20:38:04', 13000, '현금');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-01', '21:03:35', 43000, '카드');

INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-02', '11:44:35', 30000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-02', '16:11:29', 10500, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-02', '17:51:45', 2000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-02', '17:51:47', 39000, '현금');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-02', '18:27:55', 8000, '카드');

INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-03', '13:46:10', 28000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-03', '14:48:04', 40000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-03', '18:38:07', 60000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-03', '18:41:27', 43000, '카드');

INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-04', '10:43:24', 44000, '현금');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-04', '14:29:20', 26000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-04', '14:30:00', 25000, '현금');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-04', '15:24:34', 35000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-04', '17:16:20', 40000, '현금');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-04', '18:33:49', 9000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-04', '20:14:53', 30000, '카드');

INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-05', '11:02:05', 9000, '현금');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-05', '13:15:35', 8000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-05', '13:33:03', 9000, '현금');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-05', '15:04:23', 10000, '현금');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-05', '16:13:34', 25000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-05', '16:55:27', 16000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-05', '18:35:42', 27000, '현금');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-05', '20:52:49', 21000, '현금');

INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-06', '14:09:52', 83000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-06', '14:55:53', 24000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-06', '19:24:28', 35000, '카드');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-06', '19:53:08', 16000, '카드');

INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-07', '13:12:37', 9000, '현금');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-07', '15:56:31', 15000, '현금');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-07', '16:45:40', 9000, '현금');
INSERT INTO tbl_payment (payment_date, payment_time, payment_price, payment_type) VALUES ('2026-12-07', '21:28:58', 14000, '카드');

-- 결제별 주문 (결제 하나가 주문 둘을 덮거나, 주문 하나를 결제 둘로 나눈 경우가 있다)
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (1, 1);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (2, 2);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (3, 3);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (4, 4);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (5, 5);

INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (7, 6);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (8, 7);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (10, 8);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (9, 9);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (11, 10);

INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (12, 11);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (13, 12);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (14, 13);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (15, 14);

INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (16, 15);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (17, 16);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (17, 17);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (18, 18);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (19, 19);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (21, 20);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (22, 21);

INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (23, 22);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (24, 23);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (25, 24);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (26, 25);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (27, 26);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (28, 27);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (29, 28);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (30, 29);

INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (31, 30);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (32, 30);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (33, 31);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (35, 32);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (36, 33);

INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (37, 34);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (38, 35);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (39, 36);
INSERT INTO tbl_payment_order (order_code, payment_code) VALUES (40, 37);

COMMIT;
