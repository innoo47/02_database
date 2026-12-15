package com.ohgiraffers.section04.delete;

import static com.ohgiraffers.common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class MenuService {

    private MenuRepository menuRepository = new MenuRepository();

    public int removeMenu(int menuCode) {
        try (Connection con = getConnection()) {
            return menuRepository.removeMenu(con, menuCode);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}