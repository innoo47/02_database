-- DENSE_RANK()
SELECT menu_name
     , menu_price
     , ROW_NUMBER() OVER (ORDER BY menu_price DESC, menu_code) AS 행번호
     , RANK() OVER (ORDER BY menu_price DESC) AS 순위
     , DENSE_RANK() OVER (ORDER BY menu_price DESC) AS 촘촘한순위
FROM tbl_menu
WHERE category_code = 10
ORDER BY menu_price DESC, menu_code;

-- RANK()
SELECT menu_name
     , category_code
     , menu_price
     , RANK() OVER (PARTITION BY category_code ORDER BY menu_price DESC) AS 분류순위
FROM tbl_menu
WHERE category_code IN (4, 10)
ORDER BY category_code, 분류순위, menu_code;