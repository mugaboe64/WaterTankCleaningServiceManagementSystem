
package service;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface UserService extends Remote {

    String registerUser(
            String fullName,
            String username,
            String email,
            String password,
            String role
    ) throws RemoteException;

    String loginUser(
            String username,
            String password
    ) throws RemoteException;

    String verifyOTP(
            String email,
            String otp
    ) throws RemoteException;

    String getUserById(int userId)
            throws RemoteException;

    String getAllUsers()
            throws RemoteException;

    String updateUser(
            int userId,
            String fullName,
            String email,
            String role,
            String status
    ) throws RemoteException;

    String deleteUser(int userId)
            throws RemoteException;
}
