package com.inventory.test;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestTB {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/inventorydb?allowPublicKeyRetrieval=true&useSSL=false";
        String user = "root";
        String pass = "NewStrongPassword@123";  // replace with your actual MySQL password

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            if (con != null) {
                System.out.println("✅ Database connected successfully!");
            } else {
                System.out.println("❌ Connection failed!");
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
