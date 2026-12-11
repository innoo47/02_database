SELECT order_code
     , menu_code
     , order_amount
FROM tbl_order_menu
WHERE order_code = 5
ORDER BY menu_code;

SELECT menu_code
     , menu_name
     , menu_price
FROM tbl_menu
WHERE menu_code IN (2, 9, 11, 19)
ORDER BY menu_code;

