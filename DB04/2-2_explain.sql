EXPLAIN
SELECT COUNT(*) AS order_count
     , SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE order_date = '2025-03-01';

EXPLAIN ANALYZE
SELECT COUNT(*) AS order_count
     , SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE order_date = '2025-03-01';