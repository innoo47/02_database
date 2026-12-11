SHOW INDEX FROM tbl_order_archive;

-- 인덱스 안걸림
EXPLAIN
SELECT SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE SUBSTRING(order_date, 1, 7) = '2025-03';

-- 함수를 씌우지 않고 범위로 쓰면 인덱스가 걸림
EXPLAIN
SELECT SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE order_date BETWEEN '2025-03-01' AND '2025-03-31';

SELECT SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE SUBSTRING(order_date, 1, 7) = '2025-03';

SELECT SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE order_date BETWEEN '2025-03-01' AND '2025-03-31';


EXPLAIN
SELECT SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE order_date = '2025-03-01'
   OR total_order_price = 50000;

DROP INDEX idx_archive_date_customer ON tbl_order_archive;