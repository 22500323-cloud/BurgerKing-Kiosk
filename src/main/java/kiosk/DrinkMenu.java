package kiosk;

import camp.nextstep.edu.missionutils.Console;

public class DrinkMenu {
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
            new Menu ("코카콜라", 2000),
            new Menu("코카콜라 제로", 2000),
            new Menu("펩시", 2000),
            new Menu("펩시 제로", 2000),
            new Menu("스프라이트", 2000),
            new Menu("스프라이트 제로", 2000)
    };
}
