package model;

public class CartItem {

    private MenuItem menuItem;
    private int quantity;

    public CartItem(MenuItem menuItem) {
        this.menuItem = menuItem;
        this.quantity = 1;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void increaseQuantity() {
        quantity++;
    }
    public void decreaseQuantity() {

    if (quantity > 1) {
        quantity--;
    }

}

    public double getSubtotal() {
        return menuItem.getPrice() * quantity;
    }
}