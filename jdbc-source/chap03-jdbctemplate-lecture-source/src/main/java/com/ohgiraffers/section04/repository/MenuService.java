package com.ohgiraffers.section04.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

import com.ohgiraffers.common.DataSourceConfig;

/*
 * service 계층: 연결을 직접 열고 닫지 않는다(JdbcTemplate이 SQL마다 연결을 얻고 닫는다)
 * */
public class MenuService {

    private MenuRepository menuRepository = new MenuRepository(new JdbcTemplate(DataSourceConfig.getDataSource()));

    public List<Menu> findAllMenus() {
        return menuRepository.selectAllMenus();
    }

    public Menu findMenu(int menuCode) {
        return menuRepository.selectMenuByCode(menuCode);
    }

    public int registMenu(Menu menu) {
        return menuRepository.insertMenu(menu);
    }
}