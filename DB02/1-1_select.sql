-- 모든 행을 조회
SELECT
    *
FROM tbl_menu
ORDER BY menu_code;

-- 사용하려는 컬럼만 조회
SELECT category_code
     , category_name
FROM tbl_category
ORDER BY category_code;

-- 별칭 사용
SELECT category_code AS 코드
     , category_name AS 이름
FROM tbl_category
ORDER BY category_code;

SELECT category_code 코드
     , category_name 이름
FROM tbl_category
ORDER BY category_code;

SELECT category_code AS '카테고리 코드'
     , category_name AS "카테고리 이름"
FROM tbl_category
ORDER BY category_code;

-- FROM 절 없이 사용
SELECT 7 + 3 AS 더하기
     , 10 * 2 AS 곱하기
     , 9000 * 0.9 AS 할인가;