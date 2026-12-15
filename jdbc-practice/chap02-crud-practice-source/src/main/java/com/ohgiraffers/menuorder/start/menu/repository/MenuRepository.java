package com.ohgiraffers.menuorder.start.menu.repository;

import com.ohgiraffers.menuorder.start.menu.dto.Menu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MenuRepository {

    /* 주문할 수 있는 메뉴(orderable_status = 'Y') 목록 */
    public List<Menu> selectOrderableMenus(Connection con) {

        String sql = """
                SELECT menu_code, menu_name, menu_price
                  FROM tbl_menu
                 WHERE orderable_status = 'Y'
                 ORDER BY menu_code
                """;
        List<Menu> menus = new ArrayList<>();

        try (PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rset = pstmt.executeQuery()) {

            while (rset.next()) {
                menus.add(new Menu(
                        rset.getInt("menu_code"),
                        rset.getString("menu_name"),
                        rset.getInt("menu_price")));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return menus;
    }

    /* 메뉴 번호로 주문할 수 있는 메뉴 하나(없으면 null) */
    public Menu selectMenuByCode(Connection con, int menuCode) {

        String sql = """
                SELECT menu_code, menu_name, menu_price
                  FROM tbl_menu
                 WHERE menu_code = ?
                   AND orderable_status = 'Y'
                """;
        Menu menu = null;

        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, menuCode);

            try (ResultSet rset = pstmt.executeQuery()) {
                if (rset.next()) {
                    menu = new Menu(
                            rset.getInt("menu_code"),
                            rset.getString("menu_name"),
                            rset.getInt("menu_price"));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return menu;
    }
}