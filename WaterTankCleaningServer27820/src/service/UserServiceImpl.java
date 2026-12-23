
package service;

import dao.UserDAO;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;
import java.util.List;
import model.User;
import util.PasswordUtil;
import util.OTPUtil;
import util.EmailUtil;

public class UserServiceImpl extends UnicastRemoteObject
        implements UserService {

    private final UserDAO userDAO;

    public UserServiceImpl() throws RemoteException {
        super();
        userDAO = new UserDAO();
    }

    // VALIDATE USER DETAILS
    private String validateUser(
            String fullName,
            String email,
            String role,
            String status) {

        if (fullName == null || fullName.trim().isEmpty()) {
            return "Full name is required.";
        }

        if (email == null || email.trim().isEmpty()
                || !email.trim().matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            return "Please provide a valid email address.";
        }

        if (role == null
                || !(role.trim().equalsIgnoreCase("ADMIN")
                || role.trim().equalsIgnoreCase("STAFF"))) {
            return "Role must be ADMIN or STAFF.";
        }

        if (status != null
                && !(status.trim().equalsIgnoreCase("ACTIVE")
                || status.trim().equalsIgnoreCase("INACTIVE"))) {
            return "Status must be ACTIVE or INACTIVE.";
        }

        return null;
    }

    // REGISTER USER AND SEND OTP
    @Override
    public String registerUser(
            String fullName,
            String username,
            String email,
            String password,
            String role
    ) throws RemoteException {

        try {
            if (fullName == null || fullName.trim().isEmpty()
                    || username == null || username.trim().isEmpty()
                    || password == null || password.length() < 8) {

                return "Full name, username and a password of at least "
                        + "8 characters are required.";
            }

            String validation = validateUser(
                    fullName, email, role, "INACTIVE");

            if (validation != null) {
                return validation;
            }

            User existingUser =
                    userDAO.getUserByUsername(username.trim());

            if (existingUser != null) {
                return "Username already exists.";
            }

            User existingEmail =
                    userDAO.getUserByEmail(email.trim());

            if (existingEmail != null) {
                return "Email address already exists.";
            }

            String otp = OTPUtil.generateOTP();

            User user = new User();

            user.setFullName(fullName.trim());
            user.setUsername(username.trim());
            user.setEmail(email.trim());
            user.setPassword(
                    PasswordUtil.hashPassword(password)
            );
            user.setRole(role.trim().toUpperCase());

            user.setStatus("INACTIVE");
            user.setEmailVerified(false);
            user.setOtpCode(otp);
            user.setOtpExpiry(
                    new Date(System.currentTimeMillis()
                    + 5 * 60 * 1000)
            );

            boolean saved = userDAO.saveUser(user);

            if (!saved) {
                return "Registration failed. Please try again.";
            }

            try {
                EmailUtil.sendOTP(user.getEmail(), otp);

                return "REGISTRATION SUCCESSFUL"
                        + "\nYour account has been created."
                        + "\nAn OTP has been sent to: "
                        + user.getEmail()
                        + "\nPlease verify your email within 5 minutes.";

            } catch (Exception emailError) {

                return "Your account was created, but OTP email "
                        + "could not be sent. Please contact the administrator.";
            }

        } catch (Exception e) {
            return "Registration error: " + e.getMessage();
        }
    }

    // VERIFY EMAIL OTP
    @Override
    public String verifyOTP(
            String email,
            String otp
    ) throws RemoteException {

        try {
            if (email == null || email.trim().isEmpty()
                    || otp == null || otp.trim().isEmpty()) {

                return "Email and OTP are required.";
            }

            User user = userDAO.getUserByEmail(email.trim());

            if (user == null) {
                return "User with this email was not found.";
            }

            if (user.isEmailVerified()) {
                return "Email is already verified.";
            }

            if (user.getOtpCode() == null
                    || user.getOtpExpiry() == null) {

                return "OTP is invalid. Please request a new OTP.";
            }

            if (new Date().after(user.getOtpExpiry())) {
                return "OTP has expired. Please request a new OTP.";
            }

            if (!user.getOtpCode().equals(otp.trim())) {
                return "Incorrect OTP. Please try again.";
            }

            user.setEmailVerified(true);
            user.setStatus("ACTIVE");
            user.setOtpCode(null);
            user.setOtpExpiry(null);

            boolean updated = userDAO.updateUser(user);

            if (updated) {
                return "EMAIL VERIFIED SUCCESSFULLY"
                        + "\nYour account is now active."
                        + "\nYou can now login.";
            }

            return "Email verification failed. Please try again.";

        } catch (Exception e) {
            return "OTP verification error: " + e.getMessage();
        }
    }

    // LOGIN USER
    @Override
    public String loginUser(
            String username,
            String password
    ) throws RemoteException {

        try {
            if (username == null || username.trim().isEmpty()
                    || password == null || password.isEmpty()) {

                return "Username and password are required.";
            }

            User user =
                    userDAO.getUserByUsername(username.trim());

            if (user == null) {
                return "Invalid username or password.";
            }

            if (!user.isEmailVerified()) {
                return "Please verify your email before logging in.";
            }

            if (!"ACTIVE".equalsIgnoreCase(user.getStatus())) {
                return "Your account is not active.";
            }

            boolean validPassword =
                    PasswordUtil.verifyPassword(
                            password,
                            user.getPassword()
                    );

            if (!validPassword) {
                return "Invalid username or password.";
            }

            return "LOGIN SUCCESSFUL"
                    + "\nUser ID: " + user.getUserId()
                    + "\nFull Name: " + user.getFullName()
                    + "\nUsername: " + user.getUsername()
                    + "\nRole: " + user.getRole();

        } catch (Exception e) {
            return "Login error: " + e.getMessage();
        }
    }

    // GET USER BY ID
    @Override
    public String getUserById(int userId)
            throws RemoteException {

        if (userId <= 0) {
            return "Invalid user ID.";
        }

        User user = userDAO.getUserById(userId);

        if (user == null) {
            return "User not found.";
        }

        return formatUser(user);
    }

    // GET ALL USERS
    @Override
    public String getAllUsers()
            throws RemoteException {

        List<User> users = userDAO.getAllUsers();

        if (users == null || users.isEmpty()) {
            return "No users found.";
        }

        StringBuilder result = new StringBuilder();

        for (User user : users) {
            result.append(formatUser(user))
                    .append("\n----------------------\n");
        }

        return result.toString();
    }

    // UPDATE USER
    @Override
    public String updateUser(
            int userId,
            String fullName,
            String email,
            String role,
            String status
    ) throws RemoteException {

        try {
            if (userId <= 0) {
                return "Invalid user ID.";
            }

            String validation = validateUser(
                    fullName, email, role, status);

            if (validation != null) {
                return validation;
            }

            User user = userDAO.getUserById(userId);

            if (user == null) {
                return "User not found.";
            }

            user.setFullName(fullName.trim());
            user.setEmail(email.trim());
            user.setRole(role.trim().toUpperCase());
            user.setStatus(status.trim().toUpperCase());

            boolean updated = userDAO.updateUser(user);

            return updated
                    ? "User updated successfully."
                    : "Failed to update user.";

        } catch (Exception e) {
            return "Update error: " + e.getMessage();
        }
    }

    // DELETE USER
    @Override
    public String deleteUser(int userId)
            throws RemoteException {

        if (userId <= 0) {
            return "Invalid user ID.";
        }

        User user = userDAO.getUserById(userId);

        if (user == null) {
            return "User not found.";
        }

        boolean deleted = userDAO.deleteUser(userId);

        return deleted
                ? "User deleted successfully."
                : "Failed to delete user.";
    }

    // FORMAT USER DETAILS WITHOUT PASSWORD
    private String formatUser(User user) {

        return "User ID: " + user.getUserId()
                + "\nFull Name: " + user.getFullName()
                + "\nUsername: " + user.getUsername()
                + "\nEmail: " + user.getEmail()
                + "\nRole: " + user.getRole()
                + "\nStatus: " + user.getStatus();
    }
}
