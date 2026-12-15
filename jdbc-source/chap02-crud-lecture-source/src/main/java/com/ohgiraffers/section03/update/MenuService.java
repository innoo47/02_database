package com.ohgiraffers.section03.update;

import static com.ohgiraffers.common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class MenuService {

    private MenuRepository menuRepository = new MenuRepository();

    public int modifyMenu(Menu menu) {
        try (Connection con = getConnection()) {
            return menuRepository.updateMenu(con, menu);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}