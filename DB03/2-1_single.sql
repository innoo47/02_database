SELECT AVG(menu_price) AS avg_price
FROM tbl_menu;

SELECT menu_code
     , menu_name
     , menu_price
FROM tbl_menu
WHERE menu_price > 10880.9524
ORDER BY menu_code;

SELECT menu_code
     , menu_name
     , menu_price
FROM tbl_menu
WHERE menu_price > (SELECT AVG(menu_price) AS avg_price FROM tbl_menu)
ORDER BY menu_code;

SELECT menu_code
     , menu_name
     , menu_price
FROM tbl_menu
WHERE menu_price = (SELECT MAX(menu_price)
                    FROM tbl_menu);

SELECT menu_code
     , menu_name
     , menu_price
FROM tbl_menu
WHERE menu_price = (SELECT menu_price
                    FROM tbl_menu
                    WHERE category_code = 4)
ORDER BY menu_code;
