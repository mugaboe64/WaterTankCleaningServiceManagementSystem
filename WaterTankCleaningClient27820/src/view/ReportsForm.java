/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.lang.reflect.Method;
import java.rmi.Naming;
import java.rmi.Remote;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Mugabo
 */
public class ReportsForm extends javax.swing.JFrame {

    /**
     * Creates new form ReportsForm
     */
    private Remote reportService;

    public ReportsForm() {
        initComponents();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        connectToServer();
        clearTable();
    }

    private void connectToServer() {
        // The selected service is looked up when Generate Report is clicked.
        // This keeps the form independent from individual service interfaces.
        try {
            reportService = null;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Unable to prepare report connection: " + e.getMessage());
        }
    }

    private String getReportServiceResponse(String reportType) throws Exception {
        String serviceName;
        String methodName;
        if ("Customers".equals(reportType)) {
            serviceName = "CustomerService";
            methodName = "getAllCustomers";
        } else if ("Water Tanks".equals(reportType)) {
            serviceName = "WaterTankService";
            methodName = "getAllWaterTanks";
        } else if ("Technicians".equals(reportType)) {
            serviceName = "TechnicianService";
            methodName = "getAllTechnicians";
        } else if ("Appointments".equals(reportType)) {
            serviceName = "AppointmentService";
            methodName = "getAllAppointments";
        } else if ("Payments".equals(reportType)) {
            serviceName = "PaymentService";
            methodName = "getAllPayments";
        } else {
            throw new Exception("Unknown report type: " + reportType);
        }

        Remote service = (Remote) Naming.lookup(
                "rmi://localhost:5001/" + serviceName);
        Method method = service.getClass().getMethod(methodName);
        Object response = method.invoke(service);
        return response == null ? "" : response.toString();
    }

