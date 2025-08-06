package Formularios;

import clases.Trabajadores;
import java.awt.event.KeyEvent;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public final class TrabajadoresJInternalFrame extends javax.swing.JInternalFrame {

    public TrabajadoresJInternalFrame() {
        initComponents();
        mostrar();
    }

    public void mostrar() {
        Trabajadores trabajadores = new Trabajadores();
        DefaultTableModel modelo = trabajadores.mostrarTrabajadores();
        jTable.setModel(modelo);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        nombrejTextField = new javax.swing.JTextField();
        direccionjTextField = new javax.swing.JTextField();
        telefonojTextField = new javax.swing.JTextField();
        cedulajTextField = new javax.swing.JTextField();
        apellidojTextField = new javax.swing.JTextField();
        BtnLimpiar = new javax.swing.JLabel();
        BtnGuardar = new javax.swing.JLabel();
        BtnModificar = new javax.swing.JLabel();
        BtnEliminar = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable = new javax.swing.JTable();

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

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(null);
        setClosable(true);
        setLayer(1);
        setVisible(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Informacion De Trabajador"));
        jPanel1.setPreferredSize(new java.awt.Dimension(959, 354));

        jLabel1.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Nombre:");

        jLabel2.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Apellido:");

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Cedula:");

        jLabel4.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Direccion:");

        jLabel6.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Telefono:");

        nombrejTextField.setBackground(new java.awt.Color(255, 255, 255));
        nombrejTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        nombrejTextField.setForeground(new java.awt.Color(0, 0, 0));
        nombrejTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        nombrejTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nombrejTextFieldActionPerformed(evt);
            }
        });
        nombrejTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                nombrejTextFieldKeyTyped(evt);
            }
        });

        direccionjTextField.setBackground(new java.awt.Color(255, 255, 255));
        direccionjTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        direccionjTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        direccionjTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                direccionjTextFieldActionPerformed(evt);
            }
        });
        direccionjTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                direccionjTextFieldKeyTyped(evt);
            }
        });

        telefonojTextField.setBackground(new java.awt.Color(255, 255, 255));
        telefonojTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        telefonojTextField.setForeground(new java.awt.Color(0, 0, 0));
        telefonojTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        telefonojTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                telefonojTextFieldKeyTyped(evt);
            }
        });

        cedulajTextField.setBackground(new java.awt.Color(255, 255, 255));
        cedulajTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cedulajTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        cedulajTextField.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        cedulajTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cedulajTextFieldActionPerformed(evt);
            }
        });
        cedulajTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                cedulajTextFieldKeyTyped(evt);
            }
        });

        apellidojTextField.setBackground(new java.awt.Color(255, 255, 255));
        apellidojTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        apellidojTextField.setForeground(new java.awt.Color(0, 0, 0));
        apellidojTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        apellidojTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                apellidojTextFieldKeyTyped(evt);
            }
        });

        BtnLimpiar.setBackground(new java.awt.Color(255, 255, 255));
        BtnLimpiar.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        BtnLimpiar.setForeground(new java.awt.Color(0, 0, 0));
        BtnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/BtnLimpiar.png"))); // NOI18N
        BtnLimpiar.setText("Limpiar");
        BtnLimpiar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnLimpiar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnLimpiarMouseClicked(evt);
            }
        });

        BtnGuardar.setBackground(new java.awt.Color(255, 255, 255));
        BtnGuardar.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        BtnGuardar.setForeground(new java.awt.Color(0, 0, 0));
        BtnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Btn_Guardar.png"))); // NOI18N
        BtnGuardar.setText("Guardar");
        BtnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnGuardar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnGuardarMouseClicked(evt);
            }
        });

        BtnModificar.setBackground(new java.awt.Color(255, 255, 255));
        BtnModificar.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        BtnModificar.setForeground(new java.awt.Color(0, 0, 0));
        BtnModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Btn Modificar.png"))); // NOI18N
        BtnModificar.setText("Modificar");
        BtnModificar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnModificar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnModificarMouseClicked(evt);
            }
        });

        BtnEliminar.setBackground(new java.awt.Color(255, 255, 255));
        BtnEliminar.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        BtnEliminar.setForeground(new java.awt.Color(0, 0, 0));
        BtnEliminar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        BtnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Btn_Eliminar.png"))); // NOI18N
        BtnEliminar.setText("Eliminar");
        BtnEliminar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnEliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnEliminarMouseClicked(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 0, 0));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Ingresa Los Datos En Mayusculas!!");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(36, 36, 36)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(apellidojTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(telefonojTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(cedulajTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(nombrejTextField)
                                    .addComponent(direccionjTextField)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 436, Short.MAX_VALUE)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(13, 13, 13))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(BtnGuardar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 99, Short.MAX_VALUE)
                        .addComponent(BtnModificar)
                        .addGap(62, 62, 62)
                        .addComponent(BtnEliminar)
                        .addGap(159, 159, 159)
                        .addComponent(BtnLimpiar)
                        .addGap(15, 15, 15)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cedulajTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nombrejTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(apellidojTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(direccionjTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(telefonojTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnGuardar)
                    .addComponent(BtnModificar)
                    .addComponent(BtnEliminar)
                    .addComponent(BtnLimpiar))
                .addGap(35, 35, 35))
        );

        direccionjTextField.getAccessibleContext().setAccessibleDescription("");

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Lista De Trabajadores "));

        jTable = new javax.swing.JTable();
        jTable = new javax.swing.JTable(){
            public  boolean isCellEditable(int row, int col)
            {
                for (int i=0; i<jTable1.getRowCount(); i++)
                {
                    if (row==i)
                    {
                        return false;
                    }
                }
                return true;
            }
        };
        jTable.setBackground(new java.awt.Color(255, 255, 255));
        jTable.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jTable.setForeground(new java.awt.Color(0, 0, 0));
        jTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Cedulatrabajador", "Nombre", "Apellido", "Direccion", "Telefono"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jTable.setDoubleBuffered(true);
        jTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable);
        if (jTable.getColumnModel().getColumnCount() > 0) {
            jTable.getColumnModel().getColumn(0).setResizable(false);
            jTable.getColumnModel().getColumn(1).setResizable(false);
            jTable.getColumnModel().getColumn(2).setResizable(false);
            jTable.getColumnModel().getColumn(3).setResizable(false);
            jTable.getColumnModel().getColumn(4).setResizable(false);
        }

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 217, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cedulajTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cedulajTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cedulajTextFieldActionPerformed

    private void direccionjTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_direccionjTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_direccionjTextFieldActionPerformed

    private void nombrejTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nombrejTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nombrejTextFieldActionPerformed

    private void nombrejTextFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nombrejTextFieldKeyTyped
        char c = evt.getKeyChar();
        if ((c < 'A' || c > 'Z') && (c != (char) KeyEvent.VK_SPACE)) {
            evt.consume();
        }
    }//GEN-LAST:event_nombrejTextFieldKeyTyped

    private void apellidojTextFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_apellidojTextFieldKeyTyped
        char c = evt.getKeyChar();
        if ((c < 'A' || c > 'Z') && (c != (char) KeyEvent.VK_SPACE)) {
            evt.consume();
        }
    }//GEN-LAST:event_apellidojTextFieldKeyTyped

    private void direccionjTextFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_direccionjTextFieldKeyTyped
        char c = evt.getKeyChar();
        if ((c < 'A' || c > 'Z') && (c != (char) KeyEvent.VK_SPACE) && (c < '0' || c > '9') && c != '-') {
            evt.consume();
        }
    }//GEN-LAST:event_direccionjTextFieldKeyTyped

    private void cedulajTextFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cedulajTextFieldKeyTyped
        char c = evt.getKeyChar();
        if (c < '0' || c > '9') {
            evt.consume();
        }
    }//GEN-LAST:event_cedulajTextFieldKeyTyped

    private void telefonojTextFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_telefonojTextFieldKeyTyped
        char c = evt.getKeyChar();
        if (c < '0' || c > '9') {
            evt.consume();
        }
    }//GEN-LAST:event_telefonojTextFieldKeyTyped

    private void jTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableMouseClicked
        try {
            String Cedulatrabajador, Nombre, Apellido, Direccion, Telefono;
            Cedulatrabajador = (String) jTable.getValueAt(jTable.getSelectedRow(), 0);
            Nombre = (String) jTable.getValueAt(jTable.getSelectedRow(), 1);
            Apellido = (String) jTable.getValueAt(jTable.getSelectedRow(), 2);
            Direccion = (String) jTable.getValueAt(jTable.getSelectedRow(), 3);
            Telefono = (String) jTable.getValueAt(jTable.getSelectedRow(), 4);
            cedulajTextField.setText(Cedulatrabajador);
            nombrejTextField.setText(Nombre);
            apellidojTextField.setText(Apellido);
            direccionjTextField.setText(Direccion);
            telefonojTextField.setText(Telefono);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Operacion No Permitida");
        }
    }//GEN-LAST:event_jTableMouseClicked

    private void BtnLimpiarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnLimpiarMouseClicked
        nombrejTextField.setText("");
        apellidojTextField.setText("");
        cedulajTextField.setText("");
        direccionjTextField.setText("");
        telefonojTextField.setText("");
    }//GEN-LAST:event_BtnLimpiarMouseClicked

    private void BtnGuardarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnGuardarMouseClicked
        if (cedulajTextField.getText().equals("") || nombrejTextField.getText().equals("") || apellidojTextField.getText().equals("") || direccionjTextField.getText().equals("") || telefonojTextField.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Datos Incompletos", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            int Cedulatrabajador;
            String nombre, apellido, direccion, telefono;
            Cedulatrabajador = Integer.parseInt(cedulajTextField.getText());
            nombre = nombrejTextField.getText();
            apellido = apellidojTextField.getText();
            direccion = direccionjTextField.getText();
            telefono = telefonojTextField.getText();
            Trabajadores trabajadores = new Trabajadores();
            try {
                trabajadores.Añadirtrabajadores(Cedulatrabajador, nombre, apellido, direccion, telefono);
            } catch (SQLException ex) {
                Logger.getLogger(TrabajadoresJInternalFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
            mostrar();
            nombrejTextField.setText("");
            apellidojTextField.setText("");
            cedulajTextField.setText("");
            direccionjTextField.setText("");
            telefonojTextField.setText("");
        }
    }//GEN-LAST:event_BtnGuardarMouseClicked

    private void BtnModificarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnModificarMouseClicked
        if (cedulajTextField.getText().equals("") || nombrejTextField.getText().equals("") || apellidojTextField.getText().equals("") || direccionjTextField.getText().equals("") || telefonojTextField.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Datos Incompletos", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            int Cedulatrabajador;
            String Nombre, Apellido, Direccion, Telefono;
            Cedulatrabajador = Integer.parseInt(cedulajTextField.getText());
            Nombre = nombrejTextField.getText();
            Apellido = apellidojTextField.getText();
            Direccion = direccionjTextField.getText();
            Telefono = telefonojTextField.getText();
            Trabajadores trabajadores = new Trabajadores();
            trabajadores.actualizartrabajadores(Cedulatrabajador, Nombre, Apellido, Direccion, Telefono);
            mostrar();
        }
    }//GEN-LAST:event_BtnModificarMouseClicked

    private void BtnEliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEliminarMouseClicked
        try {
            String Cedulatrabajador;
            Cedulatrabajador = cedulajTextField.getText();
            Trabajadores trabajadores = new Trabajadores();
            trabajadores.eliminarTrabajador("trabajadores", Cedulatrabajador);
            mostrar();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Operacion No Permitida");
        }
        cedulajTextField.setText("");
        nombrejTextField.setText("");
        apellidojTextField.setText("");
        direccionjTextField.setText("");
        telefonojTextField.setText("");
    }//GEN-LAST:event_BtnEliminarMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BtnEliminar;
    private javax.swing.JLabel BtnGuardar;
    private javax.swing.JLabel BtnLimpiar;
    private javax.swing.JLabel BtnModificar;
    private javax.swing.JTextField apellidojTextField;
    private javax.swing.JTextField cedulajTextField;
    private javax.swing.JTextField direccionjTextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField nombrejTextField;
    private javax.swing.JTextField telefonojTextField;
    // End of variables declaration//GEN-END:variables
}
