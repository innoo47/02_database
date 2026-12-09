SELECT menu_code
     , menu_name
     , menu_price
FROM tbl_menu
WHERE category_code = 10
ORDER BY menu_price DESC, menu_code;

SELECT menu_code
     , menu_name
     , menu_price
FROM tbl_menu
WHERE category_code = 10
ORDER BY menu_price, menu_code;