SELECT menu_code
     , menu_name
     , menu_price
FROM tbl_menu
WHERE menu_code = 12;


UPDATE tbl_menu
SET menu_price = 2500
WHERE menu_code = 12;

SELECT menu_code
     , menu_name
     , menu_price
     , orderable_status
FROM tbl_menu
WHERE menu_code = 2;

UPDATE tbl_menu
SET menu_price = 6500
  , orderable_status = 'N'
WHERE menu_code = 2;

SELECT * FROM tbl_menu WHERE menu_code = 2;