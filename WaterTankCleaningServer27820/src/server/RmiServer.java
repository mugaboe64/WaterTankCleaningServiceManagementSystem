/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package server;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import service.AppointmentServiceImpl;
import service.CustomerServiceImpl;
import service.PaymentServiceImpl;
import service.TechnicianServiceImpl;
import service.UserServiceImpl;
import service.WaterTankServiceImpl;
import util.HibernateUtil;

/**
 *
 * @author Mugabo
 */
public class RmiServer {

    private static final int PORT = 5001;

    public static void main(String[] args) {

        try {
            System.out.println("Starting Water Tank Cleaning RMI Server...");

            // Configure RMI host for local testing
            System.setProperty(
                    "java.rmi.server.hostname",
                    "localhost"
            );

            // Initialize Hibernate
            HibernateUtil.getSessionFactory();

            System.out.println("Hibernate initialized successfully.");

            // Create RMI Registry
            Registry registry =
                    LocateRegistry.createRegistry(PORT);

            System.out.println(
                    "RMI Registry started on port " + PORT
            );

            // Register Customer Service
            Naming.rebind(
                    "rmi://localhost:" + PORT + "/CustomerService",
                    new CustomerServiceImpl()
            );

            // Register Water Tank Service
            Naming.rebind(
                    "rmi://localhost:" + PORT + "/WaterTankService",
                    new WaterTankServiceImpl()
            );

            // Register Technician Service
            Naming.rebind(
                    "rmi://localhost:" + PORT + "/TechnicianService",
                    new TechnicianServiceImpl()
            );

            // Register Appointment Service
            Naming.rebind(
                    "rmi://localhost:" + PORT + "/AppointmentService",
                    new AppointmentServiceImpl()
            );

            // Register Payment Service
            Naming.rebind(
                    "rmi://localhost:" + PORT + "/PaymentService",
                    new PaymentServiceImpl()
            );

            // Register User Service
            Naming.rebind(
                    "rmi://localhost:" + PORT + "/UserService",
                    new UserServiceImpl()
            );

            System.out.println("------------------------------------");
            System.out.println("WATER TANK CLEANING RMI SERVER READY");
            System.out.println("------------------------------------");
            System.out.println("Port: " + PORT);
            System.out.println("Services registered: 6");
            System.out.println("Waiting for client connections...");

            // Close Hibernate when server shuts down
            Runtime.getRuntime().addShutdownHook(
                    new Thread(() -> {
                        System.out.println(
                                "Shutting down RMI Server..."
                        );
                        HibernateUtil.shutdown();
                    })
            );

        } catch (Exception e) {

            System.err.println("RMI SERVER STARTUP FAILED:");
            e.printStackTrace();
        }
    }
}
