package com.ohgiraffers.section02.template;

import static com.ohgiraffers.common.JDBCTemplate.close;
import static com.ohgiraffers.common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class Application {

    public static void main(String[] args) {

        /* 설정 파일 읽기와 연결 만들기는 JDBCTemplate.getConnection() 한 줄로 끝난다 */
        Connection con = getConnection();

        try {
            System.out.println("연결 성공: " + con.isValid(1));
            System.out.println("연결한 데이터베이스: " + con.getCatalog());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            // 다 쓴 연결은 원하는 시점에 닫는다
            close(con);
        }
    }
}