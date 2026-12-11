SELECT b.menu_code
     , c.menu_name
  FROM tbl_order a
  JOIN tbl_order_menu b ON a.order_code = b.order_code
  JOIN tbl_menu c ON b.menu_code = c.menu_code
 WHERE a.order_date = '2026-12-07'
 ORDER BY b.menu_code, a.order_code;

 SELECT b.menu_code FROM tbl_order a JOIN tbl_order_menu b USING (order_code)
 WHERE a.order_date = '2026-12-01'
UNION
SELECT b.menu_code FROM tbl_order a JOIN tbl_order_menu b USING (order_code)
 WHERE a.order_date = '2026-12-07'
 ORDER BY menu_code;

 SELECT b.menu_code FROM tbl_order a JOIN tbl_order_menu b USING (order_code)
 WHERE a.order_date = '2026-12-01'
UNION ALL
SELECT b.menu_code FROM tbl_order a JOIN tbl_order_menu b USING (order_code)
 WHERE a.order_date = '2026-12-07'
 ORDER BY menu_code;

 SELECT menu_code, menu_name FROM tbl_menu WHERE category_code = 8
UNION
SELECT menu_code FROM tbl_menu WHERE category_code = 9
 ORDER BY menu_code;

 SELECT DISTINCT b.menu_code
  FROM tbl_order a
  JOIN tbl_order_menu b USING (order_code)
 WHERE a.order_date = '2026-12-01'
   AND b.menu_code IN (SELECT y.menu_code
                         FROM tbl_order x
                         JOIN tbl_order_menu y USING (order_code)
                        WHERE x.order_date = '2026-12-07')
 ORDER BY b.menu_code;