package com.ohgiraffers.menu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MenuRepository {

    public List<Menu> findByCategory(Connection con, int categoryCode) {

        String sql = """
                SELECT menu_code
                     , menu_name
                     , menu_price
                     , category_code
                     , orderable_status
                  FROM tbl_menu
                 WHERE category_code = ?
                 ORDER BY menu_code
                """;
        List<Menu> menus = new ArrayList<>();

        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, categoryCode);

            try (ResultSet rset = pstmt.executeQuery()) {
                while (rset.next()) {
                    menus.add(new Menu(
                            rset.getInt("menu_code"),
                            rset.getString("menu_name"),
                            rset.getInt("menu_price"),
                            rset.getInt("category_code"),
                            rset.getString("orderable_status")));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return menus;
    }

    public int insertMenu(Connection con, Menu menu) {

        String sql = """
                INSERT
                INTO tbl_menu
                (
                    menu_name,
                    menu_price,
                    category_code,
                    orderable_status
                )
                VALUES
                (?, ?, ?, ?)
                """;
        int result = 0;

        try (PreparedStatement pstmt = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, menu.getMenuName());
            pstmt.setInt(2, menu.getMenuPrice());
            pstmt.setInt(3, menu.getCategoryCode());
            pstmt.setString(4, menu.getOrderableStatus());

            result = pstmt.executeUpdate();

            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (keys.next()) {
                    menu.setMenuCode(keys.getInt(1));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }
}
