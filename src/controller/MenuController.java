package controller;

import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.MenuItem;
import util.DBConnection;

public class MenuController {

    public static ArrayList<MenuItem> getMenuList() {

        ArrayList<MenuItem> menuList = new ArrayList<>();

        String sql = "SELECT m.item_id, m.item_name, c.category_name, "
                   + "m.price, m.description "
                   + "FROM menu_items m "
                   + "JOIN categories c ON m.category_id = c.category_id "
                   + "WHERE m.is_available = 1 "
                   + "ORDER BY m.item_id";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return menuList;

            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                MenuItem item = new MenuItem(
                    rs.getInt("item_id"),
                    rs.getString("item_name"),
                    rs.getString("category_name"),
                    rs.getDouble("price"),
                    rs.getString("description")
                );

                menuList.add(item);
            }

        } catch (SQLException e) {
            System.out.println("Menu loading error: " + e.getMessage());
        }

        return menuList;
    }

public static boolean addMenuItem(MenuItem item) {

    String sql = "INSERT INTO menu_items "
               + "(item_name, category_id, price, description) "
               + "SELECT ?, category_id, ?, ? FROM categories "
               + "WHERE category_name = ?";

    try (Connection con = DBConnection.getConnection()) {

        if (con == null) {
            return false;
        }

        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, item.getItemName());
        pst.setDouble(2, item.getPrice());
        pst.setString(3, item.getDescription());
        pst.setString(4, item.getCategory());

        int result = pst.executeUpdate();

        return result > 0;

    } catch (SQLException e) {

        System.out.println("Menu insertion error: " + e.getMessage());
        return false;
    }
}

    public static void deleteMenuItem(int index) {

        ArrayList<MenuItem> menuList = getMenuList();

        if (index < 0 || index >= menuList.size()) return;

        int itemId = menuList.get(index).getId();

        String sql = "UPDATE menu_items SET is_available = 0 "
                   + "WHERE item_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, itemId);
            pst.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Menu deletion error: " + e.getMessage());
        }
    }
    public static boolean updateMenuItem(MenuItem item) {

    String sql = "UPDATE menu_items "
               + "SET item_name = ?, "
               + "category_id = (SELECT category_id FROM categories WHERE category_name = ?), "
               + "price = ?, "
               + "description = ? "
               + "WHERE item_id = ?";

    try (Connection con = DBConnection.getConnection()) {

        if (con == null) {
            return false;
        }

        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, item.getItemName());
        pst.setString(2, item.getCategory());
        pst.setDouble(3, item.getPrice());
        pst.setString(4, item.getDescription());
        pst.setInt(5, item.getId());

        int result = pst.executeUpdate();

        return result > 0;

    } catch (SQLException e) {

        System.out.println("Menu update error: " + e.getMessage());
        return false;
    }
}
}