package Formularios;

import clases.Vehiculos;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VehiculosJInternalFrame extends javax.swing.JInternalFrame {

    public VehiculosJInternalFrame() {
        initComponents();
        mostrar();
    }

    public void mostrar() {
        Vehiculos vehiculos = new Vehiculos();
        DefaultTableModel modelo = vehiculos.mostrarVehiculos();
        jTable.setModel(modelo);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        PlacajTextField = new javax.swing.JTextField();
        CapacidadcargajTextField = new javax.swing.JTextField();
        TipovehiculojTextField = new javax.swing.JTextField();
        ModelojTextField = new javax.swing.JTextField();
        MarcajTextField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        BtnGuardar = new javax.swing.JLabel();
        BtnModificar = new javax.swing.JLabel();
        BtnEliminar = new javax.swing.JLabel();
        BtnLimpiar = new javax.swing.JLabel();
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
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Informacion De Vehiculo"));

        jLabel2.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Placa:");

        jLabel3.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Capacidad De Carga:");

        jLabel4.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Tipo De Vehiculo:");

        jLabel5.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Marca:");

        jLabel6.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Modelo:");

        PlacajTextField.setBackground(new java.awt.Color(255, 255, 255));
        PlacajTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        PlacajTextField.setForeground(new java.awt.Color(0, 0, 0));
        PlacajTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        PlacajTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PlacajTextFieldActionPerformed(evt);
            }
        });
        PlacajTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                PlacajTextFieldKeyTyped(evt);
            }
        });

        CapacidadcargajTextField.setBackground(new java.awt.Color(255, 255, 255));
        CapacidadcargajTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        CapacidadcargajTextField.setForeground(new java.awt.Color(0, 0, 0));
        CapacidadcargajTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        CapacidadcargajTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CapacidadcargajTextFieldActionPerformed(evt);
            }
        });
        CapacidadcargajTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                CapacidadcargajTextFieldKeyTyped(evt);
            }
        });

        TipovehiculojTextField.setBackground(new java.awt.Color(255, 255, 255));
        TipovehiculojTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        TipovehiculojTextField.setForeground(new java.awt.Color(0, 0, 0));
        TipovehiculojTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TipovehiculojTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                TipovehiculojTextFieldKeyTyped(evt);
            }
        });

        ModelojTextField.setBackground(new java.awt.Color(255, 255, 255));
        ModelojTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        ModelojTextField.setForeground(new java.awt.Color(0, 0, 0));
        ModelojTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        ModelojTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ModelojTextFieldActionPerformed(evt);
            }
        });
        ModelojTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                ModelojTextFieldKeyTyped(evt);
            }
        });

        MarcajTextField.setBackground(new java.awt.Color(255, 255, 255));
        MarcajTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        MarcajTextField.setForeground(new java.awt.Color(0, 0, 0));
        MarcajTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        MarcajTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                MarcajTextFieldKeyTyped(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Ingresa Los Datos En Mayusculas!!");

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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(BtnGuardar)
                        .addGap(129, 129, 129)
                        .addComponent(BtnModificar)
                        .addGap(58, 58, 58)
                        .addComponent(BtnEliminar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(BtnLimpiar))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CapacidadcargajTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(PlacajTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TipovehiculojTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 59, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(MarcajTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(ModelojTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(19, 19, 19))
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ModelojTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PlacajTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(6, 6, 6)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(CapacidadcargajTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(MarcajTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TipovehiculojTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnGuardar)
                    .addComponent(BtnModificar)
                    .addComponent(BtnEliminar)
                    .addComponent(BtnLimpiar))
                .addContainerGap())
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Lista De Vehiculos"));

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
                "Idvehiculo", "Placa", "CapacidadCarga", "TipoVehiculo", "Modelo", "Marca"
            }
        ));
        jTable.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 217, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void PlacajTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PlacajTextFieldActionPerformed

    }//GEN-LAST:event_PlacajTextFieldActionPerformed

    private void ModelojTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ModelojTextFieldActionPerformed

    }//GEN-LAST:event_ModelojTextFieldActionPerformed

    private void jTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableMouseClicked
        try {

            String Placa = (String) jTable.getValueAt(jTable.getSelectedRow(), 0);
            String CapacidadCarga = (String) jTable.getValueAt(jTable.getSelectedRow(), 1);
            String TipoVehiculo = (String) jTable.getValueAt(jTable.getSelectedRow(), 2);
            String Modelo = (String) jTable.getValueAt(jTable.getSelectedRow(), 3);
            String Marca = (String) jTable.getValueAt(jTable.getSelectedRow(), 4);

            PlacajTextField.setText(Placa);
            CapacidadcargajTextField.setText(CapacidadCarga);
            TipovehiculojTextField.setText(TipoVehiculo);
            ModelojTextField.setText(Modelo);
            MarcajTextField.setText(Marca);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error Operacion No Permitida");
        }

    }//GEN-LAST:event_jTableMouseClicked

    private void PlacajTextFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PlacajTextFieldKeyTyped
        char c = evt.getKeyChar();
        if ((c < '0' || c > '9') && (c < 'A' || c > 'Z')) {
            evt.consume();
        }
    }//GEN-LAST:event_PlacajTextFieldKeyTyped

    private void CapacidadcargajTextFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CapacidadcargajTextFieldKeyTyped
        char c = evt.getKeyChar();
        if ((c < '0' || c > '9') && (c < 'A' || c > 'Z')) {
            evt.consume();
        }
    }//GEN-LAST:event_CapacidadcargajTextFieldKeyTyped

    private void TipovehiculojTextFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TipovehiculojTextFieldKeyTyped
        char c = evt.getKeyChar();
        if (c < 'A' || c > 'Z') {
            evt.consume();
        }
    }//GEN-LAST:event_TipovehiculojTextFieldKeyTyped

    private void ModelojTextFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ModelojTextFieldKeyTyped
        char c = evt.getKeyChar();
        if (c < '0' || c > '9') {
            evt.consume();
        }
    }//GEN-LAST:event_ModelojTextFieldKeyTyped

    private void MarcajTextFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MarcajTextFieldKeyTyped
        char c = evt.getKeyChar();
        if (c < 'A' || c > 'Z') {
            evt.consume();
        }
    }//GEN-LAST:event_MarcajTextFieldKeyTyped

    private void BtnGuardarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnGuardarMouseClicked
        if (PlacajTextField.getText().equals("") || CapacidadcargajTextField.getText().equals("") || TipovehiculojTextField.getText().equals("") || ModelojTextField.getText().equals("") || MarcajTextField.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Datos Incompletos", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            String placa, capacidadcarga, tipovehiculo, modelo, marca;

            placa = PlacajTextField.getText();
            capacidadcarga = CapacidadcargajTextField.getText();
            tipovehiculo = TipovehiculojTextField.getText();
            modelo = ModelojTextField.getText();
            marca = MarcajTextField.getText();

            Vehiculos vehiculos = new Vehiculos();
            try {
                vehiculos.Crearvehiculo(placa, capacidadcarga, tipovehiculo, modelo, marca);
            } catch (SQLException ex) {
                Logger.getLogger(VehiculosJInternalFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
            mostrar();

            PlacajTextField.setText("");
            CapacidadcargajTextField.setText("");
            TipovehiculojTextField.setText("");
            ModelojTextField.setText("");
            MarcajTextField.setText("");
        }
    }//GEN-LAST:event_BtnGuardarMouseClicked

    private void BtnModificarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnModificarMouseClicked
        if (PlacajTextField.getText().equals("") || CapacidadcargajTextField.getText().equals("") || TipovehiculojTextField.getText().equals("") || ModelojTextField.getText().equals("") || MarcajTextField.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Datos Incompletos", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            String Placa, CapacidadCarga, TipoVehiculo, Modelo, Marca;

            Placa = PlacajTextField.getText();
            CapacidadCarga = CapacidadcargajTextField.getText();
            TipoVehiculo = TipovehiculojTextField.getText();
            Modelo = ModelojTextField.getText();
            Marca = MarcajTextField.getText();
            Vehiculos vehiculos = new Vehiculos();
            vehiculos.actualizarVehiculos(Placa, CapacidadCarga, TipoVehiculo, Modelo, Marca);
            mostrar();
        }
    }//GEN-LAST:event_BtnModificarMouseClicked

    private void BtnEliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEliminarMouseClicked
        try {
            String Placa;
            Placa = PlacajTextField.getText();
            Vehiculos vehiculos = new Vehiculos();
            vehiculos.eliminarVehiculos("vehiculos", Placa);
            mostrar();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Operacion No Permitida");
        }

        PlacajTextField.setText("");
        CapacidadcargajTextField.setText("");
        TipovehiculojTextField.setText("");
        ModelojTextField.setText("");
        MarcajTextField.setText("");
    }//GEN-LAST:event_BtnEliminarMouseClicked

    private void CapacidadcargajTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CapacidadcargajTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CapacidadcargajTextFieldActionPerformed

    private void BtnLimpiarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnLimpiarMouseClicked

        PlacajTextField.setText("");
        CapacidadcargajTextField.setText("");
        TipovehiculojTextField.setText("");
        ModelojTextField.setText("");
        MarcajTextField.setText("");
    }//GEN-LAST:event_BtnLimpiarMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BtnEliminar;
    private javax.swing.JLabel BtnGuardar;
    private javax.swing.JLabel BtnLimpiar;
    private javax.swing.JLabel BtnModificar;
    private javax.swing.JTextField CapacidadcargajTextField;
    private javax.swing.JTextField MarcajTextField;
    private javax.swing.JTextField ModelojTextField;
    private javax.swing.JTextField PlacajTextField;
    private javax.swing.JTextField TipovehiculojTextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
