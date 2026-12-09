USE menudb;

-- 1
SELECT menu_name
     , menu_price
FROM tbl_menu
WHERE menu_price BETWEEN 8000 AND 10000
ORDER BY menu_price, menu_code;

-- 2
SELECT menu_code
     , menu_name
     , orderable_status
FROM tbl_menu
WHERE menu_name LIKE '%마늘%'
ORDER BY menu_code;

-- 3
SELECT menu_name
     , menu_price
     , category_code
FROM tbl_menu
WHERE orderable_status = 'Y' AND category_code BETWEEN 4 AND 7
ORDER BY menu_code;

-- 4
SELECT menu_name
     , menu_price
     , category_code
FROM tbl_menu
WHERE orderable_status = 'Y' AND category_code BETWEEN 4 AND 7
ORDER BY menu_price DESC , menu_price DESC
LIMIT 3;

