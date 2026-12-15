package com.ohgiraffers.section04.delete;

public class MenuController {

    private MenuService menuService = new MenuService();

    public int removeMenu(String menuCode) {

        /* 숫자로 바꿀 수 없는 값이면 삭제하지 않고 「지운 행 없음(0)」을 돌려준다 */
        int code;
        try {
            code = Integer.parseInt(menuCode);
        } catch (NumberFormatException e) {
            return 0;
        }
        return menuService.removeMenu(code);
    }
}