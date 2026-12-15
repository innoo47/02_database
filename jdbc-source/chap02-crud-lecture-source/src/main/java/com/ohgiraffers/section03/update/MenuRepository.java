package com.ohgiraffers.section03.update;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MenuRepository {

    public int updateMenu(Connection con, Menu menu) {

        String sql = """
                UPDATE tbl_menu
                   SET menu_name = ?
                     , menu_price = ?
                 WHERE menu_code = ?
                """;
        int result = 0; // dml인경우는 성공한 행의 갯수를 반환하기 때문이다.

        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, menu.getMenuName());
            pstmt.setInt(2, menu.getMenuPrice());
            pstmt.setInt(3, menu.getMenuCode());

            result = pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }
}