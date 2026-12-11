-- 585ms
SELECT customer_code
     , COUNT(*) AS order_count
FROM tbl_order_archive
GROUP BY customer_code
ORDER BY customer_code;

-- 869ms (ALL)
EXPLAIN
SELECT customer_code
     , SUM(total_order_price) AS sales
FROM tbl_order_archive
GROUP BY customer_code
ORDER BY customer_code;

CREATE INDEX idx_archive_customer ON tbl_order_archive (customer_code);

-- 5s
SELECT customer_code
     , SUM(total_order_price) AS sales
FROM tbl_order_archive
GROUP BY customer_code
ORDER BY customer_code;
-- >> 인덱스 작업을 했는데 더 늘어남
-- 인덱스 순서대로 100만 행을 읽으면서,
-- 행마다 기본 키로 테이블에서 해당 행을 다시 찾아
-- total_order_price를 읽었기 때문이다(2-4).

-- 38ms
EXPLAIN
SELECT COUNT(*) AS order_count
FROM tbl_order_archive
WHERE customer_code = 3;

-- 435ms
EXPLAIN
SELECT SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE customer_code = 3;


DROP INDEX idx_archive_customer ON tbl_order_archive;

