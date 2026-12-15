package com.ohgiraffers.common;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

public class JDBCTemplate {

    public static Connection getConnection() {

        Properties prop = new Properties();
        Connection con = null;

        try {
            InputStream inputStream = JDBCTemplate.class.getClassLoader().getResourceAsStream("config/jdbc-config.properties");
            prop.load(inputStream);
            inputStream.close();

            String url = prop.getProperty("url");
            con = DriverManager.getConnection(url, prop);

        } catch (IOException | SQLException e) {
            throw new RuntimeException(e);
        }
        return con;
    }

    public static void close(Connection con) {

        try {
            if(con != null && !con.isClosed()) {
                con.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static void close(Statement stmt) {

        try {
            if(stmt != null && !stmt.isClosed()) {
                stmt.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static void close(ResultSet rset) {

        try {
            if(rset != null && !rset.isClosed()) {
                rset.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }


}
