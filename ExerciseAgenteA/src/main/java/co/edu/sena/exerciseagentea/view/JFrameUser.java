/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package co.edu.sena.exerciseagentea.view;

import co.edu.sena.exerciseagentea.controller.IRoleController;
import co.edu.sena.exerciseagentea.controller.IUserController;
import co.edu.sena.exerciseagentea.controller.RoleController;
import co.edu.sena.exerciseagentea.controller.UserController;
import co.edu.sena.exerciseagentea.model.Role;
import co.edu.sena.exerciseagentea.model.User;
import co.edu.sena.exerciseagentea.view.utils.MessageUtils;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Fecha:22/10/2026
 * @author H.Suarez
 * Autor: vista galpón.
 */
public class JFrameUser extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JFrameUser.class.getName());
    private final IUserController userController = new UserController();
    private final IRoleController roleController = new RoleController();

   
    public JFrameUser() {
        initComponents();
        fillTable();
        fillComboRoles();
    }
    public void fillComboRoles()
    {
        try {
        DefaultComboBoxModel model = new DefaultComboBoxModel();
        jComboBoxRole.setModel(model);
        model.addAll(roleController.findAll());
        } catch (Exception e) {
            MessageUtils.getInstance().showError(e.getMessage());
        } 
    }
    public void fillTable()
    {
        DefaultTableModel model = new DefaultTableModel();
        jTableUser.setModel(model);
        model.addColumn("Id");
        model.addColumn("Documento");
        model.addColumn("Nombre");
        model.addColumn("Estado");
        String[] rows = new String[4];
    
        try {
            for (User s : userController.findAll()){
                rows[0] = String.valueOf(s.getId());
                rows[1] = String.valueOf(s.getDocument());
                rows[2] = s.getFullname();
                rows[3] = s.getStatus();
                model.addRow(rows);
                
            }
        } catch (Exception ex) {
            MessageUtils.getInstance().showError(ex.getMessage());
        }
    }
    

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        Galpones = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabelStatus = new javax.swing.JLabel();
        jTextFieldFullName = new javax.swing.JTextField();
        jComboBoxEstate = new javax.swing.JComboBox<>();
        jButtonRegister = new javax.swing.JButton();
        jButtonModify = new javax.swing.JButton();
        jButtonEliminate = new javax.swing.JButton();
        jButtonClean = new javax.swing.JButton();
        jLabelId = new javax.swing.JLabel();
        jTextFieldId = new javax.swing.JTextField();
        jLabelDocument = new javax.swing.JLabel();
        jLabelName = new javax.swing.JLabel();
        jLabelEmail = new javax.swing.JLabel();
        jLabelPassword = new javax.swing.JLabel();
        jTextFieldDocument = new javax.swing.JTextField();
        jTextFieldEmail = new javax.swing.JTextField();
        jComboBoxRole = new javax.swing.JComboBox<>();
        jLabelRole = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();
        jPanel4 = new javax.swing.JPanel();
        jLabelTitle = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTableUser = new javax.swing.JTable();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItemFatteningLot = new javax.swing.JMenuItem();
        jMenuItemLine = new javax.swing.JMenuItem();
        jMenuItemShed = new javax.swing.JMenuItem();
        jMenuItemUser = new javax.swing.JMenuItem();
        jMenuItemCloseSesion = new javax.swing.JMenuItem();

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

        Galpones.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(255, 153, 0));
        jPanel2.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jPanel3.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabelStatus.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelStatus.setText("Estado :");

        jComboBoxEstate.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ACTIVO", "INACTIVO" }));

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
        jTextFieldId.addActionListener(this::jTextFieldIdActionPerformed);

        jLabelDocument.setText("Documento: ");

        jLabelName.setText("Nombre: ");

        jLabelEmail.setText("Email: ");

        jLabelPassword.setText("Contraseña:");

        jTextFieldDocument.addActionListener(this::jTextFieldDocumentActionPerformed);

        jLabelRole.setText("Rol: ");

        jPasswordField1.setText("jPasswordField1");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelEmail)
                    .addComponent(jLabelRole, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabelId, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextFieldId, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextFieldEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButtonRegister))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(21, 21, 21)
                                .addComponent(jLabelName))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(jLabelPassword)))
                        .addGap(12, 12, 12))
                    .addComponent(jComboBoxRole, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jButtonModify)
                        .addGap(86, 86, 86)
                        .addComponent(jButtonEliminate)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 146, Short.MAX_VALUE)
                        .addComponent(jButtonClean)
                        .addGap(75, 75, 75))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextFieldFullName, javax.swing.GroupLayout.DEFAULT_SIZE, 204, Short.MAX_VALUE)
                            .addComponent(jPasswordField1))
                        .addGap(29, 29, 29)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelDocument)
                            .addComponent(jLabelStatus))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextFieldDocument, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jComboBoxEstate, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextFieldDocument, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabelId)
                        .addComponent(jTextFieldId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jTextFieldFullName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabelName)
                        .addComponent(jLabelDocument)))
                .addGap(32, 32, 32)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelEmail)
                    .addComponent(jTextFieldEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPassword)
                    .addComponent(jLabelStatus)
                    .addComponent(jComboBoxEstate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBoxRole, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelRole))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonRegister)
                    .addComponent(jButtonModify)
                    .addComponent(jButtonEliminate)
                    .addComponent(jButtonClean))
                .addGap(22, 22, 22))
        );

        jPanel4.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabelTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabelTitle.setText("Usuario");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabelTitle)
                .addGap(359, 359, 359))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabelTitle))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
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
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 151, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout GalponesLayout = new javax.swing.GroupLayout(Galpones);
        Galpones.setLayout(GalponesLayout);
        GalponesLayout.setHorizontalGroup(
            GalponesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(GalponesLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(GalponesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        GalponesLayout.setVerticalGroup(
            GalponesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(GalponesLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(51, Short.MAX_VALUE))
        );

        jMenu1.setBorder(null);
        jMenu1.setText("      Menu      ");

        jMenuItemFatteningLot.setText("Lote de engorde");
        jMenuItemFatteningLot.addActionListener(this::jMenuItemFatteningLotActionPerformed);
        jMenu1.add(jMenuItemFatteningLot);

        jMenuItemLine.setText("linea");
        jMenuItemLine.addActionListener(this::jMenuItemLineActionPerformed);
        jMenu1.add(jMenuItemLine);

        jMenuItemShed.setText("Galpón");
        jMenuItemShed.addActionListener(this::jMenuItemShedActionPerformed);
        jMenu1.add(jMenuItemShed);

        jMenuItemUser.setText("Usuario");
        jMenu1.add(jMenuItemUser);

        jMenuItemCloseSesion.setText("Cerrar Sesión");
        jMenuItemCloseSesion.addActionListener(this::jMenuItemCloseSesionActionPerformed);
        jMenu1.add(jMenuItemCloseSesion);

        jMenuBar1.add(jMenu1);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Galpones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Galpones, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonCleanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCleanActionPerformed
        clear();
    }//GEN-LAST:event_jButtonCleanActionPerformed

    private void jButtonRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRegisterActionPerformed
        try {
            User user = new User();
            user.setDocument(Long.parseLong(jTextFieldDocument.getText()));
            user.setEmail(jTextFieldEmail.getText());
            user.setFullname(jTextFieldFullName.getText());
            user.setPassword(String.valueOf(jPasswordField1.getPassword()));
            user.setStatus(jComboBoxEstate.getSelectedItem().toString());
            user.setRoleId((Role)jComboBoxRole.getSelectedItem());
           
            userController.insert(user);
            MessageUtils.getInstance().showInfo("El registro fue creado Exitosamente");
            clear();
            fillTable();
            
        } catch (NumberFormatException ex) {
            MessageUtils.getInstance().showError("El id  debe tener solo números");
        }
         catch (Exception ex) {
            MessageUtils.getInstance().showError(ex.getMessage());
        }
    }//GEN-LAST:event_jButtonRegisterActionPerformed

    private void jButtonModifyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonModifyActionPerformed

        try {
            User user = new User();
            user.setId(Integer.parseInt(jTextFieldId.getText()));
            user.setDocument(Long.parseLong(jTextFieldDocument.getText()));
            user.setEmail(jTextFieldEmail.getText());
            user.setFullname(jTextFieldFullName.getText());
            user.setPassword(String.valueOf(jPasswordField1.getPassword()));
            user.setStatus(jComboBoxEstate.getSelectedItem().toString());
            user.setRoleId((Role)jComboBoxRole.getSelectedItem());
            
            
            userController.update(user);
            MessageUtils.getInstance().showInfo("El registro fue Modificado Exitosamente");
            clear();
            fillTable();
            
        } catch (NumberFormatException ex) {
            MessageUtils.getInstance().showError("El Número del usuario debe tener solo números");
        }
         catch (Exception ex) {
            MessageUtils.getInstance().showError(ex.getMessage());
        }
    }//GEN-LAST:event_jButtonModifyActionPerformed

    private void jButtonEliminateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEliminateActionPerformed
        int option = MessageUtils.getInstance().showConfirm("esta seguro de eliminar el registro?");
        if (option == JOptionPane.YES_OPTION)
        {
            try {
                userController.delete(Integer.parseInt(jTextFieldId.getText()));
                clear();
                fillTable();
            } catch (Exception ex) {
                System.getLogger(JFrameUser.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }//GEN-LAST:event_jButtonEliminateActionPerformed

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
                jTextFieldDocument.setText(String.valueOf(user.getDocument()));
                jTextFieldEmail.setText(user.getEmail());
                jTextFieldFullName.setText(user.getFullname());
                jComboBoxRole.setSelectedItem(user.getRoleId().getId());
                jComboBoxEstate.setSelectedItem(user.getStatus());
            } catch (Exception ex) {
                MessageUtils.getInstance().showError(ex.getMessage());
            }
            
        }
    }//GEN-LAST:event_jTableUserMouseClicked

    private void jTextFieldDocumentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldDocumentActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldDocumentActionPerformed

    private void jTextFieldIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldIdActionPerformed

    private void jMenuItemFatteningLotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemFatteningLotActionPerformed
         JFrameFatteningLot newFatteningLot = new JFrameFatteningLot();
        newFatteningLot.setLocationRelativeTo(this);
        newFatteningLot.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItemFatteningLotActionPerformed

    private void jMenuItemLineActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemLineActionPerformed
        JFrameLine jFrameLine = new JFrameLine();
        jFrameLine.setLocationRelativeTo(this);
        jFrameLine.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItemLineActionPerformed

    private void jMenuItemShedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemShedActionPerformed
        JFrameShed frameShed = new JFrameShed();
        frameShed.setLocationRelativeTo(this);
        frameShed.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItemShedActionPerformed

    private void jMenuItemCloseSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemCloseSesionActionPerformed
        JFrameLogin frameLogin = new JFrameLogin();
        frameLogin.setLocationRelativeTo(this);
        frameLogin.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItemCloseSesionActionPerformed
    
    public void clear()
    {
        jTextFieldFullName.setText(" ");
        jTextFieldId.setText(" ");
        jComboBoxEstate.setSelectedIndex(0);
        jTableUser.clearSelection();
        jButtonRegister.setEnabled(true);
        jButtonModify.setEnabled(false);
        jButtonEliminate.setEnabled(false);
    }
    
 

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Galpones;
    private javax.swing.JButton jButtonClean;
    private javax.swing.JButton jButtonEliminate;
    private javax.swing.JButton jButtonModify;
    private javax.swing.JButton jButtonRegister;
    private javax.swing.JComboBox<String> jComboBoxEstate;
    private javax.swing.JComboBox<String> jComboBoxRole;
    private javax.swing.JLabel jLabelDocument;
    private javax.swing.JLabel jLabelEmail;
    private javax.swing.JLabel jLabelId;
    private javax.swing.JLabel jLabelName;
    private javax.swing.JLabel jLabelPassword;
    private javax.swing.JLabel jLabelRole;
    private javax.swing.JLabel jLabelStatus;
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItemCloseSesion;
    private javax.swing.JMenuItem jMenuItemFatteningLot;
    private javax.swing.JMenuItem jMenuItemLine;
    private javax.swing.JMenuItem jMenuItemShed;
    private javax.swing.JMenuItem jMenuItemUser;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTableUser;
    private javax.swing.JTextField jTextFieldDocument;
    private javax.swing.JTextField jTextFieldEmail;
    private javax.swing.JTextField jTextFieldFullName;
    private javax.swing.JTextField jTextFieldId;
    // End of variables declaration//GEN-END:variables
}
