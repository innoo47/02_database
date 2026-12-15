package com.ohgiraffers.common;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

/*
 * JDBC 관련 코드들이 반복적으로 호출될 예정이므로 util용으로 JDBCTemplate클래스를 작성한다.
 * */
public class JDBCTemplate {

    public static Connection getConnection(){

        Properties prop = new Properties();
        Connection con = null;

        try {
            /* 설정 파일은 src/main/resources/config/jdbc-config.properties (classpath에서 읽는다) */
            InputStream is = JDBCTemplate.class.getClassLoader().getResourceAsStream("config/jdbc-config.properties");
            prop.load(is);
            is.close();

            String url = prop.getProperty("url");
            con = DriverManager.getConnection(url, prop);

        } catch (IOException | SQLException e) {
            throw new RuntimeException(e);
        }

        return con;
    }

    /* Connection을 닫는 개념은 별도의 메소드로 분리한다 */
    public static void close(Connection con){
        try {
            if(con != null && !con.isClosed()) con.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /* 다음 장에서 배울 PreparedStatement도 Statement의 한 종류라 이 메소드로 함께 닫는다 */
    public static void close(Statement stmt){
        try {
            if(stmt != null && !stmt.isClosed()) stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void close(ResultSet rset){
        try {
            if(rset != null && !rset.isClosed()) rset.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}