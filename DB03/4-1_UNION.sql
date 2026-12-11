SELECT b.menu_code
     , c.menu_name
FROM tbl_order a
         JOIN tbl_order_menu b ON a.order_code = b.order_code
         JOIN tbl_menu c ON b.menu_code = c.menu_code
WHERE a.order_date = '2026-12-07'
ORDER BY b.menu_code, a.order_code;

SELECT b.menu_code
  FROM tbl_order a
  JOIN tbl_order_menu b USING (order_code)
 WHERE a.order_date = '2026-12-01'
UNION
SELECT b.menu_code
  FROM tbl_order a
  JOIN tbl_order_menu b USING (order_code)
 WHERE a.order_date = '2026-12-07'
 ORDER BY menu_code;

SELECT b.menu_code
  FROM tbl_order a
  JOIN tbl_order_menu b USING (order_code)
 WHERE a.order_date = '2026-12-01'
UNION ALL
SELECT b.menu_code
  FROM tbl_order a
  JOIN tbl_order_menu b USING (order_code)
 WHERE a.order_date = '2026-12-07'
 ORDER BY menu_code;