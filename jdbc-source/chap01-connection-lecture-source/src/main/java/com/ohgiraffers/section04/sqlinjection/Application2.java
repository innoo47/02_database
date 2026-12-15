package com.ohgiraffers.section04.sqlinjection;

import static com.ohgiraffers.common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/*
 * Statement와 달리 PreparedStatement는 드라이버가 ? 자리에 값을 넣으면서 따옴표 같은 특수 문자를 안전하게 바꾼다.
 * 그래서 placeholder(?)에 들어간 값은 SQL 문법으로 해석되지 않고 글자 그대로의 값으로만 쓰인다.
 * */
public class Application2 {
    /* PreparedStatement: 값은 ? 자리에 넣는다 */
    private static String customerCode = "3";
    private static String customerName = "' OR 1=1 AND customer_code = '3";

    public static void main(String[] args) {

        String query = "SELECT customer_code, customer_name FROM tbl_customer WHERE customer_code = ? AND customer_name = ?";  // 값이 들어갈 자리는 ?
        System.out.println(query);

        try (Connection con = getConnection();
             PreparedStatement pstmt = con.prepareStatement(query)) {

            pstmt.setString(1, customerCode);
            /* 이름이 「' OR 1=1 AND customer_code = '3」인 회원을 찾는 것과 같다 */
            pstmt.setString(2, customerName);

            try (ResultSet rset = pstmt.executeQuery()) {
                if(rset.next()) {
                    System.out.println(rset.getString("customer_name") + "님 환영합니다.");
                } else {
                    System.out.println("해당 회원은 존재하지 않습니다.");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}