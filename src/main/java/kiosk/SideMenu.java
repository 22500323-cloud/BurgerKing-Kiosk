package kiosk;

import camp.nextstep.edu.missionutils.Console;

public class SideMenu {
    public void printMenu(){
        for(int i=0; i<menus.length; i++){
            System.out.println((i + 1) + ". " + menus[i].getMenu()
                    + " (" + menus[i].getPrice() + "원)");
        }
    }
    public int selectMenu() {
        String input = Console.readLine();
        int menuNumber = Integer.parseInt(input);
        if(menuNumber < 0 || menuNumber > 6){
            throw new IllegalArgumentException("번호를 다시 입력하세요");
        }
        return menuNumber;
    }

    public Menu getSelectedMenu(int menuNumber){
        return menus[menuNumber-1];
    }

    private Menu[] menus={
            new Menu ("너겟킹", 2500),
            new Menu("해쉬 브라운", 1800),
            new Menu("치즈스틱", 1200),
            new Menu("어니언링", 2400),
            new Menu("바삭킹", 3000),
            new Menu("감자튀김", 2000)
    };
}
