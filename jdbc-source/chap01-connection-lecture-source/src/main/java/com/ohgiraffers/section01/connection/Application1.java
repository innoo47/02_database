package com.ohgiraffers.section01.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Application1 {

    public static void main(String[] args) {

        /* 연결 정보 세 가지: url(어느 서버의 어느 데이터베이스인가), user(계정), password(비밀번호) */
        String url = "jdbc:mysql://localhost:3306/menudb";
        String user = "ohgiraffers";
        String password = "ohgiraffers";   // 준비 페이지에서 정한 비밀번호로 바꾼다

        Connection con = null;

        try {
            /* DriverManager가 url의 jdbc:mysql을 보고 MySQL 드라이버로 연결(Connection)을 만든다 */
            con = DriverManager.getConnection(url, user, password);

            System.out.println("Connection 객체 : " + con);
            System.out.println("연결 성공: " + con.isValid(1));
            System.out.println("연결한 데이터베이스: " + con.getCatalog());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (con != null) con.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        /* JDBC 메소드는 SQLException(확인된 예외)을 던진다. 주석을 풀면 컴파일되지 않는다 */
//        DriverManager.getConnection(url, user, password);   // try 밖에서 부름
    }
}