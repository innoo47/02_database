package com.ohgiraffers.menu;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

public class MenuRepository {

    private final JdbcTemplate jdbcTemplate;

    public MenuRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Menu> findByCategory(int categoryCode) {

        String sql = """
                SELECT menu_code, menu_name, menu_price, category_code, orderable_status
                  FROM tbl_menu
                 WHERE category_code = ?
                 ORDER BY menu_code
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> new Menu(
                rs.getInt("menu_code"),
                rs.getString("menu_name"),
                rs.getInt("menu_price"),
                rs.getInt("category_code"),
                rs.getString("orderable_status")), categoryCode);
    }

    public int insertMenu(Menu menu) {

        String sql = """
                INSERT
                  INTO tbl_menu
                (
                  menu_name, menu_price,
                  category_code, orderable_status
                )
                VALUES
                (?, ?, ?, ?)
                """;

        return jdbcTemplate.update(sql,
                menu.getMenuName(), menu.getMenuPrice(), menu.getCategoryCode(), menu.getOrderableStatus());
    }
}