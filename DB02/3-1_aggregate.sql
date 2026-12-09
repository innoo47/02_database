
-- 집계함수
SELECT COUNT(*) AS 메뉴수
     , SUM(menu_price) AS 가격합계
     , AVG(menu_price) AS 평균가격
     , MAX(menu_price) AS 최고가
     , MIN(menu_price) AS 최저가
FROM tbl_menu;

SELECT COUNT(*) AS 전체주문
     , COUNT(customer_code) AS 회원주문
FROM tbl_order;