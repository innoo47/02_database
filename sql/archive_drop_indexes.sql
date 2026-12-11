-- menudb 보관 주문 테이블(tbl_order_archive)에 만든 인덱스를 모두 지운다. 기본 키(PRIMARY)는 남긴다.
-- DB Chap04 INDEX 절과 부록 「실행 계획 보는 법」의 예제·실습은 보관 테이블에 인덱스가 없는 상태에서 시작한다.
-- 앞에서 만든 인덱스가 남아 실행 계획·결과가 노션 페이지와 다르면 이 파일을 DataGrip에서 실행한다(@localhost 오른쪽 클릭 › SQL Scripts › Run SQL Script...).
-- 남은 인덱스 확인: SHOW INDEX FROM tbl_order_archive;
-- 행은 그대로 두므로 menudb_archive.sql을 다시 실행하는 것보다 빠르다.
USE menudb;

SELECT IFNULL(CONCAT('ALTER TABLE tbl_order_archive ',
                     GROUP_CONCAT(DISTINCT CONCAT('DROP INDEX ', index_name) SEPARATOR ', ')),
              'DO 0')
  INTO @drop_sql
  FROM information_schema.statistics
 WHERE table_schema = 'menudb'
   AND table_name = 'tbl_order_archive'
   AND index_name <> 'PRIMARY';
PREPARE drop_stmt FROM @drop_sql;
EXECUTE drop_stmt;
DEALLOCATE PREPARE drop_stmt;
