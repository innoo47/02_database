SELECT COUNT(*) AS 메뉴수
FROM tbl_menu
WHERE category_code = 4;

SELECT COUNT(*) AS 메뉴수
FROM tbl_menu
WHERE category_code = 10;

-- GROUP BY
SELECT category_code
     , COUNT(*) AS 메뉴수
     , AVG(menu_price) AS 평균가격
FROM tbl_menu
GROUP BY category_code
ORDER BY category_code;