    private void loadReportRows(String response) {
        DefaultTableModel model = (DefaultTableModel) tblReportData.getModel();
        model.setRowCount(0);
        if (response == null || response.trim().isEmpty()
                || response.toLowerCase().contains("no records found")
                || response.toLowerCase().contains("no .* found")) {
            return;
        }

        String[] lines = response.split("\\r?\\n");
        StringBuilder record = new StringBuilder();
        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.isEmpty()) continue;
            if (trimmed.matches("[-=_]{3,}")) {
                addReportRecord(model, record.toString());
                record.setLength(0);
            } else {
                if (record.length() > 0) record.append(" | ");
                record.append(trimmed);
            }
        }
        if (record.length() > 0) addReportRecord(model, record.toString());

        // Some services return a single status line instead of a record list.
        if (model.getRowCount() == 1
                && model.getValueAt(0, 0).toString().isEmpty()
                && model.getValueAt(0, 1).toString().isEmpty()) {
            model.setRowCount(0);
        }
    }

    private void addReportRecord(DefaultTableModel model, String record) {
        Map<String, String> fields = new LinkedHashMap<String, String>();
        String[] parts = record.split("\\s*\\|\\s*");
        for (String part : parts) {
            int colon = part.indexOf(':');
            if (colon > 0) {
                fields.put(part.substring(0, colon).trim().toLowerCase(),
                        part.substring(colon + 1).trim());
            }
        }
        String id = findField(fields, "id");
        String name = findFirstField(fields, new String[]{"name", "full name", "customer name", "technician name", "title"});
        String status = findField(fields, "status");
        List<String> details = new ArrayList<String>();
        for (Map.Entry<String, String> entry : fields.entrySet()) {
            String key = entry.getKey();
            if (!key.equals("id") && !key.contains("name")
                    && !key.equals("status")) {
                details.add(entry.getKey() + ": " + entry.getValue());
            }
        }
        if (fields.isEmpty()) {
            model.addRow(new Object[]{"", "", record, ""});
        } else {
            model.addRow(new Object[]{id, name,
                joinDetails(details), status});
        }
    }

    private String findField(Map<String, String> fields, String key) {
        for (Map.Entry<String, String> entry : fields.entrySet()) {
            if (entry.getKey().equals(key) || entry.getKey().endsWith(" " + key))
                return entry.getValue();
        }
        return "";
    }

    private String findFirstField(Map<String, String> fields, String[] keys) {
        for (String key : keys) {
            String value = findField(fields, key);
            if (!value.isEmpty()) return value;
        }
        return "";
    }

    private String joinDetails(List<String> details) {
        StringBuilder result = new StringBuilder();
        for (String detail : details) {
            if (result.length() > 0) result.append(" | ");
            result.append(detail);
        }
        return result.toString();
    }

    private void clearTable() {
        ((DefaultTableModel) tblReportData.getModel()).setRowCount(0);
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblReportData = new javax.swing.JTable();
        lblRegisteredCustomers = new javax.swing.JLabel();
        lblFormTitle = new javax.swing.JLabel();
        pnlReports = new javax.swing.JPanel();
        lblReportsTitle = new javax.swing.JLabel();
        lblReportsDescription = new javax.swing.JLabel();
        SelectReport = new javax.swing.JLabel();
        btnGenerateReport = new javax.swing.JButton();
        btnExportPDF = new javax.swing.JButton();
        btnExportExcel = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        cmbReportType = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Reports Management");

        tblReportData.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Names", "Details", "Status"
            }
        ));
        tblReportData.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblReportDataMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblReportData);

        lblRegisteredCustomers.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblRegisteredCustomers.setForeground(new java.awt.Color(23, 54, 93));
        lblRegisteredCustomers.setText("Registered Customers");

        lblFormTitle.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblFormTitle.setForeground(new java.awt.Color(23, 54, 93));
        lblFormTitle.setText("  Report Management");

        pnlReports.setBackground(new java.awt.Color(255, 255, 255));
        pnlReports.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblReportsTitle.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblReportsTitle.setForeground(new java.awt.Color(23, 54, 93));
        lblReportsTitle.setText("REPORTS MANAGEMENT");

        lblReportsDescription.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblReportsDescription.setForeground(new java.awt.Color(23, 54, 93));
        lblReportsDescription.setText("Generate and manage system reports");

        SelectReport.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        SelectReport.setForeground(new java.awt.Color(23, 54, 93));
        SelectReport.setText("Select Report Type");

        btnGenerateReport.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnGenerateReport.setForeground(new java.awt.Color(23, 54, 93));
        btnGenerateReport.setText("GENERATE REPORT");
        btnGenerateReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerateReportActionPerformed(evt);
            }
        });

        btnExportPDF.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnExportPDF.setForeground(new java.awt.Color(23, 54, 93));
        btnExportPDF.setText("EXPORT PDF");
        btnExportPDF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportPDFActionPerformed(evt);
            }
        });

        btnExportExcel.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnExportExcel.setForeground(new java.awt.Color(23, 54, 93));
        btnExportExcel.setText("EXPORT EXCEL");
        btnExportExcel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportExcelActionPerformed(evt);
            }
        });

        btnClear.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnClear.setForeground(new java.awt.Color(23, 54, 93));
        btnClear.setText("Clear");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        cmbReportType.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cmbReportType.setForeground(new java.awt.Color(23, 54, 93));
        cmbReportType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Customers", "Water Tanks", "Technicians", "Appointments", "Payments" }));
        cmbReportType.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbReportTypeActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlReportsLayout = new javax.swing.GroupLayout(pnlReports);
        pnlReports.setLayout(pnlReportsLayout);
        pnlReportsLayout.setHorizontalGroup(
            pnlReportsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlReportsLayout.createSequentialGroup()
                .addGroup(pnlReportsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlReportsLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(pnlReportsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnExportPDF, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(SelectReport, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnGenerateReport)
                            .addComponent(btnExportExcel, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlReportsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(lblReportsDescription, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlReportsLayout.createSequentialGroup()
                                    .addGap(18, 18, 18)
                                    .addComponent(lblReportsTitle)))
                            .addComponent(cmbReportType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pnlReportsLayout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(btnClear)))
                .addContainerGap(32, Short.MAX_VALUE))
        );
        pnlReportsLayout.setVerticalGroup(
            pnlReportsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlReportsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblReportsTitle)
                .addGap(27, 27, 27)
                .addComponent(lblReportsDescription)
                .addGap(33, 33, 33)
                .addComponent(SelectReport)
                .addGap(27, 27, 27)
                .addComponent(cmbReportType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(btnGenerateReport)
                .addGap(29, 29, 29)
                .addComponent(btnExportPDF)
                .addGap(18, 18, 18)
                .addComponent(btnExportExcel)
                .addGap(18, 18, 18)
                .addComponent(btnClear)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(lblFormTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(73, 73, 73)
                .addComponent(lblRegisteredCustomers, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(pnlReports, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 452, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFormTitle)
                    .addComponent(lblRegisteredCustomers))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlReports, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 456, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>                        

    private void tblReportDataMouseClicked(java.awt.event.MouseEvent evt) {
        // Report rows are read-only; select a row to review its details.
    }

    private void btnGenerateReportActionPerformed(java.awt.event.ActionEvent evt) {
        String reportType = String.valueOf(cmbReportType.getSelectedItem());
        try {
            String response = getReportServiceResponse(reportType);
            loadReportRows(response);
            lblRegisteredCustomers.setText(reportType + " Report");
            if (tblReportData.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this,
                        "No " + reportType.toLowerCase() + " data was returned.");
            } else {
                JOptionPane.showMessageDialog(this,
                        reportType + " report generated successfully. Records: "
                        + tblReportData.getRowCount());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Could not generate " + reportType + " report.\n"
                    + "Check that the RMI server is running and that the service method exists.\n"
                    + e.getMessage(), "Report Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnExportPDFActionPerformed(java.awt.event.ActionEvent evt) {
        if (tblReportData.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Generate a report before exporting.");
            return;
        }
        try {
            boolean complete = tblReportData.print(JTable.PrintMode.FIT_WIDTH,
                    new java.text.MessageFormat(String.valueOf(cmbReportType.getSelectedItem()) + " Report"),
                    new java.text.MessageFormat("Water Tank Cleaning Management System"));
            if (complete) {
                JOptionPane.showMessageDialog(this,
                        "Print job completed. To create a PDF, select a PDF printer such as Microsoft Print to PDF.");
            }
        } catch (java.awt.print.PrinterException e) {
            JOptionPane.showMessageDialog(this,
                    "PDF/print export failed: " + e.getMessage(),
                    "Export Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnExportExcelActionPerformed(java.awt.event.ActionEvent evt) {
        if (tblReportData.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Generate a report before exporting.");
            return;
        }
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save Excel-compatible report");
        chooser.setSelectedFile(new File(
                String.valueOf(cmbReportType.getSelectedItem()).replace(" ", "_") + "_Report.csv"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;

        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".csv")) {
            file = new File(file.getParentFile(), file.getName() + ".csv");
        }
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            for (int column = 0; column < tblReportData.getColumnCount(); column++) {
                if (column > 0) writer.print(",");
                writer.print(csvValue(tblReportData.getColumnName(column)));
            }
            writer.println();
            for (int row = 0; row < tblReportData.getRowCount(); row++) {
                for (int column = 0; column < tblReportData.getColumnCount(); column++) {
                    if (column > 0) writer.print(",");
                    Object value = tblReportData.getValueAt(row, column);
                    writer.print(csvValue(value == null ? "" : value.toString()));
                }
                writer.println();
            }
            JOptionPane.showMessageDialog(this,
                    "Report exported successfully. Open the CSV file with Microsoft Excel.\n"
                    + file.getAbsolutePath());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Excel-compatible export failed: " + e.getMessage(),
                    "Export Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String csvValue(String value) {
        String safe = value == null ? "" : value.replace("\"", "\"\"");
        return "\"" + safe + "\"";
    }

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {
        clearTable();
        lblRegisteredCustomers.setText("Registered Customers");
    }

    private void cmbReportTypeActionPerformed(java.awt.event.ActionEvent evt) {
        clearTable();
        lblRegisteredCustomers.setText(String.valueOf(cmbReportType.getSelectedItem()) + " Report");
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ReportsForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ReportsForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ReportsForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ReportsForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ReportsForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify                     
    private javax.swing.JLabel SelectReport;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnExportExcel;
    private javax.swing.JButton btnExportPDF;
    private javax.swing.JButton btnGenerateReport;
    private javax.swing.JComboBox<String> cmbReportType;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblFormTitle;
    private javax.swing.JLabel lblRegisteredCustomers;
    private javax.swing.JLabel lblReportsDescription;
    private javax.swing.JLabel lblReportsTitle;
    private javax.swing.JPanel pnlReports;
    private javax.swing.JTable tblReportData;
    // End of variables declaration                   
}
