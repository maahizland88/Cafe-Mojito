package util;

import java.sql.Connection;
import java.sql.SQLException;

public class DBTest {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if (con != null) {

            System.out.println("SUCCESS! DATABASE IS CONNECTED.");

            try {
                con.close();
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e.getMessage());
            }

        } else {

            System.out.println("FAILED! DATABASE IS NOT CONNECTED.");

        }
    }
}