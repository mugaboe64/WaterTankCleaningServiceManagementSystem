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
public interface AppointmentService extends Remote {

    String saveAppointment(
            int customerId,
            String appointmentDate,
            String appointmentTime,
            String description
    ) throws RemoteException;

    String getAppointmentById(int appointmentId)
            throws RemoteException;

    String getAllAppointments()
            throws RemoteException;

    String updateAppointment(
            int appointmentId,
            String appointmentDate,
            String appointmentTime,
            String status,
            String description
    ) throws RemoteException;

    String deleteAppointment(int appointmentId)
            throws RemoteException;
}
