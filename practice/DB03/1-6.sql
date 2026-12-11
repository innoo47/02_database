USE menudb;

-- 1
SELECT *
FROM tbl_order_menu
JOIN tbl_menu;

SELECT a.order_code
     , b.menu_name
     , a.order_amount
     , b.menu_price
     , (a.order_amount * b.menu_price) AS item_price
FROM tbl_order_menu a
JOIN tbl_menu b ON a.menu_code = b.menu_code
WHERE a.order_code = 14
ORDER BY a.menu_code;

-- 2
SELECT *
FROM tbl_category;

SELECT *
FROM tbl_menu;

SELECT a.order_code
     , c.category_name
     , b.menu_name
     , a.order_amount
     , (a.order_amount * b.menu_price) AS item_price
FROM tbl_order_menu a
JOIN tbl_menu b ON a.menu_code = b.menu_code
JOIN tbl_category c ON b.category_code = c.category_code
WHERE a.order_code = 14
ORDER BY a.menu_code;

-- 3
SELECT a.order_code
     , IFNULL(e.customer_name, '비회원') AS customer_name
     , c.category_name
     , b.menu_name
     , a.order_amount * b.menu_price AS item_price
  FROM tbl_order_menu a
  JOIN tbl_menu b ON a.menu_code = b.menu_code
  JOIN tbl_category c ON b.category_code = c.category_code
  JOIN tbl_order d ON a.order_code = d.order_code
  LEFT JOIN tbl_customer e ON d.customer_code = e.customer_code
 WHERE a.order_code = 14
 ORDER BY b.menu_code;

 -- 4
 SELECT a.customer_code
     , a.customer_name
  FROM tbl_customer a
  LEFT JOIN tbl_order b ON a.customer_code = b.customer_code
 WHERE b.order_code IS NULL
 ORDER BY a.customer_code;