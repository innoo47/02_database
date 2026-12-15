package com.ohgiraffers.section02.query;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.ohgiraffers.common.DataSourceConfig;

public class Application2 {

    public static void main(String[] args) {

        JdbcTemplate jdbcTemplate = new JdbcTemplate(DataSourceConfig.getDataSource());

        String sql = """
                SELECT menu_code, menu_name, menu_price, category_code, orderable_status
                  FROM tbl_menu
                 WHERE category_code = ?
                 ORDER BY menu_code
                """;

        /* RowMapper: ResultSet의 한 행을 객체 하나로 바꾸는 방법. JdbcTemplate이 행마다 mapRow를 부른다 */
        RowMapper<Menu> anonymousMapper = new RowMapper<Menu>() {
            @Override
            public Menu mapRow(ResultSet rs, int rowNum) throws SQLException {
                return new Menu(
                        rs.getInt("menu_code"),
                        rs.getString("menu_name"),
                        rs.getInt("menu_price"),
                        rs.getInt("category_code"),
                        rs.getString("orderable_status"));
            }
        };

        List<Menu> koreanMenus = jdbcTemplate.query(sql, anonymousMapper, 4);
        System.out.println("익명 클래스 RowMapper (카테고리 4)");
        for (Menu menu : koreanMenus) {
            System.out.println(menu);
        }

        /* RowMapper는 메소드가 하나뿐인 인터페이스라 람다로 줄여 쓸 수 있다 */
        RowMapper<Menu> lambdaMapper = (rs, rowNum) -> new Menu(
                rs.getInt("menu_code"),
                rs.getString("menu_name"),
                rs.getInt("menu_price"),
                rs.getInt("category_code"),
                rs.getString("orderable_status"));

        List<Menu> dessertMenus = jdbcTemplate.query(sql, lambdaMapper, 12);
        System.out.println("람다 RowMapper (카테고리 12)");
        for (Menu menu : dessertMenus) {
            System.out.println(menu);
        }
    }
}