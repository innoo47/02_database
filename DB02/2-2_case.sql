-- CASE
SELECT menu_name
     , menu_price
     , CASE
           WHEN menu_price >= 10000 THEN '고가'
           WHEN menu_price >= 6000 THEN '중간'
           ELSE '저가'
    END AS 가격대
FROM tbl_menu
WHERE category_code = 10
ORDER BY menu_code;

SELECT menu_name
     , CASE orderable_status
           WHEN 'Y' THEN '판매 중'
           ELSE '판매 중지'
    END AS 상태
FROM tbl_menu
WHERE category_code = 4
ORDER BY menu_code;