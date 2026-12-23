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
public interface CustomerService extends Remote {
   

    String saveCustomer(
            String fullName,
            String phoneNumber,
            String email,
            String address
    ) throws RemoteException;

    String getCustomerById(int customerId)
            throws RemoteException;

    String getAllCustomers()
            throws RemoteException;

    String updateCustomer(
            int customerId,
            String fullName,
            String phoneNumber,
            String email,
            String address
    ) throws RemoteException;

    String deleteCustomer(int customerId)
            throws RemoteException;
}
