SELECT payment_type
     , COUNT(*) AS 결제수
     , SUM(payment_price) AS 결제합계
FROM tbl_payment
GROUP BY payment_type
ORDER BY payment_type;

SELECT payment_type
     , COUNT(*) AS 결제수
     , SUM(payment_price) AS 결제합계
FROM tbl_payment
GROUP BY payment_type WITH ROLLUP
ORDER BY GROUPING(payment_type), payment_type;