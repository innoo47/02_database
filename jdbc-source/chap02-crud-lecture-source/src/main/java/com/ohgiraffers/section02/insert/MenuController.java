package com.ohgiraffers.section02.insert;

/*
 * controller 계층 : View가 넘긴 값을 확인하고 Service를 부른다
 * */
public class MenuController {

    private MenuService menuService = new MenuService();

    public int registMenu(Menu menu) {

        /* 이름이 비었거나 가격이 0 이하면 등록하지 않고 「등록된 행 없음(0)」을 돌려준다 */
        if (menu.getMenuName().isBlank() || menu.getMenuPrice() <= 0) {
            return 0;
        }
        return menuService.registMenu(menu);
    }
}