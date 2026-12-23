/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *
 * @author Mugabo
 */
public interface PaymentService extends Remote {

    String savePayment(
            int appointmentId,
            double amount,
            String paymentMethod
    ) throws RemoteException;

    String getPaymentById(int paymentId)
            throws RemoteException;

    String getAllPayments()
            throws RemoteException;

    String updatePayment(
            int paymentId,
            double amount,
            String paymentMethod,
            String paymentStatus
    ) throws RemoteException;

    String deletePayment(int paymentId)
            throws RemoteException;
}
