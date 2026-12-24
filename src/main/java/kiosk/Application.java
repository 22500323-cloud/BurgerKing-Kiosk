package kiosk;

import java.util.Scanner;

public class Application {
    private Scanner scanner = new Scanner(System.in);
    private Basket basket = new Basket();

    public static void main(String[] args) {
        Application application = new Application();
        Home home = new Home(application.scanner);
        // 프로그램이 종료될 때까지 홈 화면 반복
        while (true) {
            home.printMenu();
            int menuNumber = home.selectMenu();
            // 햄버거 메뉴 선택
            if (menuNumber == 1) {
                HamburgerMenu hamburgerMenu = new HamburgerMenu(application.scanner);
                hamburgerMenu.printMenu();
                int selectedNumber = hamburgerMenu.selectMenu();
                // 0번은 홈으로 돌아가기
                if (selectedNumber == 0) {
                    continue;
                }
                // 선택한 메뉴를 장바구니에 추가
                Menu selectedMenu = hamburgerMenu.getSelectedMenu(selectedNumber);
                application.basket.addMenu(new Quantity(selectedMenu, 1));
                System.out.println("장바구니에 담겼습니다.");
                // 사이드 메뉴 선택
            } else if (menuNumber == 2) {
                SideMenu sideMenu = new SideMenu(application.scanner);
                sideMenu.printMenu();
                int selectedNumber = sideMenu.selectMenu();
                if (selectedNumber == 0) {
                    continue;
                }
                Menu selectedMenu = sideMenu.getSelectedMenu(selectedNumber);
                application.basket.addMenu(new Quantity(selectedMenu, 1));
                System.out.println("장바구니에 담겼습니다.");
                // 음료 메뉴 선택
            } else if (menuNumber == 3) {
                DrinkMenu drinkMenu = new DrinkMenu(application.scanner);
                drinkMenu.printMenu();
                int selectedNumber = drinkMenu.selectMenu();
                if (selectedNumber == 0) {
                    continue;
                }
                Menu selectedMenu = drinkMenu.getSelectedMenu(selectedNumber);
                application.basket.addMenu(new Quantity(selectedMenu, 1));
                System.out.println("장바구니에 담겼습니다.");
                // 장바구니 화면 이동
            } else if (menuNumber == 4) {
                application.handleBasket();
                // 프로그램 종료
            } else if (menuNumber == 5) {
                System.out.println("프로그램을 종료합니다.");
                break;
            }
        }
    }
    // 장바구니 기능 처리
    public void handleBasket() {
        while (true) {
            basket.printBasket();
            System.out.println("총 주문 금액: " + basket.getTotalPrice() + "원");
            System.out.println("1. 주문하기");
            System.out.println("2. 수량 변경하기");
            System.out.println("3. 삭제하기");
            System.out.println("0. 홈으로");
            String input = scanner.nextLine();
            int menuNumber = Integer.parseInt(input);
            if (menuNumber == 1) {
                System.out.println("주문이 완료되었습니다.");
                System.exit(0);
            } else if (menuNumber == 2) {
                System.out.println("수량을 변경할 메뉴 번호를 입력하세요:");
                String itemInput = scanner.nextLine();
                int itemNumber = Integer.parseInt(itemInput);
                System.out.println("변경할 수량을 입력하세요:");
                String quantityInput = scanner.nextLine();
                int newQuantity = Integer.parseInt(quantityInput);
                basket.changeQuantity(itemNumber, newQuantity);
                System.out.println("수량이 변경되었습니다.");
            } else if (menuNumber == 3) {
                System.out.println("삭제할 메뉴 번호를 입력하세요:");
                String deleteInput = scanner.nextLine();
                int newDelete = Integer.parseInt(deleteInput);
                System.out.println("정말 삭제하시겠습니까?");
                System.out.println("0: 취소, 1: 삭제");
                String confirmInput = scanner.nextLine();
                int deleteNumber = Integer.parseInt(confirmInput);
                if (deleteNumber == 0) {
                    System.out.println("취소되었습니다.");
                    return;
                } else if (deleteNumber == 1) {
                    basket.removeMenu(newDelete);
                    System.out.println("메뉴가 삭제되었습니다.");

                } else {
                    throw new IllegalArgumentException("잘못된 번호입니다.");
                }
            } else if (menuNumber == 0) {
                return;

            } else {
                throw new IllegalArgumentException("잘못된 번호입니다.");
            }
        }
    }
}
