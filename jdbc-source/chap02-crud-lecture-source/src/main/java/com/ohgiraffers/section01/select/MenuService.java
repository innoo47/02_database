package com.ohgiraffers.section01.select;

import static com.ohgiraffers.common.JDBCTemplate.getConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/*
 * service 계층 : 비즈니스 로직을 구현하는 계층
 * 1. 연결객체생성
 * 2. Repository 메소드를 불러 비즈니스 로직을 수행
 * 3. 연결을 닫는다(try-with-resources)
 * */
public class MenuService {

    private MenuRepository menuRepository = new MenuRepository();

    public List<Menu> findAllMenus() {
        try (Connection con = getConnection()) {
            return menuRepository.selectAllMenus(con);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Menu findMenu(int menuCode) {
        try (Connection con = getConnection()) {
            return menuRepository.selectMenuByCode(con, menuCode);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}