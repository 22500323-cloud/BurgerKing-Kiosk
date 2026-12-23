package kiosk;

import camp.nextstep.edu.missionutils.Console;

public class HamburgerMenu {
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
            new Menu ("와퍼", 6900),
            new Menu("큐브 스테이크 와퍼", 8900),
            new Menu("콰트로 치즈 와퍼", 7900),
            new Menu("몬스터 와퍼", 9300),
            new Menu("통새우 와퍼", 7900),
            new Menu("블랙바베큐 와퍼", 9300)
    };

}
