
/*
 * To change this license header, choose License Headers
 * in Project Properties.
 * To change this template file, choose Tools
 * and open the template in the editor.
 */
package service;

import dao.TechnicianDAO;
import exception.InvalidInputException;
import exception.RecordNotFoundException;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Technician;

/**
 *
 * @author Mugabo
 */
public class TechnicianServiceImpl extends UnicastRemoteObject
        implements TechnicianService {

    private final TechnicianDAO technicianDAO;

    public TechnicianServiceImpl() throws RemoteException {
        super();
        technicianDAO = new TechnicianDAO();
    }

    // VALIDATE TECHNICIAN INFORMATION
    private void validateTechnician(
            String fullName,
            String phoneNumber,
            String email,
            String specialization,
            String status) throws InvalidInputException {

        if (fullName == null || fullName.trim().isEmpty()) {
            throw new InvalidInputException("Full name is required.");
        }

        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new InvalidInputException("Phone number is required.");
        }

        if (email == null || !email.contains("@")) {
            throw new InvalidInputException("Valid email is required.");
        }

        if (specialization == null || specialization.trim().isEmpty()) {
            throw new InvalidInputException("Specialization is required.");
        }

        if (status == null || status.trim().isEmpty()) {
            throw new InvalidInputException("Status is required.");
        }
    }

    // 1. SAVE TECHNICIAN
    @Override
    public String saveTechnician(
            String fullName,
            String phoneNumber,
            String email,
            String specialization,
            String status) throws RemoteException {

        try {
            validateTechnician(
                    fullName, phoneNumber, email, specialization, status);

            Technician technician = new Technician();

            technician.setFullName(fullName);
            technician.setPhoneNumber(phoneNumber);
            technician.setEmail(email);
            technician.setSpecialization(specialization);
            technician.setStatus(status);

            boolean saved = technicianDAO.saveTechnician(technician);

            return saved
                    ? "Technician saved successfully. ID: "
                    + technician.getTechnicianId()
                    : "Failed to save technician.";

        } catch (InvalidInputException e) {
            return e.getMessage();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error saving technician: " + e.getMessage();
        }
    }

    // 2. GET TECHNICIAN BY ID
    @Override
    public String getTechnicianById(int technicianId)
            throws RemoteException {

        try {
            Technician technician =
                    technicianDAO.getTechnicianById(technicianId);

            if (technician == null) {
                throw new RecordNotFoundException(
                        "Technician with ID " + technicianId
                        + " was not found.");
            }

            return "Technician ID: " + technician.getTechnicianId()
                    + "\nFull Name: " + technician.getFullName()
                    + "\nPhone: " + technician.getPhoneNumber()
                    + "\nEmail: " + technician.getEmail()
                    + "\nSpecialization: " + technician.getSpecialization()
                    + "\nStatus: " + technician.getStatus();

        } catch (RecordNotFoundException e) {
            return e.getMessage();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error retrieving technician: " + e.getMessage();
        }
    }

    // 3. GET ALL TECHNICIANS
    @Override
    public String getAllTechnicians() throws RemoteException {

        try {
            List<Technician> technicians =
                    technicianDAO.getAllTechnicians();

            if (technicians == null || technicians.isEmpty()) {
                return "No technicians found.";
            }

            StringBuilder result = new StringBuilder();

            for (Technician technician : technicians) {
                result.append("ID: ")
                        .append(technician.getTechnicianId())
                        .append(" | Name: ")
                        .append(technician.getFullName())
                        .append(" | Phone: ")
                        .append(technician.getPhoneNumber())
                        .append(" | Email: ")
                        .append(technician.getEmail())
                        .append(" | Specialization: ")
                        .append(technician.getSpecialization())
                        .append(" | Status: ")
                        .append(technician.getStatus())
                        .append("\n");
            }

            return result.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error retrieving technicians: " + e.getMessage();
        }
    }

    // 4. UPDATE TECHNICIAN
    @Override
    public String updateTechnician(
            int technicianId,
            String fullName,
            String phoneNumber,
            String email,
            String specialization,
            String status) throws RemoteException {

        try {
            validateTechnician(
                    fullName, phoneNumber, email, specialization, status);

            Technician technician =
                    technicianDAO.getTechnicianById(technicianId);

            if (technician == null) {
                throw new RecordNotFoundException(
                        "Technician with ID " + technicianId
                        + " was not found.");
            }

            technician.setFullName(fullName);
            technician.setPhoneNumber(phoneNumber);
            technician.setEmail(email);
            technician.setSpecialization(specialization);
            technician.setStatus(status);

            boolean updated =
                    technicianDAO.updateTechnician(technician);

            return updated
                    ? "Technician updated successfully."
                    : "Failed to update technician.";

        } catch (InvalidInputException e) {
            return e.getMessage();

        } catch (RecordNotFoundException e) {
            return e.getMessage();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error updating technician: " + e.getMessage();
        }
    }

    // 5. DELETE TECHNICIAN
    @Override
    public String deleteTechnician(int technicianId)
            throws RemoteException {

        try {
            boolean deleted =
                    technicianDAO.deleteTechnician(technicianId);

            return deleted
                    ? "Technician deleted successfully."
                    : "Technician not found or could not be deleted.";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error deleting technician: " + e.getMessage();
        }
    }
}
