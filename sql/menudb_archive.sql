-- menudb 보관 주문: 인덱스 실습용 2024-01-01 ~ 2025-12-31 주문 1,000,000행
-- menudb.sql을 먼저 실행한다. 이 스크립트를 다시 실행하면 보관 테이블을 처음 상태로 다시 만든다.
-- menudb.sql을 다시 실행해도 보관 테이블은 그대로 남는다(다른 테이블을 참조하지 않는다).
-- 행이 많아 실행에 시간이 걸린다. 끝날 때까지 기다린다.

USE menudb;

DROP TABLE IF EXISTS tbl_order_archive;
DROP TABLE IF EXISTS tbl_digit;

CREATE TABLE tbl_order_archive
(
archive_code INT COMMENT '보관주문코드',
customer_code INT NOT NULL COMMENT '회원코드',
order_date DATE NOT NULL COMMENT '주문일자',
total_order_price INT NOT NULL COMMENT '총주문금액',
order_memo VARCHAR(200) NOT NULL COMMENT '주문메모',
CONSTRAINT pk_archive_code PRIMARY KEY (archive_code)
) ENGINE=INNODB COMMENT '보관주문';

-- 0~9 숫자 테이블을 여섯 번 이어 붙여(CROSS JOIN) 1~1000000 번호를 만든다
CREATE TABLE tbl_digit (d INT PRIMARY KEY);
INSERT INTO tbl_digit VALUES (0), (1), (2), (3), (4), (5), (6), (7), (8), (9);

INSERT INTO tbl_order_archive
SELECT n
     , MOD(n * 7, 12) + 1
     , DATE_ADD('2024-01-01', INTERVAL MOD(n * 389, 731) DAY)
     , 4000 + MOD(n * 7919, 77) * 1000
     -- 메모는 150자: 요청 문구 뒤를 ' .'로 채운다(행을 키워 인덱스 없는 조회가 읽는 양을 늘린다)
     , RPAD(CONCAT('보관 주문 ', n, ' 요청: ', ELT(MOD(n * 13, 6) + 1
                 , '포장해 주세요.'
                 , '수저는 빼 주세요.'
                 , '문 앞에 두고 연락 주세요.'
                 , '맵지 않게 해 주세요.'
                 , '소스는 따로 담아 주세요.'
                 , '요청 사항 없음.'))
          , 150, ' .')
  FROM (SELECT a.d + b.d * 10 + c.d * 100 + e.d * 1000 + f.d * 10000 + g.d * 100000 + 1 AS n
          FROM tbl_digit a
         CROSS JOIN tbl_digit b
         CROSS JOIN tbl_digit c
         CROSS JOIN tbl_digit e
         CROSS JOIN tbl_digit f
         CROSS JOIN tbl_digit g) v
 -- 번호 순서로 넣어야 테이블이 촘촘하게 저장된다(순서 없이 넣으면 크기가 두 배 가까이 된다)
 ORDER BY n;

DROP TABLE tbl_digit;

COMMIT;
