USE menudb;

INSERT INTO tbl_menu (
                      menu_name,
                      menu_price,
                      category_code,
                      orderable_status
)
VALUES (
        '매실고추장라떼',
        6500,
        8,
        'Y'
       );

SELECT * FROM tbl_menu WHERE menu_code = 22;

UPDATE tbl_menu
SET menu_price = 7000
WHERE menu_code = 22;

UPDATE tbl_menu
SET orderable_status = 'N'
WHERE menu_code = 22;

DELETE FROM tbl_menu
WHERE menu_code = 22;

USE menudb;

SELECT COUNT(*) AS menu_count FROM tbl_menu;