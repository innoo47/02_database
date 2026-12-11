SELECT v.order_date
     , v.sales
FROM (SELECT order_date
           , SUM(total_order_price) AS sales
      FROM tbl_order
      GROUP BY order_date) v
WHERE v.sales > (SELECT AVG(w.sales)
                 FROM (SELECT order_date
                            , SUM(total_order_price) AS sales
                       FROM tbl_order
                       GROUP BY order_date) w)
ORDER BY v.order_date;

-- WITH
WITH daily_sales AS (
    SELECT order_date
         , SUM(total_order_price) AS sales
    FROM tbl_order
    GROUP BY order_date
)
SELECT order_date
     , sales
FROM daily_sales
WHERE sales > (SELECT AVG(sales) FROM daily_sales)
ORDER BY order_date;

WITH daily_sales AS (
    SELECT order_date, SUM(total_order_price) AS sales
    FROM tbl_order
    GROUP BY order_date
),
     avg_sales AS (
         SELECT AVG(sales) AS avg_sales FROM daily_sales
     )
SELECT a.order_date
     , a.sales
     , ROUND(a.sales - b.avg_sales) AS diff
FROM daily_sales a
         CROSS JOIN avg_sales b
WHERE a.sales > b.avg_sales
ORDER BY a.order_date;

WITH RECURSIVE category_tree AS (
    SELECT category_code
         , 1 AS depth
         , CAST(category_name AS CHAR(100)) AS path
    FROM tbl_category
    WHERE ref_category_code IS NULL
    UNION ALL
    SELECT a.category_code
         , b.depth + 1
         , CONCAT(b.path, ' > ', a.category_name)
    FROM tbl_category a
             JOIN category_tree b ON a.ref_category_code = b.category_code
)
SELECT category_code, depth, path FROM category_tree
ORDER BY path;

INSERT INTO tbl_category (category_name, ref_category_code)
VALUES ('아메리카노류', 8);

WITH RECURSIVE category_tree AS (
    SELECT category_code
         , 1 AS depth
         , CAST(category_name AS CHAR(100)) AS path
    FROM tbl_category
    WHERE ref_category_code IS NULL
    UNION ALL
    SELECT a.category_code
         , b.depth + 1
         , CONCAT(b.path, ' > ', a.category_name)
    FROM tbl_category a
    JOIN category_tree b ON a.ref_category_code = b.category_code
)
SELECT category_code, depth, path FROM category_tree
WHERE path LIKE '음료%'
ORDER BY path;