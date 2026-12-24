package kiosk;

import java.util.Scanner;

public class Home {
    private Scanner scanner;

    public Home(Scanner scanner) {
        this.scanner = scanner;
    }

    public void printMenu() {
        for (int i = 0; i < menus.length; i++) {
            System.out.println((i + 1) + ". " + menus[i]);
        }
    }

    public int selectMenu() {
        String input = scanner.nextLine();
        int menuNumber = Integer.parseInt(input);

        if (menuNumber < 1 || menuNumber > 5) {
            throw new IllegalArgumentException("번호를 다시 입력하세요");
        }
        return menuNumber;
    }

    private String[] menus = {
            "햄버거",
            "사이드",
            "음료",
            "장바구니",
            "종료"
    };
}