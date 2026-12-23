package kiosk;

import java.util.ArrayList;

public class Basket {
    private ArrayList<Quantity> menus = new ArrayList<>();
    public void addMenu(Quantity quantity){
        for (int i = 0; i < menus.size(); i++){
            if (menus.get(i).getMenu().getMenu()
                    .equals(quantity.getMenu().getMenu())) {
                int totalQuantity = menus.get(i).getQuantity()
                        + quantity.getQuantity();
                if (totalQuantity > 50) {
                    throw new IllegalArgumentException("메뉴는 최대 50개까지 담을 수 있습니다.");
                }
                menus.get(i).setQuantity(
                        menus.get(i).getQuantity() + quantity.getQuantity()
                );
                return;
            }
        }
        if (quantity.getQuantity() > 50) {
            throw new IllegalArgumentException("메뉴는 최대 50개까지 담을 수 있습니다.");
        }
        menus.add(quantity);
    }
    public void printBasket(){
        for(int i=0; i<menus.size(); i++){
            System.out.println(menus.get(i).getMenu().getMenu());
            System.out.println(menus.get(i).getMenu().getPrice());
            System.out.println(menus.get(i).getQuantity());
        }
    }

    public int getTotalPrice(){
        int totalPrice = 0;
        for(int i=0; i<menus.size() ;i++){
            totalPrice += menus.get(i).getMenu().getPrice()
                    * menus.get(i).getQuantity();
        }
        return totalPrice;
    }

    public void changeQuantity(int menuNumber, int newQuantity) {
        if (newQuantity < 1 || newQuantity > 50) {
            throw new IllegalArgumentException("수량은 1~50개까지 입력할 수 있습니다.");
        }
        if (menuNumber < 1 || menuNumber > menus.size()) {
            throw new IllegalArgumentException("잘못된 번호입니다.");
        }

        for (int i = 0; i < menus.size(); i++) {
            if (menuNumber - 1 == i) {
                menus.get(i).setQuantity(newQuantity);
                return;
            }
        }
    }
        public void removeMenu(int menuNumber) {
            if (menuNumber < 1 || menuNumber > menus.size()) {
                throw new IllegalArgumentException("잘못된 번호입니다.");
            }
            menus.remove(menuNumber - 1);
        }
}