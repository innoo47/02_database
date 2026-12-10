-- SUM() OVER (ORDER BY ...) - 정렬 순서대로 첫 행부터 지금 행까지의 합계(누적)를 낸다
SELECT order_code
     , total_order_price
     , SUM(total_order_price) OVER (ORDER BY order_code) AS 누적금액
FROM tbl_order
WHERE order_date = '2026-12-01'
ORDER BY order_code;

-- LAG(열) - 정렬순서에서 바로 앞 행의 값을 가져온다
SELECT order_code
     , total_order_price
     , LAG(total_order_price) OVER (ORDER BY order_code) AS 앞주문금액
FROM tbl_order
WHERE order_date = '2026-12-01'
ORDER BY order_code;

