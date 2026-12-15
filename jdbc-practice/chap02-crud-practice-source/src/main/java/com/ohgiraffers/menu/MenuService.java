package com.ohgiraffers.menu;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import static common.JDBCTemplate.getConnection;

public class MenuService {

    private MenuRepository menuRepository = new MenuRepository();

    public List<Menu> findMenusByCategory(int categoryCode) {
        try (Connection con = getConnection()) {
            return menuRepository.findByCategory(con, categoryCode);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int registMenu(Menu menu) {
        try (Connection con = getConnection()) {
            return menuRepository.insertMenu(con, menu);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
