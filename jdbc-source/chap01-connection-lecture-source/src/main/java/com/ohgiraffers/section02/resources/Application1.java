package com.ohgiraffers.section02.resources;

import static com.ohgiraffers.common.JDBCTemplate.close;
import static com.ohgiraffers.common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Application1 {

    public static void main(String[] args) {

        /* 이전 방식: 변수를 try 밖에 null로 만들어 두고, finally에서 하나씩 닫는다 */
        Connection con = getConnection();
        Statement stmt = null;
        ResultSet rset = null;

        try {
            stmt = con.createStatement();
            rset = stmt.executeQuery("SELECT customer_code, customer_name, customer_grade FROM tbl_customer ORDER BY customer_code");

            while(rset.next()) {
                System.out.println(rset.getInt("customer_code") + " "
                        + rset.getString("customer_name") + " "
                        + rset.getString("customer_grade"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            /* 하나라도 빠뜨리면 그 자원은 프로그램이 끝날 때까지 닫히지 않는다 */
            close(rset);
            close(stmt);
            close(con);
        }
    }
}