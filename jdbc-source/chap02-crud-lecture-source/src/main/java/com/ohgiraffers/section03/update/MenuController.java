package com.ohgiraffers.section03.update;

public class MenuController {

    private MenuService menuService = new MenuService();

    public int modifyMenu(Menu menu) {

        /* 이름이 비었거나 가격이 0 이하면 수정하지 않고 「바뀐 행 없음(0)」을 돌려준다 */
        if (menu.getMenuName().isBlank() || menu.getMenuPrice() <= 0) {
            return 0;
        }
        return menuService.modifyMenu(menu);
    }
}