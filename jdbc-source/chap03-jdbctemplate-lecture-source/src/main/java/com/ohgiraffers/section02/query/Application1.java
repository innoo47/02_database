package com.ohgiraffers.section02.query;

import org.springframework.jdbc.core.JdbcTemplate;

import com.ohgiraffers.common.DataSourceConfig;

public class Application1 {

    public static void main(String[] args) {

        JdbcTemplate jdbcTemplate = new JdbcTemplate(DataSourceConfig.getDataSource());

        /* queryForObject(SQL, 결과 타입): 결과가 한 행 한 열일 때. 연결·Statement·ResultSet·닫기를 JdbcTemplate이 한다 */
        Integer menuCount = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM tbl_menu", Integer.class);
        System.out.println("메뉴 수: " + menuCount);

        /* ? 자리의 값은 SQL 뒤에 차례로 넘긴다(PreparedStatement를 쓴다) */
        String menuName = jdbcTemplate.queryForObject(
                "SELECT menu_name FROM tbl_menu WHERE menu_code = ?", String.class, 1);
        System.out.println("1번 메뉴 이름: " + menuName);

        Integer coffeeCount = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM tbl_menu WHERE category_code = ? AND orderable_status = ?", Integer.class, 8, "Y");
        System.out.println("판매 중인 커피 메뉴 수: " + coffeeCount);
    }
}