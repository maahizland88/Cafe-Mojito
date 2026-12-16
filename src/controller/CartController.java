package controller;

import java.util.ArrayList;
import model.CartItem;
import model.MenuItem;

public class CartController {

    private static ArrayList<CartItem> cartList = new ArrayList<>();

    public static ArrayList<CartItem> getCartList() {
        return cartList;
    }

    public static void addToCart(MenuItem menuItem) {

        // Check if item already exists
        for (CartItem item : cartList) {

            if (item.getMenuItem().getId() == menuItem.getId()) {

                item.increaseQuantity();
                return;
            }
        }

        // Item not found, add new one
        cartList.add(new CartItem(menuItem));
    }
    public static void increaseQuantity(CartItem item) {
    item.increaseQuantity();
}
    public static void decreaseQuantity(CartItem item) {

    item.decreaseQuantity();

}
    public static void removeItem(CartItem item) {

    cartList.remove(item);

}
    

    public static double getTotal() {

        double total = 0;

        for (CartItem item : cartList) {
            total += item.getSubtotal();
        }

        return total;
    }

    public static void clearCart() {
        cartList.clear();
    }

}