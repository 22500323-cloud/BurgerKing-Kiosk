package kiosk;

import camp.nextstep.edu.missionutils.Console;

public class Home {
    public void printMenu(){
        for(int i=0; i<menus.length; i++){
            System.out.println((i + 1) + ". " + menus[i]);
        }
    }
    public int selectMenu() {
        String input = Console.readLine();
        int menuNumber = Integer.parseInt(input);
        if(menuNumber < 0 || menuNumber > 5){
            throw new IllegalArgumentException("번호를 다시 입력하세요");
        }
        return menuNumber;
    }
    private String[] menus={
            "햄버거",
            "사이드",
            "음료",
            "장바구니",
            "종료"
    };
}
