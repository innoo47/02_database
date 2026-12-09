-- NULL
SELECT order_code
     , customer_code
FROM tbl_order
WHERE order_date = '2026-12-03'
ORDER BY order_code;

SELECT order_code
     , customer_code
FROM tbl_order
WHERE customer_code = NULL
ORDER BY order_code;

-- ISNULL
SELECT order_code
     , customer_code
FROM tbl_order
WHERE customer_code IS NULL
ORDER BY order_code;

SELECT NULL + 1000 AS 결과;

-- IFNULL
SELECT order_code
     , IFNULL(customer_code, '비회원') AS 회원
FROM tbl_order
WHERE order_date = '2026-12-03'
ORDER BY order_code;

-- COALESCE
SELECT category_name
     , COALESCE(ref_category_code, '최상위') AS 상위분류
FROM tbl_category
WHERE category_code <= 5
ORDER BY category_code;