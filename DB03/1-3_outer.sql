-- LEFT JOIN
SELECT a.menu_code
     , a.menu_name
     , SUM(b.order_amount) AS total_amount
 FROM tbl_menu a
 LEFT JOIN tbl_order_menu b ON a.menu_code = b.menu_code
WHERE a.category_code = 10
GROUP BY a.menu_code, a.menu_name
ORDER BY a.menu_code;

-- COALESCE
SELECT a.menu_code
     , a.menu_name
     , COALESCE(SUM(b.order_amount), 0) AS total_amount
 FROM tbl_menu a
 LEFT JOIN tbl_order_menu b ON a.menu_code = b.menu_code
WHERE a.category_code = 10
GROUP BY a.menu_code, a.menu_name
ORDER BY a.menu_code;

--
SELECT a.menu_code
     , a.menu_name
     , a.orderable_status
 FROM tbl_menu a
 LEFT JOIN tbl_order_menu b ON a.menu_code = b.menu_code
WHERE b.menu_code IS NULL
ORDER BY a.menu_code;

-- RIGHT JOIN
SELECT b.menu_code
     , b.menu_name
     , COALESCE(SUM(a.order_amount), 0) AS total_amount
 FROM tbl_order_menu a
RIGHT JOIN tbl_menu b ON a.menu_code = b.menu_code
WHERE b.category_code = 10
GROUP BY b.menu_code, b.menu_name
ORDER BY b.menu_code;

SELECT a.category_code
     , a.category_name
     , COUNT(*) AS menu_count
 FROM tbl_category a
 LEFT JOIN tbl_menu b ON a.category_code = b.category_code
WHERE a.ref_category_code IS NOT NULL
  AND b.orderable_status = 'Y'
GROUP BY a.category_code, a.category_name
ORDER BY a.category_code;

SELECT a.category_code
     , a.category_name
     , COUNT(b.menu_code) AS menu_count
 FROM tbl_category a
 LEFT JOIN tbl_menu b ON a.category_code = b.category_code
  AND b.orderable_status = 'Y'
WHERE a.ref_category_code IS NOT NULL
GROUP BY a.category_code, a.category_name
ORDER BY a.category_code;