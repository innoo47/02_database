SELECT category_code
FROM tbl_menu
WHERE menu_price < 7000
ORDER BY category_code;

-- 중복을 제외하는 키워드 (DISTINCT)
SELECT DISTINCT category_code
FROM tbl_menu
WHERE menu_price < 7000
ORDER BY category_code;

-- 자르기(LIMIT) 시작위치, 개수 -> 중간부터 자르기
SELECT menu_name
     , menu_price
FROM tbl_menu
WHERE orderable_status = 'Y'
ORDER BY menu_price DESC, menu_code
LIMIT 3;

SELECT menu_name
     , menu_price
FROM tbl_menu
WHERE orderable_status = 'Y'
ORDER BY menu_price DESC, menu_code
LIMIT 3, 3;