SELECT menu_name
     , category_code
     , menu_price
     , MAX(menu_price) OVER () AS 전체최고가
FROM tbl_menu
WHERE category_code IN (4, 10)
ORDER BY category_code, menu_code;

SELECT menu_name
     , category_code
     , menu_price
     , MAX(menu_price) OVER (PARTITION BY category_code) AS 분류최고가
FROM tbl_menu
WHERE category_code IN (4, 10)
ORDER BY category_code, menu_code;

