/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package client;

import java.rmi.Naming;
import service.CustomerService;

/**
 *
 * @author Mugabo
 */
public class RmiClientTest {

    public static void main(String[] args) {

        try {
            System.out.println("Connecting to RMI Server...");

            CustomerService customerService =
                    (CustomerService) Naming.lookup(
                            "rmi://localhost:5001/CustomerService"
                    );

            System.out.println("CLIENT CONNECTED SUCCESSFULLY!");

            System.out.println("\nTesting Customer Service:");

            String result =
                    customerService.getAllCustomers();

            System.out.println(result);

        } catch (Exception e) {

            System.err.println("CLIENT CONNECTION FAILED:");
            e.printStackTrace();
        }
    }
}
