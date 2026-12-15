package com.ohgiraffers.menu;

import java.util.List;

public class MenuController {

    private MenuService menuService = new MenuService();

    public List<Menu> findMenusByCategory(String categoryCode) {
        // String categoryCode를 int로 parsing하기
        int code;
        try {
            code = Integer.parseInt(categoryCode);
        } catch (NumberFormatException e) {
            return null;
        }

        // service로 넘기고 메뉴 목록을 반환받기
        return menuService.findMenusByCategory(code);
    }

    public int registMenu(Menu menu) {
        if(menu.getMenuName().isBlank() || menu.getMenuPrice() <= 0) {
            return 0;
        }
        return menuService.registMenu(menu);
    }

}
