
/*
 * To change this license header, choose License Headers
 * in Project Properties.
 * To change this template file, choose Tools
 * and open the template in the editor.
 */
package service;

import dao.WaterTankDAO;
import exception.InvalidInputException;
import exception.RecordNotFoundException;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.WaterTank;

/**
 *
 * @author Mugabo
 */
public class WaterTankServiceImpl extends UnicastRemoteObject
        implements WaterTankService {

    private final WaterTankDAO waterTankDAO;

    public WaterTankServiceImpl() throws RemoteException {
        super();
        waterTankDAO = new WaterTankDAO();
    }

    // VALIDATE WATER TANK INFORMATION
    private void validateWaterTank(
            String tankName,
            double capacityLiters,
            String location,
            String tankType) throws InvalidInputException {

        if (tankName == null || tankName.trim().isEmpty()) {
            throw new InvalidInputException("Tank name is required.");
        }

        if (capacityLiters <= 0) {
            throw new InvalidInputException(
                    "Tank capacity must be greater than zero.");
        }

        if (location == null || location.trim().isEmpty()) {
            throw new InvalidInputException("Location is required.");
        }

        if (tankType == null || tankType.trim().isEmpty()) {
            throw new InvalidInputException("Tank type is required.");
        }
    }

    // 1. SAVE WATER TANK
    @Override
    public String saveWaterTank(
            String tankName,
            double capacityLiters,
            String location,
            String tankType) throws RemoteException {

        try {
            validateWaterTank(
                    tankName, capacityLiters, location, tankType);

            WaterTank tank = new WaterTank();

            tank.setTankName(tankName);
            tank.setCapacityLiters(capacityLiters);
            tank.setLocation(location);
            tank.setTankType(tankType);

            boolean saved = waterTankDAO.saveWaterTank(tank);

            return saved
                    ? "Water tank saved successfully. ID: "
                    + tank.getTankId()
                    : "Failed to save water tank.";

        } catch (InvalidInputException e) {
            return e.getMessage();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error saving water tank: " + e.getMessage();
        }
    }

    // 2. GET WATER TANK BY ID
    @Override
    public String getWaterTankById(int tankId)
            throws RemoteException {

        try {
            WaterTank tank = waterTankDAO.getWaterTankById(tankId);

            if (tank == null) {
                throw new RecordNotFoundException(
                        "Water tank with ID " + tankId + " was not found.");
            }

            return "Tank ID: " + tank.getTankId()
                    + "\nTank Name: " + tank.getTankName()
                    + "\nCapacity: " + tank.getCapacityLiters() + " Liters"
                    + "\nLocation: " + tank.getLocation()
                    + "\nTank Type: " + tank.getTankType();

        } catch (RecordNotFoundException e) {
            return e.getMessage();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error retrieving water tank: " + e.getMessage();
        }
    }

    // 3. GET ALL WATER TANKS
    @Override
    public String getAllWaterTanks() throws RemoteException {

        try {
            List<WaterTank> tanks =
                    waterTankDAO.getAllWaterTanks();

            if (tanks == null || tanks.isEmpty()) {
                return "No water tanks found.";
            }

            StringBuilder result = new StringBuilder();

            for (WaterTank tank : tanks) {
                result.append("ID: ")
                        .append(tank.getTankId())
                        .append(" | Name: ")
                        .append(tank.getTankName())
                        .append(" | Capacity: ")
                        .append(tank.getCapacityLiters())
                        .append(" Liters | Location: ")
                        .append(tank.getLocation())
                        .append(" | Type: ")
                        .append(tank.getTankType())
                        .append("\n");
            }

            return result.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error retrieving water tanks: " + e.getMessage();
        }
    }

    // 4. UPDATE WATER TANK
    @Override
    public String updateWaterTank(
            int tankId,
            String tankName,
            double capacityLiters,
            String location,
            String tankType) throws RemoteException {

        try {
            validateWaterTank(
                    tankName, capacityLiters, location, tankType);

            WaterTank tank = waterTankDAO.getWaterTankById(tankId);

            if (tank == null) {
                throw new RecordNotFoundException(
                        "Water tank with ID " + tankId + " was not found.");
            }

            tank.setTankName(tankName);
            tank.setCapacityLiters(capacityLiters);
            tank.setLocation(location);
            tank.setTankType(tankType);

            boolean updated = waterTankDAO.updateWaterTank(tank);

            return updated
                    ? "Water tank updated successfully."
                    : "Failed to update water tank.";

        } catch (InvalidInputException e) {
            return e.getMessage();

        } catch (RecordNotFoundException e) {
            return e.getMessage();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error updating water tank: " + e.getMessage();
        }
    }

    // 5. DELETE WATER TANK
    @Override
    public String deleteWaterTank(int tankId)
            throws RemoteException {

        try {
            boolean deleted = waterTankDAO.deleteWaterTank(tankId);

            return deleted
                    ? "Water tank deleted successfully."
                    : "Water tank not found or could not be deleted.";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error deleting water tank: " + e.getMessage();
        }
    }
}
