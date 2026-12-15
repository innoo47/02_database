package com.ohgiraffers.menu;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

import com.ohgiraffers.common.DataSourceConfig;

public class MenuService {

    private MenuRepository menuRepository = new MenuRepository(new JdbcTemplate(DataSourceConfig.getDataSource()));

    public List<Menu> findMenusByCategory(int categoryCode) {
        return menuRepository.findByCategory(categoryCode);
    }

    public int registMenu(Menu menu) {
        return menuRepository.insertMenu(menu);
    }
}