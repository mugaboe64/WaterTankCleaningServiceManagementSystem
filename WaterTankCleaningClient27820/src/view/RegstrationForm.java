
package view;

import java.rmi.Naming;
import javax.swing.JOptionPane;
import service.UserService;

public class RegstrationForm extends javax.swing.JFrame {

    private UserService userService;

    public RegstrationForm() {
        initComponents();
        setTitle("User Registration");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        connectToServer();
    }

    private void connectToServer() {
        try {
            userService = (UserService) Naming.lookup(
                    "rmi://localhost:5001/UserService"
            );
        } catch (Exception e) {
            userService = null;
            JOptionPane.showMessageDialog(
                    this,
                    "RMI Server connection failed!\n" + e.getMessage(),
                    "Connection Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void btnRegisterActionPerformed(
            java.awt.event.ActionEvent evt) {

        try {
            if (userService == null) {
                JOptionPane.showMessageDialog(
                        this, "Server is not connected!"
                );
                return;
            }

            String fullName = txtFullName.getText().trim();
            String username = txtUsername.getText().trim();
            String email = txtEmail.getText().trim();
            String password = new String(txtPassword.getPassword());

            String role = cmbRole.getSelectedItem()
                    .toString().replace("-", "").trim();

            if (fullName.isEmpty() || username.isEmpty()
                    || email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Please fill in all fields!"
                );
                return;
            }

            if (password.length() < 8) {
                JOptionPane.showMessageDialog(
                        this,
                        "Password must contain at least 8 characters!"
                );
                return;
            }

            String response = userService.registerUser(
                    fullName, username, email, password, role
            );

            JOptionPane.showMessageDialog(this, response);

            if (response != null
                    && response.toLowerCase().contains("success")) {

                OTPVerificationForm otpForm =
                        new OTPVerificationForm();

                otpForm.setVisible(true);
                dispose();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Registration Error: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            e.printStackTrace();
        }
    }

    private void btnClearActionPerformed(
            java.awt.event.ActionEvent evt) {

        txtFullName.setText("");
        txtUsername.setText("");
        txtEmail.setText("");
        txtPassword.setText("");
        cmbRole.setSelectedIndex(0);
        txtFullName.requestFocus();
    }

    private void initComponents() {

        lblFormTitle = new javax.swing.JLabel();
        lblFullName = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        lblDescription = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();

        txtFullName = new javax.swing.JTextField();
        txtUsername = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtPassword = new javax.swing.JPasswordField();

        cmbRole = new javax.swing.JComboBox<>(
                new String[]{"ADMIN", "STAFF"}
        );

        btnRegister = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();

        setDefaultCloseOperation(
                javax.swing.WindowConstants.DISPOSE_ON_CLOSE
        );

        lblFormTitle.setFont(new java.awt.Font("Arial", 1, 24));
        lblFormTitle.setForeground(new java.awt.Color(23, 54, 93));
        lblFormTitle.setText("USER REGISTRATION");

        lblFullName.setText("Full Name:");
        lblUsername.setText("Username:");
        lblEmail.setText("Email Address:");
        lblDescription.setText("Password:");
        lblStatus.setText("Role:");

        btnRegister.setText("REGISTER");
        btnRegister.addActionListener(
                evt -> btnRegisterActionPerformed(evt)
        );

        btnClear.setText("CLEAR");
        btnClear.addActionListener(
                evt -> btnClearActionPerformed(evt)
        );

        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setBorder(
                javax.swing.BorderFactory.createTitledBorder(
                        "Registration Details"
                )
        );

        javax.swing.GroupLayout panelLayout =
                new javax.swing.GroupLayout(panel);

        panel.setLayout(panelLayout);

        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addGroup(panelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelLayout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.LEADING
                )
                    .addComponent(lblFullName)
                    .addComponent(lblUsername)
                    .addComponent(lblEmail)
                    .addComponent(lblDescription)
                    .addComponent(lblStatus))
                .addGap(20)
                .addGroup(panelLayout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.LEADING,
                    false
                )
                    .addComponent(txtFullName, 220, 220, 220)
                    .addComponent(txtUsername, 220, 220, 220)
                    .addComponent(txtEmail, 220, 220, 220)
                    .addComponent(txtPassword, 220, 220, 220)
                    .addComponent(cmbRole, 220, 220, 220))
                .addContainerGap(20, Short.MAX_VALUE))
            .addGroup(panelLayout.createSequentialGroup()
                .addGap(60)
                .addComponent(btnRegister)
                .addGap(30)
                .addComponent(btnClear)
                .addContainerGap(40, Short.MAX_VALUE))
        );

        panelLayout.setVerticalGroup(
            panelLayout.createSequentialGroup()
                .addGap(20)
                .addGroup(panelLayout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.BASELINE
                )
                    .addComponent(lblFullName)
                    .addComponent(txtFullName,
                        javax.swing.GroupLayout.PREFERRED_SIZE,
                        javax.swing.GroupLayout.DEFAULT_SIZE,
                        javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15)
                .addGroup(panelLayout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.BASELINE
                )
                    .addComponent(lblUsername)
                    .addComponent(txtUsername,
                        javax.swing.GroupLayout.PREFERRED_SIZE,
                        javax.swing.GroupLayout.DEFAULT_SIZE,
                        javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15)
                .addGroup(panelLayout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.BASELINE
                )
                    .addComponent(lblEmail)
                    .addComponent(txtEmail,
                        javax.swing.GroupLayout.PREFERRED_SIZE,
                        javax.swing.GroupLayout.DEFAULT_SIZE,
                        javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15)
                .addGroup(panelLayout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.BASELINE
                )
                    .addComponent(lblDescription)
                    .addComponent(txtPassword,
                        javax.swing.GroupLayout.PREFERRED_SIZE,
                        javax.swing.GroupLayout.DEFAULT_SIZE,
                        javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15)
                .addGroup(panelLayout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.BASELINE
                )
                    .addComponent(lblStatus)
                    .addComponent(cmbRole,
                        javax.swing.GroupLayout.PREFERRED_SIZE,
                        javax.swing.GroupLayout.DEFAULT_SIZE,
                        javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25)
                .addGroup(panelLayout.createParallelGroup(
                    javax.swing.GroupLayout.Alignment.BASELINE
                )
                    .addComponent(btnRegister)
                    .addComponent(btnClear))
                .addGap(20)
        );

        javax.swing.GroupLayout layout =
                new javax.swing.GroupLayout(getContentPane());

        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.CENTER
            )
            .addComponent(lblFormTitle)
            .addComponent(panel)
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(20)
                .addComponent(lblFormTitle)
                .addGap(20)
                .addComponent(panel)
                .addGap(20)
        );

        pack();
    }

    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnRegister;
    private javax.swing.JComboBox<String> cmbRole;
    private javax.swing.JLabel lblDescription;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblFormTitle;
    private javax.swing.JLabel lblFullName;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFullName;
    private javax.swing.JTextField txtUsername;

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new RegstrationForm().setVisible(true);
        });
    }
}
