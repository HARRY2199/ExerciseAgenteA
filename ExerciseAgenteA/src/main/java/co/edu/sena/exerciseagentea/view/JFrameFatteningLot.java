///////*
////// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
////// * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
////// */
//////package co.edu.sena.exerciseagentea.view;
//////
//////import co.edu.sena.exerciseagentea.controller.IRoleController;
//////import co.edu.sena.exerciseagentea.controller.IUserController;
//////import co.edu.sena.exerciseagentea.controller.RoleController;
//////import co.edu.sena.exerciseagentea.controller.UserController;
//////import co.edu.sena.exerciseagentea.model.Role;
//////import co.edu.sena.exerciseagentea.model.User;
//////import co.edu.sena.exerciseagentea.view.utils.MessageUtils;
//////import javax.swing.DefaultComboBoxModel;
//////import javax.swing.JOptionPane;
//////import javax.swing.table.DefaultTableModel;
//////
///////**
////// * Fecha:22/10/2026
////// * @author H.Suarez
////// * Autor: vista galpón.
////// */
//////public class JFrameFatteningLot extends javax.swing.JFrame {
//////    
//////    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JFrameFatteningLot.class.getName());
//////    private final IUserController userController = new UserController();
//////    private final IRoleController roleController = new RoleController();
//////
//////   
//////    public JFrameFatteningLot() {
//////        initComponents();
//////        fillTable();
//////        fillComboRoles();
//////    }
//////    public void fillComboRoles()
//////    {
//////        try {
//////        DefaultComboBoxModel model = new DefaultComboBoxModel();
//////        jComboBoxRole.setModel(model);
//////        model.addAll(roleController.findAll());
//////        } catch (Exception e) {
//////            MessageUtils.getInstance().showError(e.getMessage());
//////        } 
//////    }
//////    public void fillTable()
//////    {
//////        DefaultTableModel model = new DefaultTableModel();
//////        jTableUser.setModel(model);
//////        model.addColumn("Id");
//////        model.addColumn("Documento");
//////        model.addColumn("Nombre");
//////        model.addColumn("Estado");
//////        String[] rows = new String[4];
//////    
//////        try {
//////            for (User s : userController.findAll()){
//////                rows[0] = String.valueOf(s.getId());
//////                rows[1] = String.valueOf(s.getDocument());
//////                rows[2] = s.getFullName();
//////                rows[3] = s.getStatus();
//////                model.addRow(rows);
//////                
//////            }
//////        } catch (Exception ex) {
//////            MessageUtils.getInstance().showError(ex.getMessage());
//////        }
//////    }
//////    
//////
//////  
//////    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jButtonRegister = new javax.swing.JButton();
        jButtonModify = new javax.swing.JButton();
        jButtonEliminate = new javax.swing.JButton();
        jButtonClean = new javax.swing.JButton();
        jLabelId = new javax.swing.JLabel();
        jTextFieldId = new javax.swing.JTextField();
        jLabelLotCode = new javax.swing.JLabel();
        jLabelBirthDate = new javax.swing.JLabel();
        jLabelDensity = new javax.swing.JLabel();
        jTextFieldLotCode = new javax.swing.JTextField();
        jTextFieldDensity = new javax.swing.JTextField();
        jLabelInitialNumber = new javax.swing.JLabel();
        jTextFieldInitialNumber = new javax.swing.JTextField();
        jLabelfinalNumber = new javax.swing.JLabel();
        jTextFieldFinalNumber = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jTextFieldInitialWeight = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        jLabelTitle = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTableUser = new javax.swing.JTable();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Usuarios");
        setLocationByPlatform(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(255, 153, 0));
        jPanel2.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jPanel3.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jButtonRegister.setText("Registrar");
        jButtonRegister.addActionListener(this::jButtonRegisterActionPerformed);

        jButtonModify.setText("Modificar");
        jButtonModify.setEnabled(false);
        jButtonModify.addActionListener(this::jButtonModifyActionPerformed);

        jButtonEliminate.setText("Eliminar");
        jButtonEliminate.setEnabled(false);
        jButtonEliminate.addActionListener(this::jButtonEliminateActionPerformed);

        jButtonClean.setText("Limpiar");
        jButtonClean.addActionListener(this::jButtonCleanActionPerformed);

        jLabelId.setText("Id: ");

        jTextFieldId.setEditable(false);

        jLabelLotCode.setText("Codigo:");

        jLabelBirthDate.setText("Fecha De Nacimiento:");

        jLabelDensity.setText("Densidad:");

        jTextFieldLotCode.addActionListener(this::jTextFieldLotCodeActionPerformed);

        jLabelInitialNumber.setText("Numero Inicial:");

        jTextFieldInitialNumber.addActionListener(this::jTextFieldInitialNumberActionPerformed);

        jLabelfinalNumber.setText("Numero Final:");

        jTextFieldFinalNumber.addActionListener(this::jTextFieldFinalNumberActionPerformed);

        jLabel1.setText("Peso Inicial:");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(27, 27, 27))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabelId)
                                    .addComponent(jLabelDensity))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextFieldDensity, javax.swing.GroupLayout.DEFAULT_SIZE, 113, Short.MAX_VALUE)
                            .addComponent(jTextFieldId)
                            .addComponent(jTextFieldInitialWeight)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jButtonRegister)))
                .addGap(67, 67, 67)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelLotCode, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelInitialNumber))
                        .addGap(44, 44, 44)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jTextFieldInitialNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextFieldLotCode, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(38, 38, 38)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabelBirthDate)
                                .addGap(151, 151, 151))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabelfinalNumber)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jTextFieldFinalNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jButtonModify)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButtonEliminate)
                        .addGap(146, 146, 146)
                        .addComponent(jButtonClean)))
                .addContainerGap(31, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelId)
                    .addComponent(jTextFieldId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelLotCode)
                    .addComponent(jTextFieldLotCode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelBirthDate))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelDensity)
                    .addComponent(jTextFieldDensity, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelInitialNumber)
                    .addComponent(jTextFieldInitialNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelfinalNumber)
                    .addComponent(jTextFieldFinalNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jTextFieldInitialWeight, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonRegister)
                    .addComponent(jButtonModify)
                    .addComponent(jButtonEliminate)
                    .addComponent(jButtonClean))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabelTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabelTitle.setText("Lote De Engorde");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabelTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(353, 353, 353))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelTitle, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(14, Short.MAX_VALUE)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel5.setBackground(new java.awt.Color(255, 153, 0));
        jPanel5.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jTableUser.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Id", "Numero", "Estado"
            }
        ));
        jTableUser.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableUserMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTableUser);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(29, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jTableUserMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableUserMouseClicked
        int rowSelecte = jTableUser.getSelectedRow();
        if (rowSelecte != -1)
        {
                jButtonModify.setEnabled(true);
                jButtonEliminate.setEnabled(true);
                jButtonRegister.setEnabled(false);
            try {
                int idSelected = Integer.parseInt(jTableUser.getValueAt(rowSelecte, 0).toString());
                //consultar po id
                User user = userController.find(idSelected);
                jTextFieldId.setText(String.valueOf(idSelected));
                jTextFieldLotCode.setText(String.valueOf(user.getDocument()));
                jTextFieldEmail.setText(user.getEmail());
                jTextFieldFullName.setText(user.getFullName());
                jComboBoxRole.setSelectedItem(user.getRole().getId());
                jComboBoxEstate.setSelectedItem(user.getStatus());
            } catch (Exception ex) {
                MessageUtils.getInstance().showError(ex.getMessage());
            }
            
        }
    }//GEN-LAST:event_jTableUserMouseClicked

    private void jTextFieldInitialNumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldInitialNumberActionPerformed
