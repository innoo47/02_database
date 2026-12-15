package com.ohgiraffers.section03.prepared;

import static com.ohgiraffers.common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Application1 {

    public static void main(String[] args) {

        /* PreparedStatement 객체는 기존의 statement를 생성할 때 사용한 createStatement()와 다르게
         * 객체를 생성하는 시점에 SQL을 전달한다. */
        try (Connection con = getConnection();
             PreparedStatement pstmt = con.prepareStatement("SELECT menu_code, menu_name, menu_price FROM tbl_menu WHERE orderable_status = 'N' ORDER BY menu_code");
                /* 객체 생성 시 이미 SQL이 전달되었으므로 executeQuery()에는 SQL을 넘기지 않는다 */
             ResultSet rset = pstmt.executeQuery()) {

            while(rset.next()) {
                System.out.println(rset.getInt("menu_code") + " "
                        + rset.getString("menu_name") + " "
                        + rset.getInt("menu_price"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}