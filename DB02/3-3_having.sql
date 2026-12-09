SELECT category_code
     , COUNT(*) AS 메뉴수
FROM tbl_menu
GROUP BY category_code
HAVING COUNT(*) >= 3
ORDER BY category_code;

SELECT category_code
     , COUNT(*) AS 메뉴수
FROM tbl_menu
WHERE orderable_status = 'Y'
GROUP BY category_code
HAVING COUNT(*) >= 3
ORDER BY category_code;

SELECT category_code
     , COUNT(*) AS 메뉴수
FROM tbl_menu
WHERE 메뉴수 >= 3
GROUP BY category_code
ORDER BY category_code;

-- MYSQL은 SELECT(5) HAVING(4)이지만 가능하게 해줌
SELECT category_code
     , COUNT(*) AS 메뉴수
FROM tbl_menu
GROUP BY category_code
HAVING 메뉴수 >= 3
ORDER BY 메뉴수 DESC, category_code;