//         TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldInitialNumberActionPerformed

    private void jTextFieldLotCodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldLotCodeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldLotCodeActionPerformed

    private void jButtonCleanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCleanActionPerformed
        clear();
    }//GEN-LAST:event_jButtonCleanActionPerformed

    private void jButtonEliminateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEliminateActionPerformed
        int option = MessageUtils.getInstance().showConfirm("esta seguro de eliminar el registro?");
        if (option == JOptionPane.YES_OPTION)
        {
            try {
                userController.delete(Integer.parseInt(jTextFieldId.getText()));
                clear();
                fillTable();
            } catch (Exception ex) {
                System.getLogger(JFrameFatteningLot.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }//GEN-LAST:event_jButtonEliminateActionPerformed

    private void jButtonModifyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonModifyActionPerformed

        //        try {
            //            User user = new User();
            //            user.setId(Integer.parseInt(jTextFieldId.getText()));
            //            user.setDocument(Long.parseLong(jTextFieldLotCode.getText()));
            //            user.setEmail(jTextFieldEmail.getText());
            //            user.setFullName(jTextFieldFullName.getText());
            //            user.setPassword(String.valueOf(jPasswordField1.getPassword()));
            //            user.setStatus(jComboBoxEstate.getSelectedItem().toString());
            //            user.setRole((Role)jComboBoxRole.getSelectedItem());
            //
            //
            //            userController.update(user);
            //            MessageUtils.getInstance().showInfo("El registro fue Modificado Exitosamente");
            //            clear();
            //            fillTable();
            //
            //        } catch (NumberFormatException ex) {
            //            MessageUtils.getInstance().showError("El Número del usuario debe tener solo números");
            //        }
        //         catch (Exception ex) {
            //            MessageUtils.getInstance().showError(ex.getMessage());
            //        }
    }//GEN-LAST:event_jButtonModifyActionPerformed

    private void jButtonRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRegisterActionPerformed
        try {
            //            User user = new User();
            //            user.setDocument(Long.parseLong(jTextFieldLotCode.getText()));
            //            user.setEmail(jTextFieldEmail.getText());
            //            user.setFullName(jTextFieldFullName.getText());
            //            user.setPassword(String.valueOf(jPasswordField1.getPassword()));
            //            user.setStatus(jComboBoxEstate.getSelectedItem().toString());
            //            user.setRole((Role)jComboBoxRole.getSelectedItem());
            //
            //            userController.insert(user);
            //            MessageUtils.getInstance().showInfo("El registro fue creado Exitosamente");
            //            clear();
            //            fillTable();
            //
            //        } catch (NumberFormatException ex) {
            //            MessageUtils.getInstance().showError("El id  debe tener solo números");
            //        }
        //         catch (Exception ex) {
            //            MessageUtils.getInstance().showError(ex.getMessage());
            //        }
    }//GEN-LAST:event_jButtonRegisterActionPerformed

    private void jTextFieldFinalNumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldFinalNumberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldFinalNumberActionPerformed
    
//    public void clear()
//    {
//        jTextFieldFullName.setText(" ");
//        jTextFieldId.setText(" ");
//        jComboBoxEstate.setSelectedIndex(0);
//        jTableUser.clearSelection();
//        jButtonRegister.setEnabled(true);
//        jButtonModify.setEnabled(false);
//        jButtonEliminate.setEnabled(false);
//    }
//    
//    /**
//     * @param args the command line arguments
//     */
//    public static void main(String args[]) {
//        /* Set the Nimbus look and feel */
//        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
//        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
//         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
//         */
//        try {
//            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//                if ("Nimbus".equals(info.getName())) {
//                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
//                    break;
//                }
//            }
//        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
//            logger.log(java.util.logging.Level.SEVERE, null, ex);
//        }
//        //</editor-fold>
//
//        /* Create and display the form */
//        java.awt.EventQueue.invokeLater(() -> new JFrameFatteningLot().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonClean;
    private javax.swing.JButton jButtonEliminate;
    private javax.swing.JButton jButtonModify;
    private javax.swing.JButton jButtonRegister;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabelBirthDate;
    private javax.swing.JLabel jLabelDensity;
    private javax.swing.JLabel jLabelId;
    private javax.swing.JLabel jLabelInitialNumber;
    private javax.swing.JLabel jLabelLotCode;
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JLabel jLabelfinalNumber;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTableUser;
    private javax.swing.JTextField jTextFieldDensity;
    private javax.swing.JTextField jTextFieldFinalNumber;
    private javax.swing.JTextField jTextFieldId;
    private javax.swing.JTextField jTextFieldInitialNumber;
    private javax.swing.JTextField jTextFieldInitialWeight;
    private javax.swing.JTextField jTextFieldLotCode;
    // End of variables declaration//GEN-END:variables

