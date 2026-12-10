SELECT category_code
     , MAX(menu_price) AS 최고가
FROM tbl_menu
WHERE category_code IN (4, 10)
GROUP BY category_code
ORDER BY category_code;

SELECT category_code
     , menu_name
     , MAX(menu_price) AS 최고가
FROM tbl_menu
WHERE category_code IN (4, 10)
GROUP BY category_code
ORDER BY category_code;

