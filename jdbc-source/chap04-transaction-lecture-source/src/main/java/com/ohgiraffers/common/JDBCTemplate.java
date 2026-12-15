package com.ohgiraffers.common;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/*
 * JDBC 관련 코드들이 반복적으로 호출될 예정이므로 util용으로 JDBCTemplate클래스를 작성한다.
 * 트랜잭션 장: 되돌리기(rollback)와 닫기(close)를 Service의 catch·finally에서 부를 수 있게 둔다.
 * */
public class JDBCTemplate {

    public static Connection getConnection(){

        Properties prop = new Properties();
        Connection con = null;

        try (InputStream is = JDBCTemplate.class.getClassLoader().getResourceAsStream("config/jdbc-config.properties")) {
            prop.load(is);

            String url = prop.getProperty("url");
            con = DriverManager.getConnection(url, prop);

        } catch (IOException | SQLException e) {
            throw new RuntimeException(e);
        }

        return con;
    }

    public static void rollback(Connection con){
        try {
            if(con != null && !con.isClosed()) con.rollback();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void close(Connection con){
        try {
            if(con != null && !con.isClosed()) con.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

