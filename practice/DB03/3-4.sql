USE menudb;

-- 1
SELECT *
FROM tbl_order_menu;

SELECT *
FROM tbl_menu;

SELECT a.menu_code
     , a.menu_name
     , SUM(b.order_amount) AS total_amount
FROM tbl_menu a
JOIN tbl_order_menu b ON a.menu_code = b.menu_code
GROUP BY menu_code
ORDER BY menu_code;

-- 2
SELECT AVG(v.total_amount) AS avg_amount
  FROM (SELECT a.menu_code
             , a.menu_name
             , SUM(b.order_amount) AS total_amount
          FROM tbl_menu a
          JOIN tbl_order_menu b ON a.menu_code = b.menu_code
         GROUP BY menu_code
         ORDER BY menu_code) v;

-- 3
SELECT
  FROM (SELECT a.menu_code
             , a.menu_name
             , SUM(b.order_amount) AS total_amount
          FROM tbl_menu a
          JOIN tbl_order_menu b ON a.menu_code = b.menu_code
         GROUP BY menu_code
         ORDER BY menu_code) v;
