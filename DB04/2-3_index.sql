SHOW INDEX FROM tbl_order_archive;

CREATE INDEX idx_archive_date ON tbl_order_archive (order_date);

EXPLAIN
SELECT COUNT(*) AS order_count
     , SUM(total_order_price) AS sales
FROM tbl_order_archive
WHERE order_date = '2025-03-01';

SELECT o.order_date
     , SUM(o.total_order_price) AS sales
     , (SELECT SUM(a.total_order_price)
        FROM tbl_order_archive a
        WHERE a.order_date = o.order_date - INTERVAL 1 YEAR) AS sales_1y
     , (SELECT SUM(a.total_order_price)
        FROM tbl_order_archive a
        WHERE a.order_date = o.order_date - INTERVAL 2 YEAR) AS sales_2y
FROM tbl_order o
GROUP BY o.order_date
ORDER BY o.order_date;