package com.ohgiraffers.chap05.connection;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Application1 {
    public static void main(String[] args) {
        Properties properties = new Properties();
        Connection con = null;

        try {
            InputStream inputStream = Application1.class.getClassLoader().getResourceAsStream("config/jdbc-config.properties");
            properties.load(inputStream);
            inputStream.close();

            String url = properties.getProperty("url");

            con = DriverManager.getConnection(url, properties);
            System.out.println("연결 성공 : " + con.isValid(1));
            System.out.println("연결한 데이터베이스 : " + con.getCatalog());
        } catch (SQLException | IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }


    }
}
