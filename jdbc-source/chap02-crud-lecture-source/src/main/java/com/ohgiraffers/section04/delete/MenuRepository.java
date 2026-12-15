package com.ohgiraffers.section04.delete;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MenuRepository {

    public int removeMenu(Connection con, int menuCode) {

        String sql = """
                DELETE
                  FROM tbl_menu
                 WHERE menu_code = ?
                """;
        int result = 0; // dml인경우는 성공한 행의 갯수를 반환하기 때문이다.

        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, menuCode);

            result = pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }
}