SELECT a.customer_name
     , b.category_name
FROM tbl_customer a
         CROSS JOIN tbl_category b
WHERE a.customer_grade = 'VIP'
  AND b.ref_category_code IS NULL
ORDER BY a.customer_code, b.category_code;

SELECT COUNT(*) AS row_count
FROM tbl_category a
         CROSS JOIN tbl_menu b;

SELECT a.category_code
     , a.category_name
     , b.category_name AS parent_name
FROM tbl_category a
         JOIN tbl_category b ON a.ref_category_code = b.category_code
ORDER BY a.category_code;

SELECT a.category_code
     , a.category_name
     , b.category_name AS parent_name
FROM tbl_category a
         LEFT JOIN tbl_category b ON a.ref_category_code = b.category_code
ORDER BY a.category_code;

SELECT a.payment_code
     , a.payment_price
     , b.order_code
     , c.total_order_price
FROM tbl_payment a
         JOIN tbl_payment_order b ON a.payment_code = b.payment_code
         JOIN tbl_order c ON b.order_code = c.order_code
WHERE a.payment_date = '2026-12-06'
ORDER BY a.payment_code, b.order_code;

SELECT a.payment_code
     , a.payment_price
     , b.order_code
     , c.total_order_price
     , d.customer_name
FROM tbl_payment a
         JOIN tbl_payment_order b ON a.payment_code = b.payment_code
         JOIN tbl_order c ON b.order_code = c.order_code
         LEFT JOIN tbl_customer d ON c.customer_code = d.customer_code
WHERE a.payment_date = '2026-12-06'
ORDER BY a.payment_code, b.order_code;

SELECT a.order_code
     , b.payment_code
     , b.payment_price
     , b.payment_type
FROM tbl_payment_order a
         JOIN tbl_payment b ON a.payment_code = b.payment_code
WHERE a.order_code = 17
ORDER BY b.payment_code;