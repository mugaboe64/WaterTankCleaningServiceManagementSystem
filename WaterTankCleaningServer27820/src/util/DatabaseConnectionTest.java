/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Mugabo
 */
public class DatabaseConnectionTest {


    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5433/27820_water_tank_cleaning_db";
        String username = "postgres";
        String password = "mugabo123";

        try {
            Class.forName("org.postgresql.Driver");

            Connection connection = DriverManager.getConnection(
                    url, username, password
            );

            System.out.println("DATABASE CONNECTED SUCCESSFULLY!");

            connection.close();

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("DATABASE CONNECTION FAILED!");
            e.printStackTrace();
        }
    }
}

    

