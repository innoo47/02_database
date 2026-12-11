-- 스칼라 서브쿼리
SELECT a.order_code
     , a.order_time
     , a.total_order_price
     , (SELECT COUNT(*)
        FROM tbl_order_menu b
        WHERE b.order_code = a.order_code) AS menu_kinds
FROM tbl_order a
WHERE a.order_date = '2026-12-07'
ORDER BY a.order_code;

-- 인라인 뷰 inline view
SELECT order_date
     , SUM(total_order_price) AS sales
FROM tbl_order
GROUP BY order_date
ORDER BY order_date;

SELECT AVG(v.sales) AS avg_sales
FROM (SELECT order_date
           , SUM(total_order_price) AS sales
      FROM tbl_order
      GROUP BY order_date) v;   -- 가상 테이블(view)


