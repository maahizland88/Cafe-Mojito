package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.UUID;

import java.util.ArrayList;
import model.CartItem;
import util.DBConnection;

public class OrderController {

    public static boolean saveOrder() {

        ArrayList<CartItem> cart = CartController.getCartList();

        if (cart.isEmpty()) {
            return false;
        }

        String orderSQL = "INSERT INTO orders "
                + "(order_number, subtotal, discount, tax, total_amount, order_status) "
                + "VALUES (?, ?, 0, 0, ?, 'paid')";

        String itemSQL = "INSERT INTO order_items "
                + "(order_id, item_id, item_name, unit_price, quantity, line_total) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        String paymentSQL = "INSERT INTO payments "
                + "(order_id, payment_method, amount, payment_status) "
                + "VALUES (?, 'cash', ?, 'completed')";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            con.setAutoCommit(false);

            try {

                double total = CartController.getTotal();

                // Save order
                PreparedStatement orderPst = con.prepareStatement(
                        orderSQL, Statement.RETURN_GENERATED_KEYS);

                String orderNumber = "ORD-" +
                        UUID.randomUUID().toString().substring(0, 8).toUpperCase();

                orderPst.setString(1, orderNumber);
                orderPst.setDouble(2, total);
                orderPst.setDouble(3, total);

                orderPst.executeUpdate();

                ResultSet keys = orderPst.getGeneratedKeys();

                if (!keys.next()) {
                    con.rollback();
                    return false;
                }

                long orderId = keys.getLong(1);

                // Save order items
                PreparedStatement itemPst = con.prepareStatement(itemSQL);

                for (CartItem cartItem : cart) {

                    itemPst.setLong(1, orderId);
                    itemPst.setInt(2, cartItem.getMenuItem().getId());
                    itemPst.setString(3, cartItem.getMenuItem().getItemName());
                    itemPst.setDouble(4, cartItem.getMenuItem().getPrice());
                    itemPst.setInt(5, cartItem.getQuantity());
                    itemPst.setDouble(6, cartItem.getSubtotal());

                    itemPst.addBatch();
                }

                itemPst.executeBatch();

                // Save cash payment
                PreparedStatement paymentPst = con.prepareStatement(paymentSQL);

                paymentPst.setLong(1, orderId);
                paymentPst.setDouble(2, total);

                paymentPst.executeUpdate();

                con.commit();

                return true;

            } catch (SQLException e) {

                con.rollback();
                System.out.println("Order saving error: " + e.getMessage());

                return false;

            } finally {

                con.setAutoCommit(true);
            }

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
            return false;
        }
    }
}