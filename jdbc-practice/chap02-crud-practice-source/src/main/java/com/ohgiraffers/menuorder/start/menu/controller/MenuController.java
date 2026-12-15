package com.ohgiraffers.menuorder.start.menu.controller;

import com.ohgiraffers.menuorder.start.menu.dto.Menu;
import com.ohgiraffers.menuorder.start.menu.service.MenuService;

import java.util.List;

public class MenuController {

    private MenuService menuService = new MenuService();

    public List<Menu> findOrderableMenus() {
        return menuService.findOrderableMenus();
    }
}