package kiosk;

import java.util.Scanner;

public class DrinkMenu {
    private Scanner scanner;

    // Application에서 전달받은 Scanner 저장
    public DrinkMenu(Scanner scanner) {
        this.scanner = scanner;
    }
    // 음료 메뉴 목록과 가격 출력
    public void printMenu() {
        for (int i = 0; i < menus.length; i++) {
            System.out.println((i + 1) + ". " + menus[i].getMenu()
                    + " (" + menus[i].getPrice() + "원)");
        }
    }
    // 사용자에게 메뉴 번호 입력받기
    public int selectMenu() {
        String input = scanner.nextLine();
        int menuNumber = Integer.parseInt(input);
        // 0번은 홈으로 돌아가기
        if (menuNumber < 0 || menuNumber > menus.length) {
            throw new IllegalArgumentException("번호를 다시 입력하세요");
        }
        return menuNumber;
    }
    // 선택한 번호에 해당하는 메뉴 반환
    public Menu getSelectedMenu(int menuNumber) {
        return menus[menuNumber - 1];
    }
    // 음료 메뉴 데이터
    private Menu[] menus = {
            new Menu("코카콜라", 2000),
            new Menu("코카콜라 제로", 2000),
            new Menu("펩시", 2000),
            new Menu("펩시 제로", 2000),
            new Menu("스프라이트", 2000),
            new Menu("스프라이트 제로", 2000)
    };
}
