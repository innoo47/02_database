
-- CONCAT, SUBSTRING
SELECT CONCAT(menu_name, ' (', menu_price, '원)') AS 메뉴
     , SUBSTRING(menu_name, 1, 2) AS 앞두글자
FROM tbl_menu
WHERE category_code = 8
ORDER BY menu_code;

-- ROUND
SELECT menu_name
     , menu_price
     , ROUND(menu_price * 0.93, -2) AS 할인가
FROM tbl_menu
WHERE category_code = 8
ORDER BY menu_code;

-- DATE, DATE_FORMAT
SELECT DATE(NOW()) AS 오늘;

SELECT order_code
     , order_date
     , DATE_FORMAT(order_date, '%m월 %d일 %Y년') AS 주문일
FROM tbl_order
WHERE order_date = '2026-12-07'
ORDER BY order_code;