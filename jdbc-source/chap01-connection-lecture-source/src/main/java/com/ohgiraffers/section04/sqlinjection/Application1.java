package com.ohgiraffers.section04.sqlinjection;

import static com.ohgiraffers.common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Application1 {
    /* Statement: 값을 SQL 문자열에 이어 붙인다 */
    /* 회원 번호와 이름이 둘 다 맞아야 환영 문구를 보여 주는 프로그램이다.
     * 이름 자리에 SQL 조각을 넣으면 이름을 몰라도 통과한다. */
    private static String customerCode = "3";
    private static String customerName = "' OR 1=1 AND customer_code = '3";

    public static void main(String[] args) {

        /* 입력 값을 SQL 문자열에 그대로 이어 붙였다 */
        String query = "SELECT customer_code, customer_name FROM tbl_customer WHERE customer_code = '" + customerCode + "' AND customer_name = '" + customerName + "'";
        System.out.println(query);

        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rset = stmt.executeQuery(query)) {

            if(rset.next()) {
                System.out.println(rset.getString("customer_name") + "님 환영합니다.");
            } else {
                System.out.println("해당 회원은 존재하지 않습니다.");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}