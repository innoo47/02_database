package com.ohgiraffers.section03.prepared;

import static com.ohgiraffers.common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/*
 * 카테고리 코드와 판매 상태로 메뉴를 조회해서 출력하는 프로그램
 * 출력할 메뉴의 정보 : menu_code, menu_name, menu_price
 * */
public class Application2 {

    public static void main(String[] args) {

        int categoryCode = 4;
        String orderableStatus = "Y";

        /* PreparedStatement는 값이 들어갈 자리를 placeholder(?)로 비워 둔 SQL로 만든다 */
        String sql = """
                SELECT menu_code, menu_name, menu_price
                  FROM tbl_menu
                 WHERE category_code = ? AND orderable_status = ?
                 ORDER BY menu_code
                """;

        try (Connection con = getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            /* 쿼리 실행 전 placeholder의 값을 인덱스 번호(1부터)로 설정한다. 문자열에 따옴표를 붙이지 않는다 */
            pstmt.setInt(1, categoryCode);
            pstmt.setString(2, orderableStatus);

            /* ResultSet은 값을 넣은 뒤에 만들 수 있으므로 안쪽 try ( )에서 연다 */
            try (ResultSet rset = pstmt.executeQuery()) {
                while(rset.next()) {
                    System.out.println(rset.getInt("menu_code") + " "
                            + rset.getString("menu_name") + " "
                            + rset.getInt("menu_price"));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}