package com.ohgiraffers.section02.insert;

import static com.ohgiraffers.common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.SQLException;

/*
 * service 계층 : 비즈니스 로직을 구현하는 계층
 * 자동 커밋이므로 executeUpdate()가 끝나면 이미 DB에 반영되어 있다
 * */
public class MenuService {

    private MenuRepository menuRepository = new MenuRepository();

    public int registMenu(Menu menu) {
        try (Connection con = getConnection()) {
            return menuRepository.insertMenu(con, menu);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}