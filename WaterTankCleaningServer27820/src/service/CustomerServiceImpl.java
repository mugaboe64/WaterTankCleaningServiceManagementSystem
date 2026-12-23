
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import dao.CustomerDAO;
import exception.InvalidInputException;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Customer;

/**
 *
 * @author Mugabo
 */
public class CustomerServiceImpl extends UnicastRemoteObject
        implements CustomerService {

    private final CustomerDAO customerDAO;

    public CustomerServiceImpl() throws RemoteException {
        super();
        customerDAO = new CustomerDAO();
    }

    // Validate customer information
    private void validateCustomer(
            String fullName,
            String phoneNumber,
            String email,
            String address) throws InvalidInputException {

        if (fullName == null || fullName.trim().isEmpty()) {
            throw new InvalidInputException("Full name is required.");
        }

        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new InvalidInputException("Phone number is required.");
        }

        if (email == null || !email.contains("@")) {
            throw new InvalidInputException("Valid email is required.");
        }

        if (address == null || address.trim().isEmpty()) {
            throw new InvalidInputException("Address is required.");
        }
    }

    @Override
    public String saveCustomer(
            String fullName,
            String phoneNumber,
            String email,
            String address) throws RemoteException {

        try {
            validateCustomer(fullName, phoneNumber, email, address);

            Customer customer = new Customer();

            customer.setFullName(fullName);
            customer.setPhoneNumber(phoneNumber);
            customer.setEmail(email);
            customer.setAddress(address);

            boolean saved = customerDAO.saveCustomer(customer);

            return saved
                    ? "Customer saved successfully. ID: "
                    + customer.getCustomerId()
                    : "Failed to save customer.";

      } catch (exception.DuplicateRecordException e) {
    return e.getMessage();

     } catch (Exception e) {
    e.printStackTrace();
    return "Error saving customer: " + e.getMessage();
}
    }

    @Override
public String getCustomerById(int customerId)
        throws RemoteException {

    try {
        Customer customer =
                customerDAO.getCustomerById(customerId);

        return "Customer ID: " + customer.getCustomerId()
                + "\nFull Name: " + customer.getFullName()
                + "\nPhone: " + customer.getPhoneNumber()
                + "\nEmail: " + customer.getEmail()
                + "\nAddress: " + customer.getAddress();

    } catch (exception.RecordNotFoundException e) {
        return e.getMessage();

    } catch (Exception e) {
        e.printStackTrace();
        return "Error retrieving customer: " + e.getMessage();
    }
}

    @Override
    public String getAllCustomers() throws RemoteException {

        try {
            List<Customer> customers =
                    customerDAO.getAllCustomers();

            if (customers == null || customers.isEmpty()) {
                return "No customers found.";
            }

            StringBuilder result = new StringBuilder();

            for (Customer customer : customers) {

                result.append("ID: ")
                        .append(customer.getCustomerId())
                        .append(" | Name: ")
                        .append(customer.getFullName())
                        .append(" | Phone: ")
                        .append(customer.getPhoneNumber())
                        .append(" | Email: ")
                        .append(customer.getEmail())
                        .append(" | Address: ")
                        .append(customer.getAddress())
                        .append("\n");
            }

            return result.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error retrieving customers: " + e.getMessage();
        }
    }

    @Override
    public String updateCustomer(
            int customerId,
            String fullName,
            String phoneNumber,
            String email,
            String address) throws RemoteException {

        try {
            validateCustomer(fullName, phoneNumber, email, address);

            Customer customer =
                    customerDAO.getCustomerById(customerId);

            if (customer == null) {
                return "Customer not found.";
            }

            customer.setFullName(fullName);
            customer.setPhoneNumber(phoneNumber);
            customer.setEmail(email);
            customer.setAddress(address);

            boolean updated = customerDAO.updateCustomer(customer);

            return updated
                    ? "Customer updated successfully."
                    : "Failed to update customer.";
} catch (exception.DuplicateRecordException e) {
    return e.getMessage();

} catch (Exception e) {
    e.printStackTrace();
    return "Error updating customer: " + e.getMessage();
}
    }

    @Override
    public String deleteCustomer(int customerId)
            throws RemoteException {

        try {
            boolean deleted =
                    customerDAO.deleteCustomer(customerId);

            return deleted
                    ? "Customer deleted successfully."
                    : "Customer not found or could not be deleted.";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error deleting customer: " + e.getMessage();
        }
    }
}
