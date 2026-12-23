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
public interface WaterTankService extends Remote {

    String saveWaterTank(
            String tankName,
            double capacityLiters,
            String location,
            String tankType
    ) throws RemoteException;

    String getWaterTankById(int tankId)
            throws RemoteException;

    String getAllWaterTanks()
            throws RemoteException;

    String updateWaterTank(
            int tankId,
            String tankName,
            double capacityLiters,
            String location,
            String tankType
    ) throws RemoteException;

    String deleteWaterTank(int tankId)
            throws RemoteException;
}
