package com.ohgiraffers.section02.query;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.ohgiraffers.common.DataSourceConfig;

public class Application3 {

    public static void main(String[] args) {

        JdbcTemplate jdbcTemplate = new JdbcTemplate(DataSourceConfig.getDataSource());

        String sql = """
                SELECT menu_code, menu_name, menu_price, category_code, orderable_status
                  FROM tbl_menu
                 WHERE menu_code = ?
                """;
        RowMapper<Menu> menuRowMapper = (rs, rowNum) -> new Menu(
                rs.getInt("menu_code"),
                rs.getString("menu_name"),
                rs.getInt("menu_price"),
                rs.getInt("category_code"),
                rs.getString("orderable_status"));

        /* queryForObject(SQL, RowMapper, 값…): 결과가 정확히 한 행일 때 객체 하나 */
        Menu menu = jdbcTemplate.queryForObject(sql, menuRowMapper, 1);
        System.out.println("1번 메뉴: " + menu);

        /* 결과 행이 없으면 null이 아니라 예외가 난다 */
        try {
            jdbcTemplate.queryForObject(sql, menuRowMapper, 99);
        } catch (EmptyResultDataAccessException e) {
            System.out.println("99번 메뉴: 없음 (" + e.getClass().getSimpleName() + ")");
        }
    }
}