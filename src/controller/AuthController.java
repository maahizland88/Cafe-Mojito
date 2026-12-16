package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import util.DBConnection;

public class AuthController {

    public static boolean login(String username, String password) {

        String sql = "SELECT user_id FROM users "
                   + "WHERE username = ? "
                   + "AND password_hash = SHA2(?, 256) "
                   + "AND is_active = 1";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            return rs.next();

        } catch (SQLException e) {

            System.out.println("Login error: " + e.getMessage());
            return false;
        }
    }
}
