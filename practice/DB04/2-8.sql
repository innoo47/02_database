USE menudb;

SHOW INDEX FROM tbl_order_archive;

-- 1
SELECT *
FROM tbl_order_archive;

EXPLAIN
SELECT COUNT(*) AS order_count
     , SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE order_date = '2025-12-24';

EXPLAIN ANALYZE
SELECT COUNT(*) AS order_count
     , SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE order_date = '2025-12-24';

-- 2
CREATE INDEX idx_archive_date ON tbl_order_archive (order_date);

SHOW INDEX FROM tbl_order_archive;

-- 3
EXPLAIN
SELECT COUNT(*) AS order_count
     , SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE order_date = '2025-12-24';

EXPLAIN ANALYZE
SELECT COUNT(*) AS order_count
     , SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE order_date = '2025-12-24';

-- 4
EXPLAIN
SELECT COUNT(*) AS order_count
     , SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE DATE_FORMAT(order_date, '%Y-%m-%d') = '2025-12-24';

-- 5
DROP INDEX idx_archive_date ON tbl_order_archive;

SHOW INDEX FROM tbl_order_archive;
