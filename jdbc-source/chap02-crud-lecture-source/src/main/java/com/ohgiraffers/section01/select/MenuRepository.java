package com.ohgiraffers.section01.select;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/*
 * Repository  계층
 * DBMS를 통해 수행되는 CRUD작업 단위의 메소드를 정의
 * Connection은 Service에서 받아 쓰고 여기서 닫지 않는다
 * */
public class MenuRepository {

    public List<Menu> selectAllMenus(Connection con) {

        String sql = """
                SELECT menu_code, menu_name, menu_price, category_code, orderable_status
                  FROM tbl_menu
                 ORDER BY menu_code
                """;
        List<Menu> menus = new ArrayList<>();

        try (PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rset = pstmt.executeQuery()) {

            /* 한 행 = Menu 객체 하나 */
            while (rset.next()) {
                menus.add(new Menu(
                        rset.getInt("menu_code"),
                        rset.getString("menu_name"),
                        rset.getInt("menu_price"),
                        rset.getInt("category_code"),
                        rset.getString("orderable_status")));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return menus;
    }

    public Menu selectMenuByCode(Connection con, int menuCode) {

        String sql = """
                SELECT menu_code, menu_name, menu_price, category_code, orderable_status
                  FROM tbl_menu
                 WHERE menu_code = ?
                """;
        Menu menu = null;   // 조회된 행이 없으면 null을 돌려준다

        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, menuCode);

            try (ResultSet rset = pstmt.executeQuery()) {
                if (rset.next()) {
                    menu = new Menu(
                            rset.getInt("menu_code"),
                            rset.getString("menu_name"),
                            rset.getInt("menu_price"),
                            rset.getInt("category_code"),
                            rset.getString("orderable_status"));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return menu;
    }
}