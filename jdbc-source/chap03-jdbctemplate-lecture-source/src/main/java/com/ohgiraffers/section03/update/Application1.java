package com.ohgiraffers.section03.update;

import org.springframework.jdbc.core.JdbcTemplate;

import com.ohgiraffers.common.DataSourceConfig;

public class Application1 {

    public static void main(String[] args) {

        JdbcTemplate jdbcTemplate = new JdbcTemplate(DataSourceConfig.getDataSource());

        /* update(SQL, 값…): INSERT·UPDATE·DELETE를 실행하고 바뀐 행 수를 돌려준다(executeUpdate와 같다) */
//        int insertResult = jdbcTemplate.update("""
//                INSERT
//                  INTO tbl_menu
//                (
//                  menu_name, menu_price,
//                  category_code, orderable_status
//                )
//                VALUES
//                (?, ?, ?, ?)
//                """, "봉골레청국장", 12000, 4, "Y");
//        System.out.println("등록 결과: " + insertResult);

//        int updateResult = jdbcTemplate.update(
//                "UPDATE tbl_menu SET menu_price = ? WHERE menu_name = ?", 13000, "봉골레청국장");
//        System.out.println("수정 결과: " + updateResult);
//
//        int deleteResult = jdbcTemplate.update(
//                "DELETE FROM tbl_menu WHERE menu_name = ?", "봉골레청국장");
//        System.out.println("삭제 결과: " + deleteResult);
//
        /* 없는 메뉴는 바뀐 행이 없어 0 */
        int noResult = jdbcTemplate.update(
                "DELETE FROM tbl_menu WHERE menu_code = ?", 99);
        System.out.println("없는 번호 삭제 결과: " + noResult);
    }
}