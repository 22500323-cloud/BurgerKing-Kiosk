package kiosk;

import java.util.ArrayList;

public class Basket {
    private ArrayList<Menu> menus = new ArrayList<>();
    public void addMenu(Menu menu){
        menus.add(menu);
    }
    public void printBasket(){
        for(int i=0; i<menus.size(); i++){
            System.out.println(menus.get(i).getMenu());
            System.out.println(menus.get(i).getPrice());
        }
    }

    public int getTotalPrice(){
        int totalPrice = 0;
        for(int i=0; i<menus.size() ;i++){
            totalPrice+=menus.get(i).getPrice();
        }
        return totalPrice;
    }
}
