SELECT menu_code
     , menu_name
     , orderable_status
FROM tbl_menu
WHERE orderable_status = 'N'
ORDER BY menu_code;

-- AND 조건 추가
SELECT menu_name
     , menu_price
FROM tbl_menu
WHERE menu_price >= 10000
  AND orderable_status = 'Y'
ORDER BY menu_code;

-- OR 조건 추가
SELECT menu_name
     , category_code
FROM tbl_menu
WHERE category_code = 4
   OR category_code = 6
ORDER BY menu_code;

-- 범위(BETWEEN) 조건 추가
SELECT menu_name
     , menu_price
FROM tbl_menu
WHERE menu_price BETWEEN 5000 AND 7000
ORDER BY menu_code;

-- 글자포함(LIKE) 조건 추가
SELECT menu_name
FROM tbl_menu
WHERE menu_name LIKE '%김치%'
ORDER BY menu_code;

-- IN (OR 축약) 우선순위 AND보다 높음
SELECT menu_name
     , category_code
FROM tbl_menu
WHERE category_code IN (8, 9)
ORDER BY menu_code;

-- NULL 값 조회
SELECT category_code
     , category_name
FROM tbl_category
WHERE ref_category_code IS NULL
ORDER BY category_code;