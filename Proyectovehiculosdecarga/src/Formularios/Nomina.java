package Formularios;

import clases.Cl_Nomina;
import java.awt.Image;
import java.awt.Toolkit;
import java.sql.SQLException;
import java.util.Calendar;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Nomina extends javax.swing.JFrame {

    public Nomina() {
        initComponents();
        this.setLocationRelativeTo(null);
        mostrar();

    }

    public void mostrar() {
        Cl_Nomina nomina = new Cl_Nomina();
        DefaultTableModel modelo = nomina.MostrarNomina();
        jTable.setModel(modelo);
    }

    @Override
    public Image getIconImage() {
        Image retValue = Toolkit.getDefaultToolkit().
                getImage(ClassLoader.getSystemResource("Imagenes/ICONO.png"));

        return retValue;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        NombreTrabajadorRecibeTextField = new javax.swing.JTextField();
        IdNominajTextField = new javax.swing.JTextField();
        ObservacionGastojTextField = new javax.swing.JTextField();
        NombreGastojTextField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable = new javax.swing.JTable();
        BtnLimpiar = new javax.swing.JLabel();
        BtnAceptar = new javax.swing.JLabel();
        Regresar = new javax.swing.JLabel();
        BtnEliminar = new javax.swing.JLabel();
        BtnModificar = new javax.swing.JLabel();
        BtnGuardar = new javax.swing.JLabel();
        ValorGastojTextField = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        CedulatrabajadorRecibejTextField = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        FechajDateChooser = new com.toedter.calendar.JDateChooser();
        jLabel9 = new javax.swing.JLabel();
        TxtFechajTextField = new javax.swing.JTextField();
        FondojLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setIconImage(getIconImage());
        setIconImages(getIconImages());
        setUndecorated(true);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Nombre Trabajador");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 140, 400, -1));

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 51, 51));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Nomina");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, 900, -1));

        jLabel4.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Selector De Fecha");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 210, 400, -1));

        jLabel5.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Observaciones");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 290, 410, -1));

        jLabel1.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Cedula Trabajador");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 70, 410, -1));

        jLabel6.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Id Nomina");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 70, 400, -1));

        NombreTrabajadorRecibeTextField.setEditable(false);
        NombreTrabajadorRecibeTextField.setBackground(new java.awt.Color(255, 255, 255));
        NombreTrabajadorRecibeTextField.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        NombreTrabajadorRecibeTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NombreTrabajadorRecibeTextField.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        getContentPane().add(NombreTrabajadorRecibeTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 170, 400, 40));

        IdNominajTextField.setEditable(false);
        IdNominajTextField.setBackground(new java.awt.Color(255, 255, 255));
        IdNominajTextField.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        IdNominajTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        IdNominajTextField.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        IdNominajTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IdNominajTextFieldActionPerformed(evt);
            }
        });
        getContentPane().add(IdNominajTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, 400, 40));

        ObservacionGastojTextField.setBackground(new java.awt.Color(255, 255, 255));
        ObservacionGastojTextField.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        ObservacionGastojTextField.setForeground(new java.awt.Color(0, 0, 0));
        ObservacionGastojTextField.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        ObservacionGastojTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ObservacionGastojTextFieldActionPerformed(evt);
            }
        });
        getContentPane().add(ObservacionGastojTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 320, 410, 100));

        NombreGastojTextField.setBackground(new java.awt.Color(255, 255, 255));
        NombreGastojTextField.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        NombreGastojTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NombreGastojTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NombreGastojTextFieldActionPerformed(evt);
            }
        });
        getContentPane().add(NombreGastojTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 240, 410, 40));

        jTable = new javax.swing.JTable();
        jTable = new javax.swing.JTable(){
            public  boolean isCellEditable(int row, int col)
            {
                for (int i=0; i<jTable.getRowCount(); i++)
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
        jTable.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        jTable.setForeground(new java.awt.Color(0, 0, 0));
        jTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id Nomina", "Id Trabajador", "Fecha", "Nombre Gasto", "Valor", "Observaciones"
            }
        ));
        jTable.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable);
        if (jTable.getColumnModel().getColumnCount() > 0) {
            jTable.getColumnModel().getColumn(0).setResizable(false);
            jTable.getColumnModel().getColumn(1).setResizable(false);
            jTable.getColumnModel().getColumn(3).setResizable(false);
        }

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 510, 900, 220));

        BtnLimpiar.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        BtnLimpiar.setForeground(new java.awt.Color(0, 0, 0));
        BtnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/BtnLimpiar.png"))); // NOI18N
        BtnLimpiar.setText("Limpiar");
        BtnLimpiar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnLimpiar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnLimpiarMouseClicked(evt);
            }
        });
        getContentPane().add(BtnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 450, -1, -1));

        BtnAceptar.setBackground(new java.awt.Color(255, 255, 255));
        BtnAceptar.setFont(new java.awt.Font("SansSerif", 0, 20)); // NOI18N
        BtnAceptar.setForeground(new java.awt.Color(0, 0, 0));
        BtnAceptar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        BtnAceptar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Btn_Buscar.png"))); // NOI18N
        BtnAceptar.setText("Buscar Trabajador");
        BtnAceptar.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED));
        BtnAceptar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnAceptar.setFocusCycleRoot(true);
        BtnAceptar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnAceptarMouseClicked(evt);
            }
        });
        getContentPane().add(BtnAceptar, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 150, 410, -1));

        Regresar.setBackground(new java.awt.Color(255, 255, 255));
        Regresar.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        Regresar.setForeground(new java.awt.Color(0, 0, 0));
        Regresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Btn_Regresar.png"))); // NOI18N
        Regresar.setText("Regresar");
        Regresar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Regresar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                RegresarMouseClicked(evt);
            }
        });
        getContentPane().add(Regresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        BtnEliminar.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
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
        getContentPane().add(BtnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 450, -1, -1));

        BtnModificar.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        BtnModificar.setForeground(new java.awt.Color(0, 0, 0));
        BtnModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Btn Modificar.png"))); // NOI18N
        BtnModificar.setText("Modificar");
        BtnModificar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnModificar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnModificarMouseClicked(evt);
            }
        });
        getContentPane().add(BtnModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 450, -1, -1));

        BtnGuardar.setBackground(new java.awt.Color(255, 255, 255));
        BtnGuardar.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        BtnGuardar.setForeground(new java.awt.Color(0, 0, 0));
        BtnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Btn_Guardar.png"))); // NOI18N
        BtnGuardar.setText("Guardar");
        BtnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnGuardar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnGuardarMouseClicked(evt);
            }
        });
        getContentPane().add(BtnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 450, -1, -1));

        ValorGastojTextField.setBackground(new java.awt.Color(255, 255, 255));
        ValorGastojTextField.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        ValorGastojTextField.setForeground(new java.awt.Color(0, 0, 0));
        ValorGastojTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        ValorGastojTextField.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        ValorGastojTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ValorGastojTextFieldActionPerformed(evt);
            }
        });
        ValorGastojTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                ValorGastojTextFieldKeyTyped(evt);
            }
        });
        getContentPane().add(ValorGastojTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 310, 400, 40));

        jLabel7.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Valor");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 280, 400, -1));

        CedulatrabajadorRecibejTextField.setEditable(false);
        CedulatrabajadorRecibejTextField.setBackground(new java.awt.Color(255, 255, 255));
        CedulatrabajadorRecibejTextField.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        CedulatrabajadorRecibejTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        CedulatrabajadorRecibejTextField.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        getContentPane().add(CedulatrabajadorRecibejTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 100, 410, 40));

        jLabel8.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Nombre Gasto");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 210, 410, -1));

        FechajDateChooser.setBackground(new java.awt.Color(255, 255, 255));
        FechajDateChooser.setForeground(new java.awt.Color(0, 0, 0));
        FechajDateChooser.setToolTipText("");
        FechajDateChooser.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        getContentPane().add(FechajDateChooser, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 240, 400, 40));

        jLabel9.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("Fecha");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 350, 400, 30));

        TxtFechajTextField.setEditable(false);
        TxtFechajTextField.setBackground(new java.awt.Color(255, 255, 255));
        TxtFechajTextField.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        TxtFechajTextField.setForeground(new java.awt.Color(0, 0, 0));
        TxtFechajTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TxtFechajTextField.setToolTipText("");
        TxtFechajTextField.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        getContentPane().add(TxtFechajTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 380, 400, 40));

        FondojLabel.setBackground(new java.awt.Color(255, 255, 255));
        FondojLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Fondo blanco GRande.jpg"))); // NOI18N
        FondojLabel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        FondojLabel.setMaximumSize(new java.awt.Dimension(2147483647, 2147483647));
        FondojLabel.setPreferredSize(new java.awt.Dimension(1000, 750));
        getContentPane().add(FondojLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 750));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void IdNominajTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IdNominajTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IdNominajTextFieldActionPerformed

    private void NombreGastojTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NombreGastojTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NombreGastojTextFieldActionPerformed

    private void BtnLimpiarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnLimpiarMouseClicked
        IdNominajTextField.setText("");
        CedulatrabajadorRecibejTextField.setText("");
        TxtFechajTextField.setText("");
        NombreGastojTextField.setText("");
        ObservacionGastojTextField.setText("");
        ValorGastojTextField.setText("");
    }//GEN-LAST:event_BtnLimpiarMouseClicked

    private void RegresarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RegresarMouseClicked
        if (evt.getClickCount() == 2) {
            MDIPrincipal ventana;
            ventana = new MDIPrincipal();
            ventana.setVisible(true);
            this.hide();
        }
    }//GEN-LAST:event_RegresarMouseClicked

    private void BtnModificarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnModificarMouseClicked
        if (CedulatrabajadorRecibejTextField.getText().equals("") || NombreGastojTextField.getText().equals("") || ValorGastojTextField.getText().equals("") || ObservacionGastojTextField.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Datos Incompletos", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            int Idnomina;
            String Cedulatrabajador, Fecha, Nombregasto, Observaciongasto;
            double Valorgasto;
            Idnomina = Integer.parseInt(IdNominajTextField.getText());
            Cedulatrabajador = CedulatrabajadorRecibejTextField.getText();
            Fecha = TxtFechajTextField.getText();
            Nombregasto = NombreGastojTextField.getText();
            Observaciongasto = ObservacionGastojTextField.getText();
            Valorgasto = Double.parseDouble(ValorGastojTextField.getText());
            Cl_Nomina Nomina = new Cl_Nomina();
            Nomina.ActualizarNomina(Idnomina, Cedulatrabajador, Fecha, Nombregasto, Observaciongasto, Valorgasto);
            mostrar();
        }
    }//GEN-LAST:event_BtnModificarMouseClicked

    private void BtnEliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEliminarMouseClicked
        try {
            int Idnomina;
            Idnomina = Integer.parseInt(IdNominajTextField.getText());
            Cl_Nomina nomina = new Cl_Nomina();
            nomina.EliminarNomina("nomina", Idnomina);
            mostrar();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Operacion No Permitida");
        }
    }//GEN-LAST:event_BtnEliminarMouseClicked

    private void BtnGuardarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnGuardarMouseClicked
        if (CedulatrabajadorRecibejTextField.getText().equals("") || NombreGastojTextField.getText().equals("") || ValorGastojTextField.getText().equals("") || ObservacionGastojTextField.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Datos Incompletos", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            String Cedulatrabajador, Nombregasto, Observaciongasto;
            double Valorgasto;
            String dia = Integer.toString(FechajDateChooser.getCalendar().get(Calendar.DAY_OF_MONTH));
            String mes = Integer.toString(FechajDateChooser.getCalendar().get(Calendar.MONTH) + 1);
            String year = Integer.toString(FechajDateChooser.getCalendar().get(Calendar.YEAR));
            String Fecha = (dia + "/" + mes + "/" + year);
            TxtFechajTextField.setText(Fecha);
            Cedulatrabajador = CedulatrabajadorRecibejTextField.getText();
            Fecha = TxtFechajTextField.getText();

            Nombregasto = NombreGastojTextField.getText();
            Valorgasto = Double.parseDouble(ValorGastojTextField.getText());
            Observaciongasto = ObservacionGastojTextField.getText();
            Cl_Nomina nomina;
            nomina = new Cl_Nomina();
            nomina.Añadirnomina(Cedulatrabajador, Fecha, Nombregasto, Observaciongasto, Valorgasto);
            mostrar();
        }

    }//GEN-LAST:event_BtnGuardarMouseClicked

    private void ObservacionGastojTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ObservacionGastojTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ObservacionGastojTextFieldActionPerformed

    private void ValorGastojTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ValorGastojTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ValorGastojTextFieldActionPerformed

    private void BtnAceptarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnAceptarMouseClicked
        ListaTrabajadores ventana;
        ventana = new ListaTrabajadores();
        ventana.setVisible(true);
        this.hide();
    }//GEN-LAST:event_BtnAceptarMouseClicked

    private void jTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableMouseClicked
        String Idnomina, Cedulatrabajador, Fecha, Nombregasto, Observaciongasto, Valorgasto;
        Idnomina = (String) jTable.getValueAt(jTable.getSelectedRow(), 0);
        Cedulatrabajador = (String) jTable.getValueAt(jTable.getSelectedRow(), 1);
        Fecha = (String) jTable.getValueAt(jTable.getSelectedRow(), 2);
        Nombregasto = (String) jTable.getValueAt(jTable.getSelectedRow(), 3);
        Observaciongasto = (String) jTable.getValueAt(jTable.getSelectedRow(), 4);
        Valorgasto = (String) jTable.getValueAt(jTable.getSelectedRow(), 5);

        IdNominajTextField.setText(Idnomina);
        CedulatrabajadorRecibejTextField.setText(Cedulatrabajador);
        TxtFechajTextField.setText(Fecha);
        NombreGastojTextField.setText(Nombregasto);
        ObservacionGastojTextField.setText(Observaciongasto);
        ValorGastojTextField.setText(Valorgasto);
    }//GEN-LAST:event_jTableMouseClicked

    private void ValorGastojTextFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ValorGastojTextFieldKeyTyped
        char c = evt.getKeyChar();
        if (c < '0' || c > '9') {
            evt.consume();
        }
    }//GEN-LAST:event_ValorGastojTextFieldKeyTyped

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new Nomina().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BtnAceptar;
    private javax.swing.JLabel BtnEliminar;
    private javax.swing.JLabel BtnGuardar;
    private javax.swing.JLabel BtnLimpiar;
    private javax.swing.JLabel BtnModificar;
    public static javax.swing.JTextField CedulatrabajadorRecibejTextField;
    private com.toedter.calendar.JDateChooser FechajDateChooser;
    private javax.swing.JLabel FondojLabel;
    private javax.swing.JTextField IdNominajTextField;
    private javax.swing.JTextField NombreGastojTextField;
    public static javax.swing.JTextField NombreTrabajadorRecibeTextField;
    private javax.swing.JTextField ObservacionGastojTextField;
    private javax.swing.JLabel Regresar;
    private javax.swing.JTextField TxtFechajTextField;
    private javax.swing.JTextField ValorGastojTextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable;
    // End of variables declaration//GEN-END:variables
}
