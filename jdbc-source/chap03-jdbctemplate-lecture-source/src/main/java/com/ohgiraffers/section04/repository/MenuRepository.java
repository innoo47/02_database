package com.ohgiraffers.section04.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

/*
 * Repository 계층(JdbcTemplate 판)
 * chap03-crud의 MenuRepository와 같은 일을 한다. Connection·PreparedStatement·ResultSet·close·SQLException 줄이 없다
 * */
public class MenuRepository {

    private final JdbcTemplate jdbcTemplate;

    /* 한 행 → Menu. 조회 메소드 두 개가 함께 쓴다 */
    private final RowMapper<Menu> menuRowMapper = (rs, rowNum) -> new Menu(
            rs.getInt("menu_code"),
            rs.getString("menu_name"),
            rs.getInt("menu_price"),
            rs.getInt("category_code"),
            rs.getString("orderable_status"));

    public MenuRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Menu> selectAllMenus() {
        String sql = """
                SELECT menu_code, menu_name, menu_price, category_code, orderable_status
                  FROM tbl_menu
                 ORDER BY menu_code
                """;
        return jdbcTemplate.query(sql, menuRowMapper);
    }

    public Menu selectMenuByCode(int menuCode) {
        String sql = """
                SELECT menu_code, menu_name, menu_price, category_code, orderable_status
                  FROM tbl_menu
                 WHERE menu_code = ?
                """;
        /* 없을 수 있는 한 행은 query로 목록을 받아 비었는지 본다(queryForObject는 0행이면 예외) */
        List<Menu> menus = jdbcTemplate.query(sql, menuRowMapper, menuCode);
        return menus.isEmpty() ? null : menus.get(0);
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