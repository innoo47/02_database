package com.ohgiraffers.section01.statement;

import static com.ohgiraffers.common.JDBCTemplate.close;
import static com.ohgiraffers.common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Application1 {

    public static void main(String[] args) {

        Connection con = getConnection();   // 데이터베이스에 접속할때 필요한 객체
        Statement stmt = null;              // 쿼리를 운반하고 그 결과를 반환하는 객체
        ResultSet rset = null;              // Statement객체를 통해 조회 처리 된 결과를 다루는 객체

        try {
            stmt = con.createStatement();

            rset = stmt.executeQuery("SELECT menu_code, menu_name, menu_price FROM tbl_menu ORDER BY menu_code");

            /* next()는 커서를 다음 행으로 옮기고, 행이 있으면 true를 돌려준다 */
            while(rset.next()) {
                /* 열 이름으로 값을 꺼낸다. 열 타입에 맞는 get 메소드를 쓴다 */
                System.out.print(rset.getInt("menu_code") + " ");
                System.out.print(rset.getString("menu_name") + " ");
                System.out.println(rset.getInt("menu_price"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            // 사용한 객체의 반납은 항상 사용순서의 역순으로 닫는다.
            close(rset);
            close(stmt);
            close(con);
        }
    }
}