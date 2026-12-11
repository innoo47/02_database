-- JOIN(INNER JOIN)
SELECT a.order_code
     , b.menu_name
     , a.order_amount
     , b.menu_price
FROM tbl_order_menu a
         JOIN tbl_menu b ON a.menu_code = b.menu_code
WHERE a.order_code = 5
ORDER BY b.menu_code;

SELECT order_code
     , menu_code
     , menu_name
FROM tbl_order_menu a
         JOIN tbl_menu b ON a.menu_code = b.menu_code
WHERE a.order_code = 5
ORDER BY b.menu_code;

-- USING
SELECT a.order_code
     , menu_code
     , b.menu_name
 FROM tbl_order_menu a
 JOIN tbl_menu b USING (menu_code)
WHERE a.order_code = 5
ORDER BY menu_code;

SELECT b.menu_code
     , b.menu_name
     , SUM(a.order_amount) AS total_amount
FROM tbl_order_menu a
         JOIN tbl_menu b ON a.menu_code = b.menu_code
WHERE b.category_code = 10
GROUP BY b.menu_code, b.menu_name
ORDER BY b.menu_code;


