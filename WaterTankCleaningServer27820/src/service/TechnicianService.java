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
public interface TechnicianService extends Remote {

    String saveTechnician(
            String fullName,
            String phoneNumber,
            String email,
            String specialization,
            String status
    ) throws RemoteException;

    String getTechnicianById(int technicianId)
            throws RemoteException;

    String getAllTechnicians()
            throws RemoteException;

    String updateTechnician(
            int technicianId,
            String fullName,
            String phoneNumber,
            String email,
            String specialization,
            String status
    ) throws RemoteException;

    String deleteTechnician(int technicianId)
            throws RemoteException;
}
