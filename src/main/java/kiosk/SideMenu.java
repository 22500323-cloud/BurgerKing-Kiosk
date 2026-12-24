
package kiosk;

import java.util.Scanner;

public class SideMenu {
    private Scanner scanner;
    // Application에서 전달받은 Scanner 저장
    public SideMenu(Scanner scanner) {
        this.scanner = scanner;
    }
    // 사이드 메뉴 목록과 가격 출력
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
        // 0번은 홈으로 돌아가기, 메뉴 번호는 1부터 시작
        if (menuNumber < 0 || menuNumber > menus.length) {
            throw new IllegalArgumentException("번호를 다시 입력하세요");
        }
        return menuNumber;
    }
    // 선택한 번호에 해당하는 메뉴 반환
    public Menu getSelectedMenu(int menuNumber) {
        return menus[menuNumber - 1];
    }
    // 사이드 메뉴 데이터
    private Menu[] menus = {
            new Menu("너겟킹", 2500),
            new Menu("해쉬 브라운", 1800),
            new Menu("치즈스틱", 1200),
            new Menu("어니언링", 2400),
            new Menu("바삭킹", 3000),
            new Menu("감자튀김", 2000)
    };
}
