SELECT a.category_code
     , a.menu_name
     , a.menu_price
FROM tbl_menu a
WHERE a.menu_price > (SELECT AVG(b.menu_price)
                      FROM tbl_menu b
                      WHERE b.category_code = a.category_code)
ORDER BY a.category_code, a.menu_code;

-- EXISTS - 행이 하나라도 있으면 참, 없으면 거짓
SELECT a.category_code
     , a.category_name
FROM tbl_category a
WHERE EXISTS (SELECT 1
              FROM tbl_menu b
              WHERE b.category_code = a.category_code)
ORDER BY a.category_code;

-- NOT EXISTS - 행이 하나도 없으면 참
SELECT a.order_code
     , a.order_date
     , a.total_order_price
FROM tbl_order a
WHERE NOT EXISTS (SELECT 1
                  FROM tbl_payment_order b
                  WHERE b.order_code = a.order_code)
ORDER BY a.order_code;

-- NOT IN
SELECT customer_code
     , customer_name
FROM tbl_customer
WHERE customer_code NOT IN (SELECT customer_code
                            FROM tbl_order
                            WHERE customer_code IS NOT NULL)
ORDER BY customer_code;



