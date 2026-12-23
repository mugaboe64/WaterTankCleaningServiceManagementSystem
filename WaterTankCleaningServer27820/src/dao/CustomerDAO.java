
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import exception.RecordNotFoundException;
import exception.DuplicateRecordException;
import java.util.List;
import model.Customer;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

/**
 *
 * @author Mugabo
 */
public class CustomerDAO {

    // 1. CHECK DUPLICATE CUSTOMER
    private void checkDuplicateCustomer(
            Session session,
            Customer customer,
            int customerId) throws DuplicateRecordException {

        List<Customer> customers = session.createQuery(
                "FROM Customer WHERE (phoneNumber = :phone "
                + "OR email = :email)",
                Customer.class
        )
                .setParameter("phone", customer.getPhoneNumber())
                .setParameter("email", customer.getEmail())
                .list();

        for (Customer existing : customers) {
            if (existing.getCustomerId() != customerId) {
                throw new DuplicateRecordException(
                        "Phone number or email already exists."
                );
            }
        }
    }

    // 2. SAVE CUSTOMER
    public boolean saveCustomer(Customer customer)
            throws DuplicateRecordException {

        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            checkDuplicateCustomer(session, customer, 0);

            session.save(customer);

            transaction.commit();
            return true;

        } catch (DuplicateRecordException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw e;

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    // 3. GET CUSTOMER BY ID
    public Customer getCustomerById(int customerId)
            throws RecordNotFoundException {

        Session session = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();

            Customer customer = session.get(Customer.class, customerId);

            if (customer == null) {
                throw new RecordNotFoundException(
                        "Customer with ID " + customerId + " was not found."
                );
            }

            return customer;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    // 4. GET ALL CUSTOMERS
    public List<Customer> getAllCustomers() {
        Session session = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();

            return session.createQuery(
                    "FROM Customer", Customer.class
            ).list();

        } catch (Exception e) {
            e.printStackTrace();
            return null;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    // 5. UPDATE CUSTOMER
    public boolean updateCustomer(Customer customer)
            throws DuplicateRecordException {

        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            checkDuplicateCustomer(
                    session,
                    customer,
                    customer.getCustomerId()
            );

            session.merge(customer);

            transaction.commit();
            return true;

        } catch (DuplicateRecordException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw e;

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    // 6. DELETE CUSTOMER
    public boolean deleteCustomer(int customerId) {
        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            Customer customer = session.get(Customer.class, customerId);

            if (customer == null) {
                transaction.rollback();
                return false;
            }

            session.delete(customer);

            transaction.commit();
            return true;

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
}
