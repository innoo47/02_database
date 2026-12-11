CREATE INDEX idx_archive_date_customer ON tbl_order_archive (order_date, customer_code);

EXPLAIN
SELECT SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE order_date = '2025-03-01'
  AND customer_code = 3;

EXPLAIN
SELECT SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE order_date = '2025-03-01';

EXPLAIN
SELECT SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE customer_code = 3;