package com.ohgiraffers.section02.insert;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/*
 * Repository  계층
 * DBMS를 통해 수행되는 CRUD작업 단위의 메소드를 정의
 * */
public class MenuRepository {

    public int insertMenu(Connection con, Menu menu) {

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
        int result = 0;

        /* RETURN_GENERATED_KEYS: INSERT 뒤에 AUTO_INCREMENT가 만든 키 값을 돌려받겠다는 표시 */
        try (PreparedStatement pstmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, menu.getMenuName());
            pstmt.setInt(2, menu.getMenuPrice());
            pstmt.setInt(3, menu.getCategoryCode());
            pstmt.setString(4, menu.getOrderableStatus());

            // insert, update, delete 시에는 수행된 행의 개수를 int로 반환
            // 실행은 모두 executeUpdate()를 사용
            result = pstmt.executeUpdate();

            /* 만들어진 키는 ResultSet 한 행으로 돌아온다 */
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