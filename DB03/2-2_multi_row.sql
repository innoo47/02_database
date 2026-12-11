SELECT order_code
     , order_date
     , customer_code
     , total_order_price
FROM tbl_order
WHERE customer_code IN (SELECT customer_code
                        FROM tbl_customer
                        WHERE customer_grade = 'VIP')
ORDER BY order_code;

SELECT menu_price
FROM tbl_menu
WHERE category_code = 4
ORDER BY menu_price;

SELECT menu_code
     , menu_name
     , menu_price
FROM tbl_menu
WHERE menu_price > ALL (SELECT menu_price
                        FROM tbl_menu
                        WHERE category_code = 4)
ORDER BY menu_code;

SELECT menu_code
     , menu_name
     , menu_price
FROM tbl_menu
WHERE menu_price > ANY (SELECT menu_price
                        FROM tbl_menu
                        WHERE category_code = 4)
  AND category_code <> 4 -- !=
ORDER BY menu_code;