USE menudb;

-- 1
SELECT *
FROM tbl_order;

SELECT order_date,
       COUNT(order_date) AS order_count,
       SUM(total_order_price) AS sales
FROM tbl_order
GROUP BY order_date
ORDER BY order_date;

-- 2
SELECT *
FROM tbl_payment;

SELECT payment_type,
       COUNT(payment_type) AS payment_count,
       SUM(payment_price) AS payment_total
FROM tbl_payment
GROUP BY payment_type
ORDER BY payment_type;

-- 3
SELECT *
FROM tbl_order;

SELECT order_date,
       SUM(total_order_price) AS sales
FROM tbl_order
GROUP BY order_date
HAVING SUM(total_order_price) >= 50000
ORDER BY order_date;

-- 4
SELECT *
FROM tbl_order_menu;

SELECT menu_code,
       SUM(order_amount) AS total_amount,
       RANK() OVER (ORDER BY SUM(order_amount) DESC ) AS sales_rank
FROM tbl_order_menu
GROUP BY menu_code
ORDER BY sales_rank, menu_code;

-- 5
SELECT *
FROM tbl_order;

SELECT order_date,
       SUM(total_order_price) AS sales,
       SUM(SUM(total_order_price)) OVER (ORDER BY order_date) AS running_sales
FROM tbl_order
GROUP BY order_date
ORDER BY order_date;

