package com.ohgiraffers.section01.statement;

import static com.ohgiraffers.common.JDBCTemplate.close;
import static com.ohgiraffers.common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/*
 * 회원 번호로 회원 정보를 조회해서 출력하는 프로그램
 * 출력할 회원의 정보 : customer_code, customer_name, customer_grade
 * 없는 회원 번호면 "OO번 회원의 조회 결과가 없습니다." 출력
 * */
public class Application2 {

    public static void main(String[] args) {

        Connection con = getConnection();
        Statement stmt = null;
        ResultSet rset = null;

        /* 있는 회원 번호(3)와 없는 회원 번호(99)를 차례로 조회한다 */
        int[] customerCodes = {3, 99};

        try {
            stmt = con.createStatement();

            for (int customerCode : customerCodes) {
                /* 조건 값을 SQL 문자열에 이어 붙였다 */
                rset = stmt.executeQuery("SELECT customer_code, customer_name, customer_grade FROM tbl_customer WHERE customer_code = " + customerCode);

                if(rset.next()) {  // 조회된 회원이 있는 경우
                    String name = rset.getString("customer_name");
                    String grade = rset.getString("customer_grade");
                    System.out.println(customerCode + " " + name + " " + grade);
                } else {  // 조회된 회원이 없는 경우
                    System.out.println(customerCode + "번 회원의 조회 결과가 없습니다.");
                }

                close(rset);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            close(rset);
            close(stmt);
            close(con);
        }
    }
}