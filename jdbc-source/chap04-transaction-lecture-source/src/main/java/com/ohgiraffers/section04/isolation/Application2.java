package com.ohgiraffers.section04.isolation;

import static com.ohgiraffers.common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/*
 * 두 연결로 보는 격리 수준 2: 한 트랜잭션 안에서 같은 행을 두 번 읽으면 값이 같은가(Non-Repeatable Read)
 * 연결 B가 트랜잭션 안에서 가격을 읽고, 그 사이 연결 A가 가격을 바꿔 커밋한 뒤, B가 다시 읽는다.
 * */
public class Application2 {

    public static void main(String[] args) {

        try (Connection a = getConnection();
             Connection b = getConnection()) {

            readTwice(a, b, Connection.TRANSACTION_REPEATABLE_READ, "REPEATABLE READ", 5000);
            readTwice(a, b, Connection.TRANSACTION_READ_COMMITTED, "READ COMMITTED", 5500);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static void readTwice(Connection a, Connection b, int level, String name, int newPrice) throws SQLException {
        b.setTransactionIsolation(level);
        b.setAutoCommit(false);

        int first = price(b);                                    // B 트랜잭션 안 첫 번째 읽기

        try (Statement stmt = a.createStatement()) {             // A: 바꾸고 바로 커밋(자동 커밋)
            stmt.executeUpdate("UPDATE tbl_menu SET menu_price = " + newPrice + " WHERE menu_code = 1");
        }

        int second = price(b);                                   // B 트랜잭션 안 두 번째 읽기
        b.commit();
        int afterCommit = price(b);                              // B 트랜잭션이 끝난 뒤

        System.out.println("B(" + name + "): 첫 번째 " + first + " · A가 가격 " + newPrice + " 커밋한 뒤 " + second + " · B 커밋 뒤 " + afterCommit);
        b.setAutoCommit(true);
    }

    private static int price(Connection con) throws SQLException {
        try (PreparedStatement pstmt = con.prepareStatement("SELECT menu_price FROM tbl_menu WHERE menu_code = 1");
             ResultSet rset = pstmt.executeQuery()) {
            rset.next();
            return rset.getInt("menu_price");
        }
    }
}