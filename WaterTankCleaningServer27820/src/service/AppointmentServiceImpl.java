
/*
 * To change this license header, choose License Headers
 * in Project Properties.
 * To change this template file, choose Tools
 * and open the template in the editor.
 */
package service;

import dao.AppointmentDAO;
import dao.CustomerDAO;
import exception.InvalidInputException;
import exception.RecordNotFoundException;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import model.Appointment;
import model.Customer;

/**
 *
 * @author Mugabo
 */
public class AppointmentServiceImpl extends UnicastRemoteObject
        implements AppointmentService {

    private final AppointmentDAO appointmentDAO;
    private final CustomerDAO customerDAO;

    public AppointmentServiceImpl() throws RemoteException {
        super();
        appointmentDAO = new AppointmentDAO();
        customerDAO = new CustomerDAO();
    }

    // VALIDATE APPOINTMENT INFORMATION
    private void validateAppointment(
            String appointmentDate,
            String appointmentTime,
            String description) throws InvalidInputException {

        if (appointmentDate == null
                || appointmentDate.trim().isEmpty()) {
            throw new InvalidInputException(
                    "Appointment date is required.");
        }

        if (appointmentTime == null
                || appointmentTime.trim().isEmpty()) {
            throw new InvalidInputException(
                    "Appointment time is required.");
        }

        if (description == null || description.trim().isEmpty()) {
            throw new InvalidInputException(
                    "Appointment description is required.");
        }
    }

    // CONVERT DATE AND TIME STRINGS
    private java.util.Date parseDate(
            String value, String pattern)
            throws InvalidInputException {

        try {
            SimpleDateFormat formatter =
                    new SimpleDateFormat(pattern);

            formatter.setLenient(false);

            return formatter.parse(value);

        } catch (ParseException e) {
            throw new InvalidInputException(
                    "Invalid date or time format. Please use "
                    + "yyyy-MM-dd for date and HH:mm for time.");
        }
    }

    // 1. SAVE APPOINTMENT
    @Override
    public String saveAppointment(
            int customerId,
            String appointmentDate,
            String appointmentTime,
            String description) throws RemoteException {

        try {
            if (customerId <= 0) {
                throw new InvalidInputException(
                        "Valid customer ID is required.");
            }

            validateAppointment(
                    appointmentDate, appointmentTime, description);

            Customer customer =
                    customerDAO.getCustomerById(customerId);

            Appointment appointment = new Appointment();

            appointment.setCustomer(customer);
            appointment.setAppointmentDate(
                    parseDate(appointmentDate, "yyyy-MM-dd"));
            appointment.setAppointmentTime(
                    parseDate(appointmentTime, "HH:mm"));
            appointment.setDescription(description);
            appointment.setStatus("PENDING");

            boolean saved =
                    appointmentDAO.saveAppointment(appointment);

            return saved
                    ? "Appointment saved successfully. ID: "
                    + appointment.getAppointmentId()
                    : "Failed to save appointment.";

        } catch (InvalidInputException e) {
            return e.getMessage();

        } catch (RecordNotFoundException e) {
            return e.getMessage();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error saving appointment: " + e.getMessage();
        }
    }

    // 2. GET APPOINTMENT BY ID
    @Override
    public String getAppointmentById(int appointmentId)
            throws RemoteException {

        try {
            Appointment appointment =
                    appointmentDAO.getAppointmentById(appointmentId);

            if (appointment == null) {
                throw new RecordNotFoundException(
                        "Appointment with ID " + appointmentId
                        + " was not found.");
            }

            return "Appointment ID: "
                    + appointment.getAppointmentId()
                    + "\nCustomer: "
                    + appointment.getCustomer().getFullName()
                    + "\nDate: " + appointment.getAppointmentDate()
                    + "\nTime: " + appointment.getAppointmentTime()
                    + "\nStatus: " + appointment.getStatus()
                    + "\nDescription: "
                    + appointment.getDescription();

        } catch (RecordNotFoundException e) {
            return e.getMessage();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error retrieving appointment: " + e.getMessage();
        }
    }

    // 3. GET ALL APPOINTMENTS
    @Override
    public String getAllAppointments() throws RemoteException {

        try {
            List<Appointment> appointments =
                    appointmentDAO.getAllAppointments();

            if (appointments == null || appointments.isEmpty()) {
                return "No appointments found.";
            }

            StringBuilder result = new StringBuilder();

            for (Appointment appointment : appointments) {

                result.append("ID: ")
                        .append(appointment.getAppointmentId())
                        .append(" | Customer ID: ")
                        .append(appointment.getCustomer().getCustomerId())
                        .append(" | Date: ")
                        .append(new SimpleDateFormat("yyyy-MM-dd")
                                .format(appointment.getAppointmentDate()))
                        .append(" | Time: ")
                        .append(new SimpleDateFormat("HH:mm")
                                .format(appointment.getAppointmentTime()))
                        .append(" | Status: ")
                        .append(appointment.getStatus())
                        .append(" | Description: ")
                        .append(appointment.getDescription())
                        .append("\n");
            }

            return result.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error retrieving appointments: " + e.getMessage();
        }
    }

    // 4. UPDATE APPOINTMENT
    @Override
    public String updateAppointment(
            int appointmentId,
            String appointmentDate,
            String appointmentTime,
            String status,
            String description) throws RemoteException {

        try {
            validateAppointment(
                    appointmentDate, appointmentTime, description);

            if (status == null || status.trim().isEmpty()) {
                throw new InvalidInputException(
                        "Appointment status is required.");
            }

            Appointment appointment =
                    appointmentDAO.getAppointmentById(appointmentId);

            if (appointment == null) {
                throw new RecordNotFoundException(
                        "Appointment with ID " + appointmentId
                        + " was not found.");
            }

            appointment.setAppointmentDate(
                    parseDate(appointmentDate, "yyyy-MM-dd"));
            appointment.setAppointmentTime(
                    parseDate(appointmentTime, "HH:mm"));
            appointment.setStatus(status);
            appointment.setDescription(description);

            boolean updated =
                    appointmentDAO.updateAppointment(appointment);

            return updated
                    ? "Appointment updated successfully."
                    : "Failed to update appointment.";

        } catch (InvalidInputException e) {
            return e.getMessage();

        } catch (RecordNotFoundException e) {
            return e.getMessage();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error updating appointment: " + e.getMessage();
        }
    }

    // 5. DELETE APPOINTMENT
    @Override
    public String deleteAppointment(int appointmentId)
            throws RemoteException {

        try {
            boolean deleted =
                    appointmentDAO.deleteAppointment(appointmentId);

            return deleted
                    ? "Appointment deleted successfully."
                    : "Appointment not found or could not be deleted.";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error deleting appointment: " + e.getMessage();
        }
    }
}
