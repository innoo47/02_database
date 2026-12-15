package com.ohgiraffers.menuorder.start.menu.service;

import com.ohgiraffers.menuorder.start.menu.dto.Menu;
import com.ohgiraffers.menuorder.start.menu.repository.MenuRepository;

import static common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class MenuService {

    private MenuRepository menuRepository = new MenuRepository();

    public List<Menu> findOrderableMenus() {
        try (Connection con = getConnection()) {
            return menuRepository.selectOrderableMenus(con);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}