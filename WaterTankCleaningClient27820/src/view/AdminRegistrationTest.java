/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import java.rmi.Naming;
import javax.swing.JOptionPane;
import service.UserService;

/**
 *
 * @author Mugabo
 */
public class AdminRegistrationTest {

    public static void main(String[] args) {

        try {

            UserService userService = (UserService) Naming.lookup(
                    "rmi://localhost:5001/UserService"
            );

            String fullName = JOptionPane.showInputDialog(
                    "Enter Admin Full Name:"
            );

            String username = JOptionPane.showInputDialog(
                    "Enter Admin Username:"
            );

            String email = JOptionPane.showInputDialog(
                    "Enter Admin Email:"
            );

            String password = JOptionPane.showInputDialog(
                    "Enter Admin Password:"
            );

            if (fullName == null || username == null
                    || email == null || password == null) {
                return;
            }

            String response = userService.registerUser(
                    fullName.trim(),
                    username.trim(),
                    email.trim(),
                    password,
                    "ADMIN"
            );

            JOptionPane.showMessageDialog(
                    null,
                    response,
                    "Admin Registration",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Registration failed: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }
}
