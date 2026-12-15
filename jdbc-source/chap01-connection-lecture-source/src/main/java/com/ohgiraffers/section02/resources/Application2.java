package com.ohgiraffers.section02.resources;

import static com.ohgiraffers.common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Application2 {

    public static void main(String[] args) {

        String sql = "SELECT customer_code, customer_name, customer_grade FROM tbl_customer ORDER BY customer_code";

        /* try-with-resources: try ( ) 안에서 만든 자원은 블록이 끝나면 자동으로 닫힌다.
         * 닫는 순서는 만든 순서의 역순이다(ResultSet → Statement → Connection).
         * 예외가 나도 닫히므로 finally가 필요 없다. */
        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rset = stmt.executeQuery(sql)) {

            while(rset.next()) {
                System.out.println(rset.getInt("customer_code") + " "
                        + rset.getString("customer_name") + " "
                        + rset.getString("customer_grade"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        /* try ( ) 안에서 만든 변수는 try 블록 안에서만 쓸 수 있다. 주석을 풀면 컴파일되지 않는다 */
//        System.out.println("닫혔는가: " + rset.isClosed());
    }
}