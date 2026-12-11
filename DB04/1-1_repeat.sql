SELECT a.menu_code
     , a.menu_name
     , a.category_code
     , COALESCE(SUM(b.order_amount), 0) AS total_amount
     , COALESCE(SUM(b.order_amount), 0) * a.menu_price AS sales
  FROM tbl_menu a
  LEFT JOIN tbl_order_menu b ON a.menu_code = b.menu_code
 WHERE a.category_code = 10
 GROUP BY a.menu_code, a.menu_name, a.category_code, a.menu_price
 ORDER BY a.menu_code;

SELECT a.menu_code
     , a.menu_name
     , a.category_code
     , COALESCE(SUM(b.order_amount), 0) AS total_amount
     , COALESCE(SUM(b.order_amount), 0) * a.menu_price AS sales
FROM tbl_menu a
         LEFT JOIN tbl_order_menu b ON a.menu_code = b.menu_code
WHERE a.orderable_status = 'Y'
GROUP BY a.menu_code, a.menu_name, a.category_code, a.menu_price
HAVING total_amount = 0
ORDER BY a.menu_code;

