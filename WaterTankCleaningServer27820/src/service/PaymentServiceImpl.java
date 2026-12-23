/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import dao.AppointmentDAO;
import dao.PaymentDAO;
import exception.InvalidInputException;
import exception.RecordNotFoundException;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;
import java.util.List;
import model.Appointment;
import model.Payment;

/**
 *
 * @author Mugabo
 */
public class PaymentServiceImpl extends UnicastRemoteObject
        implements PaymentService {

    private final PaymentDAO paymentDAO;
    private final AppointmentDAO appointmentDAO;

    public PaymentServiceImpl() throws RemoteException {
        super();
        paymentDAO = new PaymentDAO();
        appointmentDAO = new AppointmentDAO();
    }

    // Validate payment information
    private void validatePayment(double amount, String paymentMethod)
            throws InvalidInputException {

        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            throw new InvalidInputException(
                    "Payment amount must be greater than zero.");
        }

        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new InvalidInputException(
                    "Payment method is required.");
        }
    }

    @Override
    public String savePayment(int appointmentId, double amount,
            String paymentMethod) throws RemoteException {

        try {
            if (appointmentId <= 0) {
                throw new InvalidInputException(
                        "Valid appointment ID is required.");
            }

            validatePayment(amount, paymentMethod);

            Appointment appointment =
                    appointmentDAO.getAppointmentById(appointmentId);

            if (appointment == null) {
                throw new RecordNotFoundException(
                        "Appointment not found.");
            }

            Payment payment = new Payment();
            payment.setAppointment(appointment);
            payment.setAmount(amount);
            payment.setPaymentMethod(paymentMethod.trim());
            payment.setPaymentStatus("PENDING");
            payment.setPaymentDate(new Date());

            boolean saved = paymentDAO.savePayment(payment);

            if (saved) {
                return "Payment saved successfully. Payment ID: "
                        + payment.getPaymentId();
            }

            return "Failed to save payment.";

        } catch (InvalidInputException e) {
            return "Validation error: " + e.getMessage();

        } catch (RecordNotFoundException e) {
            return e.getMessage();

        } catch (Exception e) {
            return "Error saving payment: " + e.getMessage();
        }
    }

    @Override
    public String getPaymentById(int paymentId)
            throws RemoteException {

        try {
            if (paymentId <= 0) {
                throw new InvalidInputException(
                        "Valid payment ID is required.");
            }

            Payment payment = paymentDAO.getPaymentById(paymentId);

            if (payment == null) {
                throw new RecordNotFoundException(
                        "Payment not found.");
            }

            return "Payment ID: " + payment.getPaymentId()
                    + "\nAmount: " + payment.getAmount()
                    + "\nMethod: " + payment.getPaymentMethod()
                    + "\nStatus: " + payment.getPaymentStatus()
                    + "\nAppointment ID: "
                    + payment.getAppointment().getAppointmentId();

        } catch (InvalidInputException e) {
            return "Validation error: " + e.getMessage();

        } catch (RecordNotFoundException e) {
            return e.getMessage();

        } catch (Exception e) {
            return "Error retrieving payment: " + e.getMessage();
        }
    }

    @Override
    public String getAllPayments() throws RemoteException {

        try {
            List<Payment> payments = paymentDAO.getAllPayments();

            if (payments == null || payments.isEmpty()) {
                return "No payments found.";
            }

            StringBuilder result = new StringBuilder();

            for (Payment payment : payments) {

                result.append("ID: ")
                        .append(payment.getPaymentId())
                        .append(" | Appointment ID: ")
                        .append(payment.getAppointment().getAppointmentId())
                        .append(" | Amount: ")
                        .append(payment.getAmount())
                        .append(" | Method: ")
                        .append(payment.getPaymentMethod())
                        .append(" | Status: ")
                        .append(payment.getPaymentStatus())
                        .append("\n");
            }

            return result.toString();

        } catch (Exception e) {
            return "Error retrieving payments: " + e.getMessage();
        }
    }

    @Override
    public String updatePayment(int paymentId, double amount,
            String paymentMethod, String paymentStatus)
            throws RemoteException {

        try {
            if (paymentId <= 0) {
                throw new InvalidInputException(
                        "Valid payment ID is required.");
            }

            validatePayment(amount, paymentMethod);

            if (paymentStatus == null || paymentStatus.trim().isEmpty()) {
                throw new InvalidInputException(
                        "Payment status is required.");
            }

            Payment payment = paymentDAO.getPaymentById(paymentId);

            if (payment == null) {
                throw new RecordNotFoundException(
                        "Payment not found.");
            }

            payment.setAmount(amount);
            payment.setPaymentMethod(paymentMethod.trim());
            payment.setPaymentStatus(paymentStatus.trim());

            boolean updated = paymentDAO.updatePayment(payment);

            return updated
                    ? "Payment updated successfully."
                    : "Failed to update payment.";

        } catch (InvalidInputException e) {
            return "Validation error: " + e.getMessage();

        } catch (RecordNotFoundException e) {
            return e.getMessage();

        } catch (Exception e) {
            return "Error updating payment: " + e.getMessage();
        }
    }

    @Override
    public String deletePayment(int paymentId)
            throws RemoteException {

        try {
            if (paymentId <= 0) {
                throw new InvalidInputException(
                        "Valid payment ID is required.");
            }

            Payment payment = paymentDAO.getPaymentById(paymentId);

            if (payment == null) {
                throw new RecordNotFoundException(
                        "Payment not found.");
            }

            boolean deleted = paymentDAO.deletePayment(paymentId);

            return deleted
                    ? "Payment deleted successfully."
                    : "Failed to delete payment.";

        } catch (InvalidInputException e) {
            return "Validation error: " + e.getMessage();

        } catch (RecordNotFoundException e) {
            return e.getMessage();

        } catch (Exception e) {
            return "Error deleting payment: " + e.getMessage();
        }
    }
}