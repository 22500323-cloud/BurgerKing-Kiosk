package kiosk;

public class Quantity {
    private Menu menu;
    private int quantity;

    public Menu getMenu() {
        return menu;
    }

    public Quantity(Menu menu, int quantity) {
        this.menu = menu;
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity){
        this.quantity=quantity;
    }
}
