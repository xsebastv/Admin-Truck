package Formularios;

import clases.Cl_Viajes;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ItemEvent;
import java.sql.SQLException;
import java.util.Calendar;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Viajes extends javax.swing.JFrame {

    public Viajes() {
        initComponents();
        this.setLocationRelativeTo(null);
        mostrar();
    }

    public void mostrar() {
        Cl_Viajes viajes = new Cl_Viajes();
        DefaultTableModel modelo = viajes.MostrarViajes();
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
        jLabel6 = new javax.swing.JLabel();
        CedulaTrabajadorRecibejTextField = new javax.swing.JTextField();
        IdViajejTextField = new javax.swing.JTextField();
        NumeroManifiestojTextField = new javax.swing.JTextField();
        PlacaRecibejTextField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable = new javax.swing.JTable();
        BtnLimpiar = new javax.swing.JLabel();
        Btnbuscarvehiculo = new javax.swing.JLabel();
        Regresar = new javax.swing.JLabel();
        BtnEliminar = new javax.swing.JLabel();
        BtnModificar = new javax.swing.JLabel();
        BtnGuardar = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        BtnBuscarTrabajador = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        cbDepartamento = new javax.swing.JComboBox();
        cbMunicipio = new javax.swing.JComboBox();
        jLabel12 = new javax.swing.JLabel();
        FechajDateChooser = new com.toedter.calendar.JDateChooser();
        jLabel8 = new javax.swing.JLabel();
        TxtFechajTextField = new javax.swing.JTextField();
        ValorFletejTextField = new javax.swing.JTextField();
        FondojLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setAutoRequestFocus(false);
        setBackground(new java.awt.Color(255, 255, 255));
        setExtendedState(5);
        setIconImage(getIconImage());
        setIconImages(getIconImages());
        setUndecorated(true);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Numero Manifiesto");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, 330, 30));

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Viajes");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 1080, -1));

        jLabel4.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Placa");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 80, 340, -1));

        jLabel5.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Municipio");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 250, 340, -1));

        jLabel6.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Id Viaje");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, 330, -1));

        CedulaTrabajadorRecibejTextField.setEditable(false);
        CedulaTrabajadorRecibejTextField.setBackground(new java.awt.Color(255, 255, 255));
        CedulaTrabajadorRecibejTextField.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        CedulaTrabajadorRecibejTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        CedulaTrabajadorRecibejTextField.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        getContentPane().add(CedulaTrabajadorRecibejTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 110, 340, 40));

        IdViajejTextField.setEditable(false);
        IdViajejTextField.setBackground(new java.awt.Color(255, 255, 255));
        IdViajejTextField.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        IdViajejTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        IdViajejTextField.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        IdViajejTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IdViajejTextFieldActionPerformed(evt);
            }
        });
        getContentPane().add(IdViajejTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 330, 40));

        NumeroManifiestojTextField.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        NumeroManifiestojTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NumeroManifiestojTextField.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        NumeroManifiestojTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NumeroManifiestojTextFieldActionPerformed(evt);
            }
        });
        getContentPane().add(NumeroManifiestojTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 190, 330, 40));

        PlacaRecibejTextField.setEditable(false);
        PlacaRecibejTextField.setBackground(new java.awt.Color(255, 255, 255));
        PlacaRecibejTextField.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        PlacaRecibejTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        PlacaRecibejTextField.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        PlacaRecibejTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PlacaRecibejTextFieldActionPerformed(evt);
            }
        });
        getContentPane().add(PlacaRecibejTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 110, 340, 40));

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
        jTable.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id Viaje", "Cedula Trabajador", "Placa", "Numero Manifiesto", "Departamento", "Municipio", "Observacion Viaje", "Valor Viaje"
            }
        ));
        jTable.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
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

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 480, 1080, 240));

        BtnLimpiar.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        BtnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        BtnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/BtnLimpiar.png"))); // NOI18N
        BtnLimpiar.setText("Limpiar");
        BtnLimpiar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        BtnLimpiar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnLimpiarMouseClicked(evt);
            }
        });
        getContentPane().add(BtnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 420, -1, -1));

        Btnbuscarvehiculo.setBackground(new java.awt.Color(255, 255, 255));
        Btnbuscarvehiculo.setFont(new java.awt.Font("SansSerif", 0, 20)); // NOI18N
        Btnbuscarvehiculo.setForeground(new java.awt.Color(255, 255, 255));
        Btnbuscarvehiculo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Btnbuscarvehiculo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Btn_Buscar.png"))); // NOI18N
        Btnbuscarvehiculo.setText("Buscar Vehiculo");
        Btnbuscarvehiculo.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED));
        Btnbuscarvehiculo.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        Btnbuscarvehiculo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnbuscarvehiculoMouseClicked(evt);
            }
        });
        getContentPane().add(Btnbuscarvehiculo, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 170, 340, 60));

        Regresar.setBackground(new java.awt.Color(255, 255, 255));
        Regresar.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        Regresar.setForeground(new java.awt.Color(255, 255, 255));
        Regresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Btn_Regresar.png"))); // NOI18N
        Regresar.setText("Regresar");
        Regresar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        Regresar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                RegresarMouseClicked(evt);
            }
        });
        getContentPane().add(Regresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, 60));

        BtnEliminar.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        BtnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        BtnEliminar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        BtnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Btn_Eliminar.png"))); // NOI18N
        BtnEliminar.setText("Eliminar");
        BtnEliminar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        BtnEliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnEliminarMouseClicked(evt);
            }
        });
        getContentPane().add(BtnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 420, -1, -1));

        BtnModificar.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        BtnModificar.setForeground(new java.awt.Color(255, 255, 255));
        BtnModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Btn Modificar.png"))); // NOI18N
        BtnModificar.setText("Modificar");
        BtnModificar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        BtnModificar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnModificarMouseClicked(evt);
            }
        });
        getContentPane().add(BtnModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 420, -1, 50));

        BtnGuardar.setBackground(new java.awt.Color(255, 255, 255));
        BtnGuardar.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        BtnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        BtnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Btn_Guardar.png"))); // NOI18N
        BtnGuardar.setText("Guardar");
        BtnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        BtnGuardar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnGuardarMouseClicked(evt);
            }
        });
        getContentPane().add(BtnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 420, -1, -1));

        jLabel7.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Cedula Trabajador");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 80, 340, -1));

        BtnBuscarTrabajador.setBackground(new java.awt.Color(255, 255, 255));
        BtnBuscarTrabajador.setFont(new java.awt.Font("SansSerif", 0, 20)); // NOI18N
        BtnBuscarTrabajador.setForeground(new java.awt.Color(255, 255, 255));
        BtnBuscarTrabajador.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        BtnBuscarTrabajador.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Btn_Buscar.png"))); // NOI18N
        BtnBuscarTrabajador.setText("Buscar Trabajador");
        BtnBuscarTrabajador.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED));
        BtnBuscarTrabajador.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        BtnBuscarTrabajador.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnBuscarTrabajadorMouseClicked(evt);
            }
        });
        getContentPane().add(BtnBuscarTrabajador, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 170, 340, 60));

        jLabel9.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("Valor Flete");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 340, 330, -1));

        jLabel10.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("Departamento");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 250, 340, -1));

        cbDepartamento.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        cbDepartamento.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Seleccione Un Departamento", "91-AMAZONAS", "5-ANTIOQUIA", "81-ARAUCA", "88-ARCHIPIÉLAGO DE SAN ANDRÉS, PROVIDENCIA Y SANTA CATALINA", "8-ATLÁNTICO", "11-BOGOTÁ, D.C.", "13-BOLÍVAR", "15-BOYACÁ", "17-CALDAS", "18-CAQUETÁ", "85-CASANARE", "19-CAUCA", "20-CESAR", "27-CHOCÓ", "23-CÓRDOBA", "25-CUNDINAMARCA", "94-GUAINÍA", "95-GUAVIARE", "41-HUILA", "44-LA GUAJIRA", "47-MAGDALENA", "50-META", "52-NARIÑO", "54-NORTE DE SANTANDER", "86-PUTUMAYO", "63-QUINDIO", "66-RISARALDA", "68-SANTANDER", "70-SUCRE", "73-TOLIMA", "76-VALLE DEL CAUCA", "97-VAUPÉS", "99-VICHADA" }));
        cbDepartamento.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        cbDepartamento.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDepartamentoItemStateChanged(evt);
            }
        });
        cbDepartamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbDepartamentoActionPerformed(evt);
            }
        });
        getContentPane().add(cbDepartamento, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 290, 340, 40));

        cbMunicipio.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        cbMunicipio.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Seleccione Un Municipio" }));
        cbMunicipio.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        cbMunicipio.setPreferredSize(new java.awt.Dimension(150, 20));
        cbMunicipio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbMunicipioActionPerformed(evt);
            }
        });
        getContentPane().add(cbMunicipio, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 290, 340, 40));

        jLabel12.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("Seleccion De Fecha");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 250, 330, -1));

        FechajDateChooser.setBackground(new java.awt.Color(255, 255, 255));
        FechajDateChooser.setDateFormatString("dd/MM/yyyy");
        FechajDateChooser.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        FechajDateChooser.setMinSelectableDate(new java.util.Date(1651384905000L));
        getContentPane().add(FechajDateChooser, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 290, 330, 40));

        jLabel8.setBackground(new java.awt.Color(255, 255, 255));
        jLabel8.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Fecha");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 340, 340, 30));

        TxtFechajTextField.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        TxtFechajTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TxtFechajTextField.setToolTipText("");
        getContentPane().add(TxtFechajTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 370, 340, 40));

        ValorFletejTextField.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        ValorFletejTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        ValorFletejTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                ValorFletejTextFieldKeyTyped(evt);
            }
        });
        getContentPane().add(ValorFletejTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 370, 330, 40));

        FondojLabel.setBackground(new java.awt.Color(255, 255, 255));
        FondojLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        FondojLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Sin título (1150 × 750 px).jpg"))); // NOI18N
        FondojLabel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        FondojLabel.setMaximumSize(new java.awt.Dimension(2147483647, 2147483647));
        FondojLabel.setPreferredSize(new java.awt.Dimension(1000, 750));
        getContentPane().add(FondojLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1150, 750));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void NumeroManifiestojTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NumeroManifiestojTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NumeroManifiestojTextFieldActionPerformed

    private void IdViajejTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IdViajejTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IdViajejTextFieldActionPerformed

    private void PlacaRecibejTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PlacaRecibejTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PlacaRecibejTextFieldActionPerformed

    private void BtnLimpiarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnLimpiarMouseClicked
        IdViajejTextField.setText("");
        CedulaTrabajadorRecibejTextField.setText("");
        PlacaRecibejTextField.setText("");
        NumeroManifiestojTextField.setText("");
        cbMunicipio.setSelectedItem("Seleccione Un Municipio");
        cbDepartamento.setSelectedItem("Seleccione Un Departamento");
        ValorFletejTextField.setText("");
        TxtFechajTextField.setText("");
        FechajDateChooser.setDateFormatString(TxtFechajTextField.getText());
    }//GEN-LAST:event_BtnLimpiarMouseClicked

    private void RegresarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RegresarMouseClicked
        if (evt.getClickCount() == 2) {
            MDIPrincipal ventana;
            ventana = new MDIPrincipal();
            ventana.setVisible(false);
            this.hide();
        }
    }//GEN-LAST:event_RegresarMouseClicked

    private void BtnModificarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnModificarMouseClicked
        if (IdViajejTextField.getText().equals("") || PlacaRecibejTextField.getText().equals("") || CedulaTrabajadorRecibejTextField.getText().equals("") || cbDepartamento.getSelectedItem().equals("Seleccione Un Departamento") || cbMunicipio.getSelectedItem().equals("") || TxtFechajTextField.getText().equals("") || NumeroManifiestojTextField.getText().equals("") || ValorFletejTextField.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Datos Incompletos", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
        int Idviaje;
        String Placa, Cedulatrabajador, Fecha, Departamento, Municipio, Nummanifiesto;
        double Valorflete;
        Idviaje = Integer.parseInt(IdViajejTextField.getText());
        Placa = PlacaRecibejTextField.getText();
        Cedulatrabajador = CedulaTrabajadorRecibejTextField.getText();
        Departamento = cbDepartamento.getSelectedItem().toString();
        Municipio = cbMunicipio.getSelectedItem().toString();
        Fecha = TxtFechajTextField.getText();
        Nummanifiesto = NumeroManifiestojTextField.getText();
        Valorflete = Double.parseDouble(ValorFletejTextField.getText());
        Cl_Viajes viajes = new Cl_Viajes();
        viajes.ActualizarViajes(Idviaje, Placa, Cedulatrabajador, Departamento, Municipio, Fecha, Nummanifiesto, Valorflete);
        mostrar();
}
    }//GEN-LAST:event_BtnModificarMouseClicked

    private void BtnEliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEliminarMouseClicked
        try {
            int Idviaje;
            Idviaje = Integer.parseInt(IdViajejTextField.getText());
            Cl_Viajes viajes = new Cl_Viajes();
            viajes.EliminarViaje("viajes", Idviaje);
            mostrar();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Operacion No Permitida");
        }
        IdViajejTextField.setText("");
        CedulaTrabajadorRecibejTextField.setText("");
        PlacaRecibejTextField.setText("");
        NumeroManifiestojTextField.setText("");
        cbDepartamento.setSelectedItem("Seleccione Un Departamento");
        ValorFletejTextField.setText("");
        TxtFechajTextField.setText("");
        FechajDateChooser.setDateFormatString(TxtFechajTextField.getText());
    }//GEN-LAST:event_BtnEliminarMouseClicked

    private void BtnGuardarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnGuardarMouseClicked
if ( PlacaRecibejTextField.getText().equals("") || CedulaTrabajadorRecibejTextField.getText().equals("") || cbDepartamento.getSelectedItem().equals("") || cbMunicipio.getSelectedItem().equals("")|| FechajDateChooser.getDateFormatString().equals("") || NumeroManifiestojTextField.getText().equals("")|| ValorFletejTextField.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Datos Incompletos", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
        String Placa, Cedulatrabajador, Departamento, Municipio, Nummanifiesto;
        double Valorflete;
        String dia = Integer.toString(FechajDateChooser.getCalendar().get(Calendar.DAY_OF_MONTH));
        String mes = Integer.toString(FechajDateChooser.getCalendar().get(Calendar.MONTH) + 1);
        String year = Integer.toString(FechajDateChooser.getCalendar().get(Calendar.YEAR));
        String Fecha = (dia + "/" + mes + "/" + year);
        TxtFechajTextField.setText(Fecha);
        Placa = PlacaRecibejTextField.getText();
        Cedulatrabajador = CedulaTrabajadorRecibejTextField.getText();
        Departamento = cbDepartamento.getSelectedItem().toString();
        Municipio = cbMunicipio.getSelectedItem().toString();
        Fecha = TxtFechajTextField.getText();
        Nummanifiesto = NumeroManifiestojTextField.getText();
        Valorflete = Double.parseDouble(ValorFletejTextField.getText());
        Cl_Viajes viajes;
        viajes = new Cl_Viajes();
        viajes.Añadirviaje(Placa, Cedulatrabajador, Departamento, Municipio, Fecha, Nummanifiesto, Valorflete);
        mostrar();
        IdViajejTextField.setText("");
        CedulaTrabajadorRecibejTextField.setText("");
        PlacaRecibejTextField.setText("");
        NumeroManifiestojTextField.setText("");
        cbDepartamento.setSelectedItem("Seleccione Un Departamento");
        cbMunicipio.setToolTipText("Seleccione Un Municipio");
        ValorFletejTextField.setText("");
        TxtFechajTextField.setText("");
        FechajDateChooser.setDateFormatString(TxtFechajTextField.getText());
}
    }//GEN-LAST:event_BtnGuardarMouseClicked

    private void BtnbuscarvehiculoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnbuscarvehiculoMouseClicked
        ListaVehiculos2 ventana;
        ventana = new ListaVehiculos2();
        ventana.setVisible(true);
        this.hide();
    }//GEN-LAST:event_BtnbuscarvehiculoMouseClicked

    private void cbDepartamentoItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDepartamentoItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            if (this.cbDepartamento.getSelectedIndex() > 0) {
                this.cbMunicipio.setModel(new DefaultComboBoxModel(this.getMunicipio(this.cbDepartamento.getSelectedItem().toString())));
            }
        }
    }//GEN-LAST:event_cbDepartamentoItemStateChanged
    public String[] getMunicipio(String Departamento) {

        String[] Municipioamazonas = new String[2];
        if (Departamento.equalsIgnoreCase("91-AMAZONAS")) {
            Municipioamazonas[0] = "503-Leticia";
            Municipioamazonas[1] = "708-Puerto Nariño";
            return Municipioamazonas;
        }

        String[] Municipioantioquia;
        Municipioantioquia = new String[127];
        if (Departamento.equalsIgnoreCase("5-ANTIOQUIA")) {
            Municipioantioquia[0] = "1-Abriaquí";
            Municipioantioquia[1] = "20-Alejandria";
            Municipioantioquia[2] = "30-Amagá";
            Municipioantioquia[3] = "31-Amalfi";
            Municipioantioquia[4] = "36-Andes";
            Municipioantioquia[5] = "37-Angelópolis";
            Municipioantioquia[6] = "31-Amalfi";
            Municipioantioquia[7] = "36-Andes";
            Municipioantioquia[8] = "37-Angelópolis";
            Municipioantioquia[9] = "38-Angostura";
            Municipioantioquia[10] = "40-Anorí";
            Municipioantioquia[11] = "44-Anzá";
            Municipioantioquia[12] = "45-Apartadó";
            Municipioantioquia[13] = "57-Arboletes";
            Municipioantioquia[14] = "60-Argelia";
            Municipioantioquia[15] = "65-Armenia";
            Municipioantioquia[16] = "81-Barbosa";
            Municipioantioquia[17] = "91-Bello";
            Municipioantioquia[18] = "92-Belmira";
            Municipioantioquia[19] = "100-Betania";
            Municipioantioquia[20] = "102-Betulia";
            Municipioantioquia[21] = "110-Bolívar";
            Municipioantioquia[22] = "116-Briceño";
            Municipioantioquia[23] = "129-Burítica";
            Municipioantioquia[24] = "135-Caicedo";
            Municipioantioquia[25] = "144-Caldas";
            Municipioantioquia[26] = "151-Campamento";
            Municipioantioquia[27] = "162-Caracolí";
            Municipioantioquia[28] = "163-Caramanta";
            Municipioantioquia[29] = "165-Carepa";
            Municipioantioquia[30] = "168-Carmen de Viboral";
            Municipioantioquia[31] = "170-Carolina";
            Municipioantioquia[32] = "177-Caucasia";
            Municipioantioquia[33] = "178-Cañasgordas";
            Municipioantioquia[34] = "190-Chigorodó";
            Municipioantioquia[35] = "217-Cisneros";
            Municipioantioquia[36] = "222-Cocorná";
            Municipioantioquia[37] = "229-Concepción";
            Municipioantioquia[38] = "231-Concordia";
            Municipioantioquia[39] = "239-Copacabana";
            Municipioantioquia[40] = "267-Cáceres";
            Municipioantioquia[41] = "276-Dabeiba";
            Municipioantioquia[42] = "281-Don Matías";
            Municipioantioquia[43] = "285-Ebéjico";
            Municipioantioquia[44] = "286-El Bagre";
            Municipioantioquia[45] = "329-Entrerríos";
            Municipioantioquia[46] = "330-Envigado";
            Municipioantioquia[47] = "348-Fredonia";
            Municipioantioquia[48] = "350-Frontino";
            Municipioantioquia[49] = "371-Giraldo";
            Municipioantioquia[50] = "373-Girardota";
            Municipioantioquia[51] = "377-Granada";
            Municipioantioquia[52] = "387-Guadalupe";
            Municipioantioquia[53] = "399-Guarne";
            Municipioantioquia[54] = "401-Guatapé";
            Municipioantioquia[55] = "416-Gómez Plata";
            Municipioantioquia[56] = "422-Heliconia";
            Municipioantioquia[57] = "425-Hispania";
            Municipioantioquia[58] = "437-Itagüí";
            Municipioantioquia[59] = "438-Ituango";
            Municipioantioquia[60] = "442-Jardín";
            Municipioantioquia[61] = "444-Jericó";
            Municipioantioquia[62] = "457-La Ceja";
            Municipioantioquia[63] = "463-La Estrella";
            Municipioantioquia[64] = "477-La Pintada";
            Municipioantioquia[65] = "485-La Unión";
            Municipioantioquia[66] = "504-Liborina";
            Municipioantioquia[67] = "519-Maceo";
            Municipioantioquia[68] = "538-Marinilla";
            Municipioantioquia[69] = "547-Medellín";
            Municipioantioquia[70] = "569-Montebello";
            Municipioantioquia[71] = "584-Murindó";
            Municipioantioquia[72] = "585-Mutatá";
            Municipioantioquia[73] = "589-Nariño";
            Municipioantioquia[74] = "593-Nechí";
            Municipioantioquia[75] = "594-Necoclí";
            Municipioantioquia[76] = "615-Olaya";
            Municipioantioquia[77] = "656-Peque";
            Municipioantioquia[78] = "659-Peñol";
            Municipioantioquia[79] = "689-Pueblorrico";
            Municipioantioquia[80] = "694-Puerto Berrío";
            Municipioantioquia[81] = "707-Puerto Nare";
            Municipioantioquia[82] = "716-Puerto Triunfo";
            Municipioantioquia[83] = "738-Remedios";
            Municipioantioquia[84] = "743-Retiro";
            Municipioantioquia[85] = "764-Ríonegro";
            Municipioantioquia[86] = "768-Sabanalarga";
            Municipioantioquia[87] = "772-Sabaneta";
            Municipioantioquia[88] = "781-Salgar";
            Municipioantioquia[89] = "790-San Andrés de Cuerquía";
            Municipioantioquia[90] = "800-San Carlos";
            Municipioantioquia[91] = "810-San Francisco";
            Municipioantioquia[92] = "816-San Jerónimo";
            Municipioantioquia[93] = "820-San José de Montaña";
            Municipioantioquia[94] = "831-San Juan de Urabá";
            Municipioantioquia[95] = "836-San Luís";
            Municipioantioquia[96] = "851-San Pedro";
            Municipioantioquia[97] = "855-San Pedro de Urabá";
            Municipioantioquia[98] = "857-San Rafael";
            Municipioantioquia[99] = "858-San Roque";
            Municipioantioquia[100] = "861-San Vicente";
            Municipioantioquia[101] = "867-Santa Bárbara";
            Municipioantioquia[102] = "872-Santa Fé de Antioquia";
            Municipioantioquia[103] = "883-Santa Rosa de Osos";
            Municipioantioquia[104] = "892-Santo Domingo";
            Municipioantioquia[105] = "894-Santuario";
            Municipioantioquia[106] = "902-Segovia";
            Municipioantioquia[107] = "928-Sonsón";
            Municipioantioquia[108] = "929-Sopetrán";
            Municipioantioquia[109] = "965-Tarazá";
            Municipioantioquia[110] = "967-Tarso";
            Municipioantioquia[111] = "991-Titiribí";
            Municipioantioquia[112] = "996-Toledo";
            Municipioantioquia[113] = "1017-Turbo";
            Municipioantioquia[114] = "1022-Támesis";
            Municipioantioquia[115] = "1031-Uramita";
            Municipioantioquia[116] = "1034-Urrao";
            Municipioantioquia[117] = "1037-Valdivia";
            Municipioantioquia[118] = "1043-Valparaiso";
            Municipioantioquia[119] = "1045-Vegachí";
            Municipioantioquia[120] = "1047-Venecia";
            Municipioantioquia[121] = "1054-Vigía del Fuerte";
            Municipioantioquia[122] = "1081-Yalí";
            Municipioantioquia[123] = "1082-Yarumal";
            Municipioantioquia[124] = "1083-Yolombó";
            Municipioantioquia[125] = "1084-Yondó (Casabe)";
            Municipioantioquia[126] = "1091-Zaragoza";

            return Municipioantioquia;
        }
        String[] Municipioarauca = new String[7];
        if (Departamento.equalsIgnoreCase("81-ARAUCA")) {
            Municipioarauca[0] = "52-Arauca";
            Municipioarauca[1] = "53-Arauquita";
            Municipioarauca[2] = "251-Cravo Norte";
            Municipioarauca[3] = "345-Fortúl";
            Municipioarauca[4] = "712-Puerto Rondón";
            Municipioarauca[5] = "897-Saravena";
            Municipioarauca[6] = "961-Tame";
            return Municipioarauca;
        }
        String[] Municipiosanandresyprovidencia = new String[1];
        if (Departamento.equalsIgnoreCase("88-ARCHIPIÉLAGO DE SAN ANDRÉS, PROVIDENCIA Y SANTA CATALINA")) {
            Municipiosanandresyprovidencia[0] = "685-Providencia";
            return Municipiosanandresyprovidencia;
        }
        String[] Municipioatlantico = new String[23];
        if (Departamento.equalsIgnoreCase("8-ATLÁNTICO")) {
            Municipioatlantico[0] = "78-Baranoa";
            Municipioatlantico[1] = "88-Barranquilla";
            Municipioatlantico[2] = "152-Campo de la Cruz";
            Municipioatlantico[3] = "156-Candelaria";
            Municipioatlantico[4] = "362-Galapa";
            Municipioatlantico[5] = "449-Juan de Acosta";
            Municipioatlantico[6] = "513-Luruaco";
            Municipioatlantico[7] = "527-Malambo";
            Municipioatlantico[8] = "529-Manatí";
            Municipioatlantico[9] = "637-Palmar de Varela";
            Municipioatlantico[10] = "668-Piojo";
            Municipioatlantico[11] = "677-Polonuevo";
            Municipioatlantico[12] = "678-Ponedera";
            Municipioatlantico[13] = "698-Puerto Colombia";
            Municipioatlantico[14] = "740-Repelón";
            Municipioatlantico[15] = "767-Sabanagrande";
            Municipioatlantico[16] = "769-Sabanalarga";
            Municipioatlantico[17] = "876-Santa Lucía";
            Municipioatlantico[18] = "893-Santo Tomás";
            Municipioatlantico[19] = "925-Soledad";
            Municipioatlantico[20] = "938-Suan";
            Municipioatlantico[21] = "1009-Tubará";
            Municipioatlantico[22] = "1036-Usiacuri";

            return Municipioatlantico;
        }
        String[] Municipiobogota = new String[1];
        if (Departamento.equalsIgnoreCase("11-BOGOTÁ, D.C.")) {
            Municipiobogota[0] = "107-Bogotá D.C.";
            return Municipiobogota;
        }
        String[] Municipiobolivar = new String[46];
        if (Departamento.equalsIgnoreCase("13-BOLÍVAR")) {
            Municipiobolivar[0] = "5-Achí";
            Municipiobolivar[1] = "28-Altos del Rosario";
            Municipiobolivar[2] = "59-Arenal";
            Municipiobolivar[3] = "64-Arjona";
            Municipiobolivar[4] = "68-Arroyohondo";
            Municipiobolivar[5] = "87-Barranco de Loba";
            Municipiobolivar[6] = "141-Calamar";
            Municipiobolivar[7] = "158-Cantagallo";
            Municipiobolivar[8] = "171-Cartagena";
            Municipiobolivar[9] = "214-Cicuco";
            Municipiobolivar[10] = "221-Clemencia";
            Municipiobolivar[11] = "273-Córdoba";
            Municipiobolivar[12] = "293-El Carmen de Bolívar";
            Municipiobolivar[13] = "305-El Guamo";
            Municipiobolivar[14] = "310-El Peñon";
            Municipiobolivar[15] = "418-Hatillo de Loba";
            Municipiobolivar[16] = "522-Magangué";
            Municipiobolivar[17] = "524-Mahates";
            Municipiobolivar[18] = "537-Margarita";
            Municipiobolivar[19] = "545-María la Baja";
            Municipiobolivar[20] = "565-Mompós";
            Municipiobolivar[21] = "570-Montecristo";
            Municipiobolivar[22] = "575-Morales";
            Municipiobolivar[23] = "603-Norosí";
            Municipiobolivar[24] = "667-Pinillos";
            Municipiobolivar[25] = "737-Regidor";
            Municipiobolivar[26] = "762-Río Viejo";
            Municipiobolivar[27] = "805-San Cristobal";
            Municipiobolivar[28] = "808-San Estanislao";
            Municipiobolivar[29] = "809-San Fernando";
            Municipiobolivar[30] = "814-San Jacinto";
            Municipiobolivar[31] = "815-San Jacinto del Cauca";
            Municipiobolivar[32] = "828-San Juan de Nepomuceno";
            Municipiobolivar[33] = "842-San Martín de Loba";
            Municipiobolivar[34] = "848-San Pablo";
            Municipiobolivar[35] = "871-Santa Catalina";
            Municipiobolivar[36] = "880-Santa Rosa";
            Municipiobolivar[37] = "885-Santa Rosa del Sur";
            Municipiobolivar[38] = "913-Simití";
            Municipiobolivar[39] = "930-Soplaviento";
            Municipiobolivar[40] = "959-Talaigua Nuevo";
            Municipiobolivar[41] = "990-Tiquisio (Puerto Rico)";
            Municipiobolivar[42] = "1015-Turbaco";
            Municipiobolivar[43] = "1016-Turbaná";
            Municipiobolivar[44] = "1064-Villanueva";
            Municipiobolivar[45] = "1088-Zambrano";

            return Municipiobolivar;
        }
        String[] Municipiosboyaca = new String[123];
        if (Departamento.equalsIgnoreCase("15-BOYACÁ")) {

            Municipiosboyaca[0] = "48-Aquitania";
            Municipiosboyaca[1] = "58-Arcabuco";
            Municipiosboyaca[2] = "94-Belén";
            Municipiosboyaca[3] = "99-Berbeo";
            Municipiosboyaca[4] = "101-Beteitiva";
            Municipiosboyaca[5] = "105-Boavita";
            Municipiosboyaca[6] = "115-Boyacá";
            Municipiosboyaca[7] = "117-Briceño";
            Municipiosboyaca[8] = "121-Buenavista";
            Municipiosboyaca[9] = "130-Busbanza";
            Municipiosboyaca[10] = "145-Caldas";
            Municipiosboyaca[11] = "154-Campohermoso";
            Municipiosboyaca[12] = "181-Cerinza";
            Municipiosboyaca[13] = "194-Chinavita";
            Municipiosboyaca[14] = "200-Chiquinquirá";
            Municipiosboyaca[15] = "202-Chiscas";
            Municipiosboyaca[16] = "203-Chita";
            Municipiosboyaca[17] = "205-Chitaraque";
            Municipiosboyaca[18] = "206-Chivatá";
            Municipiosboyaca[19] = "212-Chíquiza";
            Municipiosboyaca[20] = "213-Chívor";
            Municipiosboyaca[21] = "218-Ciénaga";
            Municipiosboyaca[22] = "240-Coper";
            Municipiosboyaca[23] = "245-Corrales";
            Municipiosboyaca[24] = "248-Covarachía";
            Municipiosboyaca[25] = "254-Cubará";
            Municipiosboyaca[26] = "255-Cucaita";
            Municipiosboyaca[27] = "258-Cuitiva";
            Municipiosboyaca[28] = "272-Cómbita";
            Municipiosboyaca[29] = "283-Duitama";
            Municipiosboyaca[30] = "297-El Cocuy";
            Municipiosboyaca[31] = "303-El Espino";
            Municipiosboyaca[32] = "336-Firavitoba";
            Municipiosboyaca[33] = "340-Floresta";
            Municipiosboyaca[34] = "360-Gachantivá";
            Municipiosboyaca[35] = "367-Garagoa";
            Municipiosboyaca[36] = "381-Guacamayas";
            Municipiosboyaca[37] = "404-Guateque";
            Municipiosboyaca[38] = "408-Guayatá";
            Municipiosboyaca[39] = "410-Guicán";
            Municipiosboyaca[40] = "414-Gámeza";
            Municipiosboyaca[41] = "439-Izá";
            Municipiosboyaca[42] = "443-Jenesano";
            Municipiosboyaca[43] = "445-Jericó";
            Municipiosboyaca[44] = "456-La Capilla";
            Municipiosboyaca[45] = "489-La Uvita";
            Municipiosboyaca[46] = "492-La Victoria";
            Municipiosboyaca[47] = "497-Labranzagrande";
            Municipiosboyaca[48] = "517-Macanal";
            Municipiosboyaca[49] = "539-Maripí";
            Municipiosboyaca[50] = "556-Miraflores";
            Municipiosboyaca[51] = "566-Mongua";
            Municipiosboyaca[52] = "567-Monguí";
            Municipiosboyaca[53] = "568-Moniquirá";
            Municipiosboyaca[54] = "581-Motavita";
            Municipiosboyaca[55] = "587-Muzo";
            Municipiosboyaca[56] = "600-Nobsa";
            Municipiosboyaca[57] = "606-Nuevo Colón";
            Municipiosboyaca[58] = "614-Oicatá";
            Municipiosboyaca[59] = "623-Otanche";
            Municipiosboyaca[60] = "625-Pachavita";
            Municipiosboyaca[61] = "631-Paipa";
            Municipiosboyaca[62] = "632-Pajarito";
            Municipiosboyaca[63] = "645-Panqueba";
            Municipiosboyaca[64] = "649-Pauna";
            Municipiosboyaca[65] = "650-Paya";
            Municipiosboyaca[66] = "652-Paz de Río";
            Municipiosboyaca[67] = "658-Pesca";
            Municipiosboyaca[68] = "669-Pisva";
            Municipiosboyaca[69] = "695-Puerto Boyacá";
            Municipiosboyaca[70] = "724-Páez";
            Municipiosboyaca[71] = "732-Quipama";
            Municipiosboyaca[72] = "735-Ramiriquí";
            Municipiosboyaca[73] = "755-Rondón";
            Municipiosboyaca[74] = "758-Ráquira";
            Municipiosboyaca[75] = "773-Saboyá";
            Municipiosboyaca[76] = "782-Samacá";
            Municipiosboyaca[77] = "807-San Eduardo";
            Municipiosboyaca[78] = "821-San José de Pare";
            Municipiosboyaca[79] = "837-San Luís de Gaceno";
            Municipiosboyaca[80] = "843-San Mateo";
            Municipiosboyaca[81] = "846-San Miguel de Sema";
            Municipiosboyaca[82] = "850-San Pablo de Borbur";
            Municipiosboyaca[83] = "878-Santa María";
            Municipiosboyaca[84] = "884-Santa Rosa de Viterbo";
            Municipiosboyaca[85] = "887-Santa Sofía";
            Municipiosboyaca[86] = "888-Santana";
            Municipiosboyaca[87] = "900-Sativanorte";
            Municipiosboyaca[88] = "901-Sativasur";
            Municipiosboyaca[89] = "905-Siachoque";
            Municipiosboyaca[90] = "919-Soatá";
            Municipiosboyaca[91] = "920-Socha";
            Municipiosboyaca[92] = "922-Socotá";
            Municipiosboyaca[93] = "923-Sogamoso";
            Municipiosboyaca[94] = "927-Somondoco";
            Municipiosboyaca[95] = "932-Sora";
            Municipiosboyaca[96] = "933-Soracá";
            Municipiosboyaca[97] = "934-Sotaquirá";
            Municipiosboyaca[98] = "949-Susacón";
            Municipiosboyaca[99] = "950-Sutamarchán";
            Municipiosboyaca[100] = "952-Sutatenza";
            Municipiosboyaca[101] = "956-Sáchica";
            Municipiosboyaca[102] = "968-Tasco";
            Municipiosboyaca[103] = "975-Tenza";
            Municipiosboyaca[104] = "980-Tibaná";
            Municipiosboyaca[105] = "981-Tibasosa";
            Municipiosboyaca[106] = "988-Tinjacá";
            Municipiosboyaca[107] = "989-Tipacoque";
            Municipiosboyaca[108] = "992-Toca";
            Municipiosboyaca[109] = "995-Toguí";
            Municipiosboyaca[110] = "1001-Topagá";
            Municipiosboyaca[111] = "1005-Tota";
            Municipiosboyaca[112] = "1013-Tunja";
            Municipiosboyaca[113] = "1014-Tunungua";
            Municipiosboyaca[114] = "1018-Turmequé";
            Municipiosboyaca[115] = "1019-Tuta";
            Municipiosboyaca[116] = "1020-Tutasá";
            Municipiosboyaca[117] = "1049-Ventaquemada";
            Municipiosboyaca[118] = "1058-Villa de Leiva";
            Municipiosboyaca[119] = "1074-Viracachá";
            Municipiosboyaca[120] = "1093-Zetaquirá";
            Municipiosboyaca[121] = "1099-Úmbita";
            Municipiosboyaca[122] = "24-Almeida";
            return Municipiosboyaca;
        }
        String[] Municipioscaldas = new String[26];
        if (Departamento.equalsIgnoreCase("17-CALDAS")) {
            Municipioscaldas[0] = "10-Aguadas";
            Municipioscaldas[1] = "41-Anserma";
            Municipioscaldas[2] = "50-Aranzazu";
            Municipioscaldas[3] = "90-Belalcázar";
            Municipioscaldas[4] = "195-Chinchiná";
            Municipioscaldas[5] = "334-Filadelfia";
            Municipioscaldas[6] = "461-La Dorada";
            Municipioscaldas[7] = "470-La Merced";
            Municipioscaldas[8] = "493-La Victoria";
            Municipioscaldas[9] = "532-Manizales";
            Municipioscaldas[10] = "534-Manzanares";
            Municipioscaldas[11] = "541-Marmato";
            Municipioscaldas[12] = "542-Marquetalia";
            Municipioscaldas[13] = "544-Marulanda";
            Municipioscaldas[14] = "595-Neira";
            Municipioscaldas[15] = "602-Norcasia";
            Municipioscaldas[16] = "634-Palestina";
            Municipioscaldas[17] = "655-Pensilvania";
            Municipioscaldas[18] = "723-Pácora";
            Municipioscaldas[19] = "750-Risaralda";
            Municipioscaldas[20] = "776-Salamina";
            Municipioscaldas[21] = "784-Samaná";
            Municipioscaldas[22] = "818-San José";
            Municipioscaldas[23] = "946-Supía";
            Municipioscaldas[24] = "1063-Villamaría";
            Municipioscaldas[25] = "1076-Viterbo";

            return Municipioscaldas;
        }
        String[] Municipioscaqueta = new String[16];
        if (Departamento.equalsIgnoreCase("18-CAQUETÁ")) {
            Municipioscaqueta[0] = "14-Albania";
            Municipioscaqueta[0] = "98-Belén de los Andaquíes";
            Municipioscaqueta[1] = "172-Cartagena del Chairá";
            Municipioscaqueta[2] = "264-Curillo";
            Municipioscaqueta[3] = "300-El Doncello";
            Municipioscaqueta[4] = "308-El Paujil";
            Municipioscaqueta[5] = "338-Florencia";
            Municipioscaqueta[6] = "472-La Montañita";
            Municipioscaqueta[7] = "555-Milán";
            Municipioscaqueta[8] = "577-Morelia";
            Municipioscaqueta[10] = "710-Puerto Rico";
            Municipioscaqueta[11] = "823-San José del Fragua";
            Municipioscaqueta[12] = "862-San Vicente del Caguán";
            Municipioscaqueta[13] = "924-Solano";
            Municipioscaqueta[14] = "926-Solita";
            Municipioscaqueta[15] = "1044-Valparaiso";

            return Municipioscaqueta;
        }
        String[] Municipioscasanare = new String[17];
        if (Departamento.equalsIgnoreCase("85-CASANARE")) {
            Municipioscasanare[0] = "210-Chámeza";
            Municipioscasanare[0] = "420-Hato Corozal";
            Municipioscasanare[1] = "481-La Salina";
            Municipioscasanare[2] = "535-Maní";
            Municipioscasanare[3] = "574-Monterrey";
            Municipioscasanare[4] = "607-Nunchía";
            Municipioscasanare[5] = "620-Orocué";
            Municipioscasanare[6] = "651-Paz de Ariporo";
            Municipioscasanare[7] = "680-Pore";
            Municipioscasanare[8] = "736-Recetor";
            Municipioscasanare[9] = "770-Sabanalarga";
            Municipioscasanare[10] = "838-San Luís de Palenque";
            Municipioscasanare[11] = "955-Sácama";
            Municipioscasanare[12] = "969-Tauramena";
            Municipioscasanare[13] = "1007-Trinidad";
            Municipioscasanare[14] = "1021-Támara";
            Municipioscasanare[15] = "1067-Villanueva";
            Municipioscasanare[16] = "1085-Yopal";

            return Municipioscasanare;

        }
        String[] Municipioscauca = new String[42];
        if (Departamento.equalsIgnoreCase("19-CAUCA")) {
            Municipioscauca[0] = "23-Almaguer";
            Municipioscauca[1] = "61-Argelia";
            Municipioscauca[2] = "76-Balboa";
            Municipioscauca[3] = "111-Bolívar";
            Municipioscauca[4] = "125-Buenos Aires";
            Municipioscauca[5] = "139-Cajibío";
            Municipioscauca[6] = "146-Caldono";
            Municipioscauca[7] = "149-Caloto";
            Municipioscauca[8] = "242-Corinto";
            Municipioscauca[9] = "321-El Tambo";
            Municipioscauca[10] = "339-Florencia";
            Municipioscauca[11] = "384-Guachené";
            Municipioscauca[12] = "397-Guapí";
            Municipioscauca[13] = "432-Inzá";
            Municipioscauca[14] = "440-Jambaló";
            Municipioscauca[15] = "482-La Sierra";
            Municipioscauca[16] = "490-La Vega";
            Municipioscauca[17] = "516-López (Micay)";
            Municipioscauca[18] = "553-Mercaderes";
            Municipioscauca[19] = "558-Miranda";
            Municipioscauca[20] = "576-Morales";
            Municipioscauca[21] = "627-Padilla";
            Municipioscauca[22] = "648-Patía (El Bordo)";
            Municipioscauca[23] = "660-Piamonte";
            Municipioscauca[24] = "663-Piendamó";
            Municipioscauca[25] = "679-Popayán";
            Municipioscauca[26] = "715-Puerto Tejada";
            Municipioscauca[27] = "720-Puracé (Coconuco)";
            Municipioscauca[28] = "725-Páez (Belalcazar)";
            Municipioscauca[29] = "756-Rosas";
            Municipioscauca[30] = "859-San Sebastián";
            Municipioscauca[31] = "881-Santa Rosa";
            Municipioscauca[32] = "889-Santander de Quilichao";
            Municipioscauca[33] = "910-Silvia";
            Municipioscauca[34] = "935-Sotara (Paispamba)";
            Municipioscauca[35] = "941-Sucre";
            Municipioscauca[36] = "953-Suárez";
            Municipioscauca[37] = "986-Timbiquí";
            Municipioscauca[38] = "987-Timbío";
            Municipioscauca[39] = "1003-Toribío";
            Municipioscauca[40] = "1006-Totoró";
            Municipioscauca[41] = "1057-Villa Rica";

            return Municipioscauca;
        }
        String[] Municipioscesar = new String[25];
        if (Departamento.equalsIgnoreCase("20-CESAR")) {
            Municipioscesar[0] = "8-Aguachica";
            Municipioscesar[1] = "12-Agustín Codazzi";
            Municipioscesar[2] = "69-Astrea";
            Municipioscesar[3] = "89-Becerríl";
            Municipioscesar[4] = "114-Bosconia";
            Municipioscesar[5] = "192-Chimichagua";
            Municipioscesar[6] = "201-Chiriguaná";
            Municipioscesar[7] = "266-Curumaní";
            Municipioscesar[8] = "299-El Copey";
            Municipioscesar[9] = "307-El Paso";
            Municipioscesar[10] = "366-Gamarra";
            Municipioscesar[11] = "375-Gonzalez";
            Municipioscesar[12] = "465-La Gloria";
            Municipioscesar[13] = "466-La Jagua de Ibirico";
            Municipioscesar[14] = "475-La Paz (Robles)";
            Municipioscesar[15] = "531-Manaure Balcón del Cesar";
            Municipioscesar[16] = "629-Pailitas";
            Municipioscesar[17] = "654-Pelaya";
            Municipioscesar[18] = "686-Pueblo Bello";
            Municipioscesar[19] = "763-Río de oro";
            Municipioscesar[20] = "787-San Alberto";
            Municipioscesar[21] = "806-San Diego";
            Municipioscesar[22] = "840-San Martín";
            Municipioscesar[23] = "960-Tamalameque";
            Municipioscesar[24] = "1042-Valledupar";

            return Municipioscesar;
        }
        String[] Municipioschoco = new String[31];
        if (Departamento.equalsIgnoreCase("27-CHOCÓ")) {
            Municipioschoco[0] = "3-Acandí";
            Municipioschoco[1] = "27-Alto Baudó (Pie de Pato)";
            Municipioschoco[2] = "71-Atrato (Yuto)";
            Municipioschoco[3] = "73-Bagadó";
            Municipioschoco[4] = "74-Bahía Solano (Mútis)";
            Municipioschoco[5] = "75-Bajo Baudó (Pizarro)";
            Municipioschoco[6] = "96-Belén de Bajirá";
            Municipioschoco[7] = "109-Bojayá (Bellavista)";
            Municipioschoco[8] = "159-Cantón de San Pablo";
            Municipioschoco[9] = "169-Carmen del Darién (CURBARADÓ)";
            Municipioschoco[10] = "233-Condoto";
            Municipioschoco[11] = "271-Cértegui";
            Municipioschoco[12] = "292-El Carmen de Atrato";
            Municipioschoco[13] = "436-Istmina";
            Municipioschoco[14] = "451-Juradó";
            Municipioschoco[15] = "506-Lloró";
            Municipioschoco[16] = "549-Medio Atrato";
            Municipioschoco[17] = "550-Medio Baudó";
            Municipioschoco[18] = "551-Medio San Juan (ANDAGOYA)";
            Municipioschoco[19] = "604-Novita";
            Municipioschoco[20] = "608-Nuquí";
            Municipioschoco[21] = "729-Quibdó";
            Municipioschoco[22] = "759-Río Iró";
            Municipioschoco[23] = "760-Río Quito";
            Municipioschoco[24] = "765-Ríosucio";
            Municipioschoco[25] = "825-San José del Palmar";
            Municipioschoco[26] = "873-Santa Genoveva de Docorodó";
            Municipioschoco[27] = "916-Sipí";
            Municipioschoco[28] = "958-Tadó";
            Municipioschoco[29] = "1029-Unguía";
            Municipioschoco[30] = "1030-Unión Panamericana (ÁNIMAS)";
            return Municipioschoco;
        }
        String[] Municipioscordoba = new String[30];
        if (Departamento.equalsIgnoreCase("23-CÓRDOBA")) {
            Municipioscordoba[0] = "72-Ayapel";
            Municipioscordoba[1] = "122-Buenavista";
            Municipioscordoba[2] = "155-Canalete";
            Municipioscordoba[3] = "180-Cereté";
            Municipioscordoba[4] = "193-Chimá";
            Municipioscordoba[5] = "197-Chinú";
            Municipioscordoba[6] = "220-Ciénaga de Oro";
            Municipioscordoba[7] = "247-Cotorra";
            Municipioscordoba[8] = "452-La Apartada y La Frontera";
            Municipioscordoba[9] = "507-Lorica";
            Municipioscordoba[10] = "508-Los Córdobas";
            Municipioscordoba[11] = "564-Momil";
            Municipioscordoba[12] = "571-Montelíbano";
            Municipioscordoba[13] = "573-Monteria";
            Municipioscordoba[14] = "582-Moñitos";
            Municipioscordoba[15] = "674-Planeta Rica";
            Municipioscordoba[16] = "687-Pueblo Nuevo";
            Municipioscordoba[17] = "700-Puerto Escondido";
            Municipioscordoba[18] = "704-Puerto Libertador";
            Municipioscordoba[19] = "722-Purísima";
            Municipioscordoba[20] = "774-Sahagún";
            Municipioscordoba[21] = "789-San Andrés Sotavento";
            Municipioscordoba[22] = "791-San Antero";
            Municipioscordoba[23] = "798-San Bernardo del Viento";
            Municipioscordoba[24] = "801-San Carlos";
            Municipioscordoba[25] = "822-San José de Uré";
            Municipioscordoba[26] = "856-San Pelayo";
            Municipioscordoba[27] = "984-Tierralta";
            Municipioscordoba[28] = "1010-Tuchín";
            Municipioscordoba[29] = "1038-Valencia";
            return Municipioscordoba;
        }
        String[] Municipioscundinamarca = new String[115];
        if (Departamento.equalsIgnoreCase("25-CUNDINAMARCA")) {
            Municipioscundinamarca[0] = "7-Agua de Dios";
            Municipioscundinamarca[1] = "17-Albán";
            Municipioscundinamarca[2] = "33-Anapoima";
            Municipioscundinamarca[3] = "39-Anolaima";
            Municipioscundinamarca[4] = "46-Apulo";
            Municipioscundinamarca[5] = "54-Arbeláez";
            Municipioscundinamarca[6] = "93-Beltrán";
            Municipioscundinamarca[7] = "104-Bituima";
            Municipioscundinamarca[8] = "108-Bojacá";
            Municipioscundinamarca[9] = "131-Cabrera";
            Municipioscundinamarca[10] = "134-Cachipay";
            Municipioscundinamarca[11] = "140-Cajicá";
            Municipioscundinamarca[12] = "160-Caparrapí";
            Municipioscundinamarca[13] = "167-Carmen de Carupa";
            Municipioscundinamarca[14] = "185-Chaguaní";
            Municipioscundinamarca[15] = "198-Chipaque";
            Municipioscundinamarca[16] = "208-Choachí";
            Municipioscundinamarca[17] = "209-Chocontá";
            Municipioscundinamarca[18] = "211-Chía";
            Municipioscundinamarca[19] = "224-Cogua";
            Municipioscundinamarca[20] = "246-Cota";
            Municipioscundinamarca[21] = "256-Cucunubá";
            Municipioscundinamarca[22] = "270-Cáqueza";
            Municipioscundinamarca[23] = "298-El Colegio";
            Municipioscundinamarca[23] = "312-El Peñón";
            Municipioscundinamarca[24] = "318-El Rosal";
            Municipioscundinamarca[25] = "332-Facatativá";
            Municipioscundinamarca[26] = "346-Fosca";
            Municipioscundinamarca[27] = "354-Funza";
            Municipioscundinamarca[28] = "355-Fusagasugá";
            Municipioscundinamarca[29] = "356-Fómeque";
            Municipioscundinamarca[30] = "357-Fúquene";
            Municipioscundinamarca[31] = "358-Gachalá";
            Municipioscundinamarca[32] = "359-Gachancipá";
            Municipioscundinamarca[33] = "361-Gachetá";
            Municipioscundinamarca[34] = "365-Gama";
            Municipioscundinamarca[35] = "372-Girardot";
            Municipioscundinamarca[36] = "378-Granada";
            Municipioscundinamarca[37] = "385-Guachetá";
            Municipioscundinamarca[38] = "390-Guaduas";
            Municipioscundinamarca[39] = "400-Guasca";
            Municipioscundinamarca[40] = "402-Guataquí";
            Municipioscundinamarca[41] = "403-Guatavita";
            Municipioscundinamarca[42] = "406-Guayabal de Siquima";
            Municipioscundinamarca[43] = "407-Guayabetal";
            Municipioscundinamarca[44] = "411-Gutiérrez";
            Municipioscundinamarca[45] = "446-Jerusalén";
            Municipioscundinamarca[46] = "450-Junín";
            Municipioscundinamarca[47] = "455-La Calera";
            Municipioscundinamarca[48] = "471-La Mesa";
            Municipioscundinamarca[49] = "473-La Palma";
            Municipioscundinamarca[50] = "476-La Peña";
            Municipioscundinamarca[51] = "491-La Vega";
            Municipioscundinamarca[52] = "502-Lenguazaque";
            Municipioscundinamarca[53] = "520-Machetá";
            Municipioscundinamarca[54] = "521-Madrid";
            Municipioscundinamarca[55] = "533-Manta";
            Municipioscundinamarca[56] = "548-Medina";
            Municipioscundinamarca[57] = "579-Mosquera";
            Municipioscundinamarca[58] = "590-Nariño";
            Municipioscundinamarca[59] = "597-Nemocón";
            Municipioscundinamarca[60] = "598-Nilo";
            Municipioscundinamarca[61] = "599-Nimaima";
            Municipioscundinamarca[62] = "601-Nocaima";
            Municipioscundinamarca[63] = "626-Pacho";
            Municipioscundinamarca[64] = "630-Paime";
            Municipioscundinamarca[65] = "644-Pandi";
            Municipioscundinamarca[66] = "646-Paratebueno";
            Municipioscundinamarca[67] = "647-Pasca";
            Municipioscundinamarca[68] = "713-Puerto Salgar";
            Municipioscundinamarca[69] = "718-Pulí";
            Municipioscundinamarca[70] = "727-Quebradanegra";
            Municipioscundinamarca[71] = "728-Quetame";
            Municipioscundinamarca[72] = "733-Quipile";
            Municipioscundinamarca[73] = "744-Ricaurte";
            Municipioscundinamarca[74] = "793-San Antonio de Tequendama";
            Municipioscundinamarca[75] = "796-San Bernardo";
            Municipioscundinamarca[76] = "803-San Cayetano";
            Municipioscundinamarca[77] = "811-San Francisco";
            Municipioscundinamarca[78] = "830-San Juan de Río Seco";
            Municipioscundinamarca[79] = "899-Sasaima";
            Municipioscundinamarca[80] = "903-Sesquilé";
            Municipioscundinamarca[81] = "906-Sibaté";
            Municipioscundinamarca[82] = "909-Silvania";
            Municipioscundinamarca[83] = "912-Simijaca";
            Municipioscundinamarca[84] = "918-Soacha";
            Municipioscundinamarca[85] = "931-Sopó";
            Municipioscundinamarca[86] = "940-Subachoque";
            Municipioscundinamarca[87] = "944-Suesca";
            Municipioscundinamarca[88] = "945-Supatá";
            Municipioscundinamarca[89] = "948-Susa";
            Municipioscundinamarca[90] = "951-Sutatausa";
            Municipioscundinamarca[91] = "957-Tabio";
            Municipioscundinamarca[92] = "970-Tausa";
            Municipioscundinamarca[93] = "972-Tena";
            Municipioscundinamarca[94] = "974-Tenjo";
            Municipioscundinamarca[95] = "979-Tibacuy";
            Municipioscundinamarca[97] = "982-Tibirita";
            Municipioscundinamarca[98] = "993-Tocaima";
            Municipioscundinamarca[99] = "994-Tocancipá";
            Municipioscundinamarca[100] = "1002-Topaipí";
            Municipioscundinamarca[101] = "1024-Ubalá";
            Municipioscundinamarca[102] = "1025-Ubaque";
            Municipioscundinamarca[103] = "1026-Ubaté";
            Municipioscundinamarca[104] = "1028-Une";
            Municipioscundinamarca[105] = "1048-Venecia (Ospina Pérez)";
            Municipioscundinamarca[106] = "1050-Vergara";
            Municipioscundinamarca[107] = "1053-Viani";
            Municipioscundinamarca[108] = "1061-Villagómez";
            Municipioscundinamarca[109] = "1068-Villapinzón";
            Municipioscundinamarca[110] = "1072-Villeta";
            Municipioscundinamarca[110] = "1073-Viotá";
            Municipioscundinamarca[111] = "1078-Yacopí";
            Municipioscundinamarca[112] = "1094-Zipacón";
            Municipioscundinamarca[113] = "1095-Zipaquirá";
            Municipioscundinamarca[114] = "1100-Útica";
            return Municipioscundinamarca;
        }
        String[] Municipiosguainia = new String[1];
        if (Departamento.equalsIgnoreCase("94-GUAINÍAA")) {
            Municipiosguainia[0] = "433-Inírida";
            return Municipiosguainia;
        }
        String[] Municipiosguaviare = new String[4];
        if (Departamento.equalsIgnoreCase("95-GUAVIARE")) {
            Municipiosguaviare[0] = "142-Calamar";
            Municipiosguaviare[1] = "315-El Retorno";
            Municipiosguaviare[2] = "557-Miraflores";
            Municipiosguaviare[3] = "824-San José del Guaviare";
            return Municipiosguaviare;
        }
        String[] Municipioshuila = new String[36];
        if (Departamento.equalsIgnoreCase("41-HUILA")) {
            Municipioshuila[0] = "4-Acevedo";
            Municipioshuila[0] = "6-Agrado";
            Municipioshuila[1] = "13-Aipe";
            Municipioshuila[2] = "22-Algeciras";
            Municipioshuila[3] = "26-Altamira";
            Municipioshuila[4] = "79-Baraya";
            Municipioshuila[5] = "153-Campoalegre";
            Municipioshuila[6] = "225-Colombia";
            Municipioshuila[7] = "326-Elías";
            Municipioshuila[8] = "368-Garzón";
            Municipioshuila[9] = "369-Gigante";
            Municipioshuila[10] = "388-Guadalupe";
            Municipioshuila[11] = "426-Hobo";
            Municipioshuila[12] = "435-Isnos";
            Municipioshuila[13] = "453-La Argentina";
            Municipioshuila[14] = "478-La Plata";
            Municipioshuila[15] = "596-Neiva";
            Municipioshuila[16] = "609-Nátaga";
            Municipioshuila[17] = "618-Oporapa";
            Municipioshuila[18] = "628-Paicol";
            Municipioshuila[19] = "633-Palermo";
            Municipioshuila[20] = "635-Palestina";
            Municipioshuila[21] = "670-Pital";
            Municipioshuila[22] = "671-Pitalito";
            Municipioshuila[23] = "751-Rivera";
            Municipioshuila[24] = "775-Saladoblanco";
            Municipioshuila[25] = "786-San Agustín";
            Municipioshuila[26] = "879-Santa María";
            Municipioshuila[27] = "939-Suaza";
            Municipioshuila[28] = "966-Tarqui";
            Municipioshuila[29] = "971-Tello";
            Municipioshuila[30] = "977-Teruel";
            Municipioshuila[31] = "978-Tesalia";
            Municipioshuila[32] = "985-Timaná";
            Municipioshuila[33] = "1071-Villavieja";
            Municipioshuila[34] = "1080-Yaguará";
            Municipioshuila[35] = "1098-Íquira";
            return Municipioshuila;
        }
        String[] Municipioslaguajira = new String[15];
        if (Departamento.equalsIgnoreCase("44-LA GUAJIRA")) {
            Municipioslaguajira[0] = "15-Albania";
            Municipioslaguajira[1] = "86-Barrancas";
            Municipioslaguajira[2] = "278-Dibulla";
            Municipioslaguajira[3] = "279-Distracción";
            Municipioslaguajira[4] = "306-El Molino";
            Municipioslaguajira[5] = "344-Fonseca";
            Municipioslaguajira[6] = "421-Hatonuevo";
            Municipioslaguajira[7] = "467-La Jagua del Pilar";
            Municipioslaguajira[8] = "525-Maicao";
            Municipioslaguajira[9] = "530-Manaure";
            Municipioslaguajira[10] = "749-Riohacha";
            Municipioslaguajira[11] = "832-San Juan del Cesar";
            Municipioslaguajira[12] = "1033-Uribia";
            Municipioslaguajira[13] = "1035-Urumita";
            Municipioslaguajira[14] = "1065-Villanueva";
            return Municipioslaguajira;
        }
        String[] Municipiosmagdalena = new String[30];
        if (Departamento.equalsIgnoreCase("47-MAGDALENA")) {
            Municipiosmagdalena[0] = "21-Algarrobo";
            Municipiosmagdalena[1] = "49-Aracataca";
            Municipiosmagdalena[2] = "63-Ariguaní (El Difícil)";
            Municipiosmagdalena[3] = "183-Cerro San Antonio";
            Municipiosmagdalena[4] = "207-Chivolo";
            Municipiosmagdalena[5] = "219-Ciénaga";
            Municipiosmagdalena[6] = "232-Concordia";
            Municipiosmagdalena[7] = "287-El Banco";
            Municipiosmagdalena[8] = "313-El Piñon";
            Municipiosmagdalena[9] = "316-El Retén";
            Municipiosmagdalena[10] = "352-Fundación";
            Municipiosmagdalena[11] = "393-Guamal";
            Municipiosmagdalena[12] = "605-Nueva Granada";
            Municipiosmagdalena[13] = "653-Pedraza";
            Municipiosmagdalena[14] = "665-Pijiño";
            Municipiosmagdalena[15] = "672-Pivijay";
            Municipiosmagdalena[16] = "675-Plato";
            Municipiosmagdalena[17] = "690-Puebloviejo";
            Municipiosmagdalena[18] = "739-Remolino";
            Municipiosmagdalena[19] = "771-Sabanas de San Angel (SAN ANGEL)";
            Municipiosmagdalena[20] = "777-Salamina";
            Municipiosmagdalena[21] = "860-San Sebastián de Buenavista";
            Municipiosmagdalena[22] = "864-San Zenón";
            Municipiosmagdalena[23] = "866-Santa Ana";
            Municipiosmagdalena[24] = "870-Santa Bárbara de Pinto";
            Municipiosmagdalena[25] = "877-Santa Marta";
            Municipiosmagdalena[26] = "917-Sitionuevo";
            Municipiosmagdalena[27] = "973-Tenerife";
            Municipiosmagdalena[28] = "1090-Zapayán (PUNTA DE PIEDRAS)";
            Municipiosmagdalena[29] = "1096-Zona Bananera (PRADO - SEVILLA)";
            return Municipiosmagdalena;
        }
        String[] Municipiosmeta = new String[29];
        if (Departamento.equalsIgnoreCase("50-META")) {
            Municipiosmeta[0] = "2-Acacías";
            Municipiosmeta[1] = "84-Barranca de Upía";
            Municipiosmeta[2] = "133-Cabuyaro";
            Municipiosmeta[3] = "176-Castilla la Nueva";
            Municipiosmeta[4] = "253-Cubarral";
            Municipiosmeta[5] = "259-Cumaral";
            Municipiosmeta[6] = "289-El Calvario";
            Municipiosmeta[7] = "294-El Castillo";
            Municipiosmeta[8] = "301-El Dorado";
            Municipiosmeta[9] = "351-Fuente de Oro";
            Municipiosmeta[10] = "379-Granada";
            Municipiosmeta[11] = "394-Guamal";
            Municipiosmeta[12] = "469-La Macarena";
            Municipiosmeta[13] = "501-Lejanías";
            Municipiosmeta[14] = "536-Mapiripan";
            Municipiosmeta[15] = "554-Mesetas";
            Municipiosmeta[16] = "699-Puerto Concordia";
            Municipiosmeta[17] = "701-Puerto Gaitán";
            Municipiosmeta[18] = "705-Puerto Lleras";
            Municipiosmeta[19] = "706-Puerto López";
            Municipiosmeta[20] = "711-Puerto Rico";
            Municipiosmeta[21] = "741-Restrepo";
            Municipiosmeta[22] = "802-San Carlos de Guaroa";
            Municipiosmeta[23] = "826-San Juan de Arama";
            Municipiosmeta[24] = "833-San Juanito";
            Municipiosmeta[25] = "841-San Martín";
            Municipiosmeta[26] = "1032-Uribe";
            Municipiosmeta[27] = "1070-Villavicencio";
            Municipiosmeta[28] = "1075-Vista Hermosa";
            return Municipiosmeta;
        }
        String[] Municipiosnariño = new String[64];
        if (Departamento.equalsIgnoreCase("52-NARIÑO")) {
            Municipiosnariño[0] = "18-Albán (San José)";
            Municipiosnariño[1] = "34-Ancuya";
            Municipiosnariño[2] = "55-Arboleda (Berruecos)";
            Municipiosnariño[3] = "80-Barbacoas";
            Municipiosnariño[4] = "95-Belén";
            Municipiosnariño[5] = "126-Buesaco";
            Municipiosnariño[6] = "184-Chachaguí";
            Municipiosnariño[7] = "228-Colón (Génova)";
            Municipiosnariño[8] = "235-Consaca";
            Municipiosnariño[9] = "236-Contadero";
            Municipiosnariño[10] = "252-Cuaspud (Carlosama)";
            Municipiosnariño[11] = "261-Cumbal";
            Municipiosnariño[12] = "262-Cumbitara";
            Municipiosnariño[13] = "274-Córdoba";
            Municipiosnariño[14] = "296-El Charco";
            Municipiosnariño[15] = "309-El Peñol";
            Municipiosnariño[16] = "319-El Rosario";
            Municipiosnariño[17] = "320-El Tablón de Gómez";
            Municipiosnariño[18] = "322-El Tambo";
            Municipiosnariño[19] = "347-Francisco Pizarro";
            Municipiosnariño[20] = "353-Funes";
            Municipiosnariño[21] = "383-Guachavés";
            Municipiosnariño[22] = "386-Guachucal";
            Municipiosnariño[23] = "391-Guaitarilla";
            Municipiosnariño[24] = "392-Gualmatán";
            Municipiosnariño[25] = "430-Iles";
            Municipiosnariño[27] = "431-Imúes";
            Municipiosnariño[28] = "434-Ipiales";
            Municipiosnariño[29] = "459-La Cruz";
            Municipiosnariño[30] = "464-La Florida";
            Municipiosnariño[31] = "468-La Llanada";
            Municipiosnariño[32] = "484-La Tola";
            Municipiosnariño[33] = "486-La Unión";
            Municipiosnariño[34] = "500-Leiva";
            Municipiosnariño[35] = "505-Linares";
            Municipiosnariño[36] = "523-Magüi (Payán)";
            Municipiosnariño[37] = "528-Mallama (Piedrancha)";
            Municipiosnariño[38] = "580-Mosquera";
            Municipiosnariño[39] = "591-Nariño";
            Municipiosnariño[40] = "616-Olaya Herrera";
            Municipiosnariño[41] = "622-Ospina";
            Municipiosnariño[42] = "676-Policarpa";
            Municipiosnariño[43] = "681-Potosí";
            Municipiosnariño[44] = "684-Providencia";
            Municipiosnariño[45] = "692-Puerres";
            Municipiosnariño[46] = "719-Pupiales";
            Municipiosnariño[47] = "745-Ricaurte";
            Municipiosnariño[48] = "752-Roberto Payán (San José)";
            Municipiosnariño[49] = "783-Samaniego";
            Municipiosnariño[50] = "797-San Bernardo";
            Municipiosnariño[51] = "829-San Juan de Pasto";
            Municipiosnariño[52] = "834-San Lorenzo";
            Municipiosnariño[53] = "849-San Pablo";
            Municipiosnariño[54] = "854-San Pedro de Cartago";
            Municipiosnariño[55] = "865-Sandoná";
            Municipiosnariño[56] = "869-Santa Bárbara (Iscuandé)";
            Municipiosnariño[57] = "896-Sapuyes";
            Municipiosnariño[58] = "936-Sotomayor (Los Andes)";
            Municipiosnariño[59] = "962-Taminango";
            Municipiosnariño[60] = "963-Tangua";
            Municipiosnariño[61] = "1012-Tumaco";
            Municipiosnariño[62] = "1023-Túquerres";
            Municipiosnariño[63] = "1079-Yacuanquer";
            return Municipiosnariño;
        }
        String[] Municipiosnortesantander = new String[40];
        if (Departamento.equalsIgnoreCase("54-NORTE DE SANTANDER")) {
            Municipiosnortesantander[0] = "56-Arboledas";
            Municipiosnortesantander[1] = "106-Bochalema";
            Municipiosnortesantander[2] = "119-Bucarasica";
            Municipiosnortesantander[3] = "196-Chinácota";
            Municipiosnortesantander[4] = "204-Chitagá";
            Municipiosnortesantander[5] = "238-Convención";
            Municipiosnortesantander[6] = "257-Cucutilla";
            Municipiosnortesantander[7] = "268-Cáchira";
            Municipiosnortesantander[8] = "269-Cácota";
            Municipiosnortesantander[9] = "275-Cúcuta";
            Municipiosnortesantander[10] = "284-Durania";
            Municipiosnortesantander[11] = "290-El Carmen";
            Municipiosnortesantander[12] = "323-El Tarra";
            Municipiosnortesantander[13] = "324-El Zulia";
            Municipiosnortesantander[14] = "376-Gramalote";
            Municipiosnortesantander[15] = "417-Hacarí";
            Municipiosnortesantander[16] = "423-Herrán";
            Municipiosnortesantander[17] = "462-La Esperanza";
            Municipiosnortesantander[18] = "479-La Playa";
            Municipiosnortesantander[19] = "496-Labateca";
            Municipiosnortesantander[20] = "510-Los Patios";
            Municipiosnortesantander[21] = "512-Lourdes";
            Municipiosnortesantander[22] = "586-Mutiscua";
            Municipiosnortesantander[23] = "612-Ocaña";
            Municipiosnortesantander[24] = "642-Pamplona";
            Municipiosnortesantander[25] = "643-Pamplonita";
            Municipiosnortesantander[26] = "714-Puerto Santander";
            Municipiosnortesantander[27] = "734-Ragonvalia";
            Municipiosnortesantander[28] = "778-Salazar";
            Municipiosnortesantander[29] = "799-San Calixto";
            Municipiosnortesantander[30] = "804-San Cayetano";
            Municipiosnortesantander[31] = "890-Santiago";
            Municipiosnortesantander[32] = "898-Sardinata";
            Municipiosnortesantander[33] = "908-Silos";
            Municipiosnortesantander[34] = "976-Teorama";
            Municipiosnortesantander[35] = "983-Tibú";
            Municipiosnortesantander[36] = "997-Toledo";
            Municipiosnortesantander[37] = "1056-Villa Caro";
            Municipiosnortesantander[38] = "1059-Villa del Rosario";
            Municipiosnortesantander[39] = "1097-Ábrego";
            return Municipiosnortesantander;
        }
        String[] Municipiosputumayo = new String[13];
        if (Departamento.equalsIgnoreCase("86-PUTUMAYO")) {
            Municipiosputumayo[0] = "227-Colón";
            Municipiosputumayo[1] = "561-Mocoa";
            Municipiosputumayo[2] = "619-Orito";
            Municipiosputumayo[3] = "693-Puerto Asís";
            Municipiosputumayo[4] = "696-Puerto Caicedo";
            Municipiosputumayo[5] = "702-Puerto Guzmán";
            Municipiosputumayo[6] = "703-Puerto Leguízamo";
            Municipiosputumayo[7] = "812-San Francisco";
            Municipiosputumayo[8] = "845-San Miguel";
            Municipiosputumayo[9] = "891-Santiago";
            Municipiosputumayo[10] = "907-Sibundoy";
            Municipiosputumayo[11] = "1041-Valle del Guamuez";
            Municipiosputumayo[12] = "1060-Villagarzón";
            return Municipiosputumayo;
        }
        String[] Municipiosquindio = new String[12];
        if (Departamento.equalsIgnoreCase("63-QUINDIO")) {
            Municipiosquindio[0] = "66-Armenia";
            Municipiosquindio[1] = "123-Buenavista";
            Municipiosquindio[2] = "143-Calarcá";
            Municipiosquindio[3] = "216-Circasia";
            Municipiosquindio[4] = "241-Cordobá";
            Municipiosquindio[5] = "335-Filandia";
            Municipiosquindio[6] = "415-Génova";
            Municipiosquindio[7] = "483-La Tebaida";
            Municipiosquindio[8] = "572-Montenegro";
            Municipiosquindio[9] = "664-Pijao";
            Municipiosquindio[10] = "730-Quimbaya";
            Municipiosquindio[11] = "780-Salento";
            return Municipiosquindio;
        }
        String[] Municipiosrisaralda = new String[14];
        if (Departamento.equalsIgnoreCase("66-RISARALDA")) {
            Municipiosrisaralda[0] = "47-Apía";
            Municipiosrisaralda[1] = "77-Balboa";
            Municipiosrisaralda[2] = "97-Belén de Umbría";
            Municipiosrisaralda[3] = "282-Dos Quebradas";
            Municipiosrisaralda[4] = "412-Guática";
            Municipiosrisaralda[5] = "458-La Celia";
            Municipiosrisaralda[6] = "495-La Virginia";
            Municipiosrisaralda[7] = "543-Marsella";
            Municipiosrisaralda[8] = "559-Mistrató";
            Municipiosrisaralda[9] = "657-Pereira";
            Municipiosrisaralda[10] = "688-Pueblo Rico";
            Municipiosrisaralda[11] = "731-Quinchía";
            Municipiosrisaralda[12] = "882-Santa Rosa de Cabal";
            Municipiosrisaralda[13] = "895-Santuario";
            return Municipiosrisaralda;
        }
        String[] Municipiossantander = new String[88];
        if (Departamento.equalsIgnoreCase("68-SANTANDER")) {
            Municipiossantander[0] = "9-Aguada";
            Municipiossantander[1] = "16-Albania";
            Municipiossantander[2] = "51-Aratoca";
            Municipiossantander[3] = "82-Barbosa";
            Municipiossantander[4] = "83-Barichara";
            Municipiossantander[5] = "85-Barrancabermeja";
            Municipiossantander[6] = "103-Betulia";
            Municipiossantander[7] = "112-Bolívar";
            Municipiossantander[8] = "118-Bucaramanga";
            Municipiossantander[10] = "132-Cabrera";
            Municipiossantander[11] = "147-California";
            Municipiossantander[12] = "161-Capitanejo";
            Municipiossantander[13] = "164-Carcasí";
            Municipiossantander[14] = "179-Cepita";
            Municipiossantander[15] = "182-Cerrito";
            Municipiossantander[16] = "188-Charalá";
            Municipiossantander[17] = "189-Charta";
            Municipiossantander[18] = "191-Chima";
            Municipiossantander[19] = "199-Chipatá";
            Municipiossantander[20] = "215-Cimitarra";
            Municipiossantander[21] = "230-Concepción";
            Municipiossantander[22] = "234-Confines";
            Municipiossantander[23] = "237-Contratación";
            Municipiossantander[24] = "243-Coromoro";
            Municipiossantander[25] = "265-Curití";
            Municipiossantander[26] = "291-El Carmen";
            Municipiossantander[27] = "304-El Guacamayo";
            Municipiossantander[28] = "311-El Peñon";
            Municipiossantander[29] = "314-El Playón";
            Municipiossantander[30] = "327-Encino";
            Municipiossantander[31] = "328-Enciso";
            Municipiossantander[32] = "342-Floridablanca";
            Municipiossantander[33] = "343-Florián";
            Municipiossantander[34] = "364-Galán";
            Municipiossantander[35] = "374-Girón";
            Municipiossantander[36] = "380-Guaca";
            Municipiossantander[37] = "389-Guadalupe";
            Municipiossantander[38] = "396-Guapota";
            Municipiossantander[39] = "405-Guavatá";
            Municipiossantander[40] = "409-Guepsa";
            Municipiossantander[41] = "413-Gámbita";
            Municipiossantander[42] = "419-Hato";
            Municipiossantander[43] = "447-Jesús María";
            Municipiossantander[44] = "448-Jordán";
            Municipiossantander[45] = "454-La Belleza";
            Municipiossantander[46] = "474-La Paz";
            Municipiossantander[47] = "498-Landázuri";
            Municipiossantander[48] = "499-Lebrija";
            Municipiossantander[49] = "511-Los Santos";
            Municipiossantander[50] = "518-Macaravita";
            Municipiossantander[51] = "546-Matanza";
            Municipiossantander[52] = "562-Mogotes";
            Municipiossantander[53] = "563-Molagavita";
            Municipiossantander[54] = "588-Málaga";
            Municipiossantander[55] = "611-Ocamonte";
            Municipiossantander[56] = "613-Oiba";
            Municipiossantander[57] = "617-Onzaga";
            Municipiossantander[58] = "636-Palmar";
            Municipiossantander[59] = "638-Palmas del Socorro";
            Municipiossantander[60] = "661-Pie de Cuesta";
            Municipiossantander[61] = "666-Pinchote";
            Municipiossantander[62] = "691-Puente Nacional";
            Municipiossantander[63] = "709-Puerto Parra";
            Municipiossantander[64] = "717-Puerto Wilches";
            Municipiossantander[65] = "726-Páramo";
            Municipiossantander[66] = "746-Rio Negro";
            Municipiossantander[67] = "766-Sabana de Torres";
            Municipiossantander[68] = "788-San Andrés";
            Municipiossantander[60] = "794-San Benito";
            Municipiossantander[70] = "813-San Gíl";
            Municipiossantander[71] = "817-San Joaquín";
            Municipiossantander[72] = "819-San José de Miranda";
            Municipiossantander[73] = "844-San Miguel";
            Municipiossantander[74] = "863-San Vicente del Chucurí";
            Municipiossantander[75] = "868-Santa Bárbara";
            Municipiossantander[76] = "874-Santa Helena del Opón";
            Municipiossantander[77] = "911-Simacota";
            Municipiossantander[78] = "921-Socorro";
            Municipiossantander[79] = "937-Suaita";
            Municipiossantander[80] = "942-Sucre";
            Municipiossantander[81] = "947-Suratá";
            Municipiossantander[82] = "1000-Tona";
            Municipiossantander[83] = "1039-Valle de San José";
            Municipiossantander[84] = "1052-Vetas";
            Municipiossantander[85] = "1066-Villanueva";
            Municipiossantander[86] = "1077-Vélez";
            Municipiossantander[87] = "1089-Zapatoca";
            return Municipiossantander;
        }
        String[] Municipiossucre = new String[26];
        if (Departamento.equalsIgnoreCase("70-SUCRE")) {
            Municipiossucre[0] = "124-Buenavista";
            Municipiossucre[1] = "137-Caimito";
            Municipiossucre[2] = "186-Chalán";
            Municipiossucre[3] = "226-Colosó (Ricaurte)";
            Municipiossucre[4] = "244-Corozal";
            Municipiossucre[5] = "249-Coveñas";
            Municipiossucre[6] = "317-El Roble";
            Municipiossucre[7] = "363-Galeras (Nueva Granada)";
            Municipiossucre[8] = "398-Guaranda";
            Municipiossucre[9] = "487-La Unión";
            Municipiossucre[10] = "509-Los Palmitos";
            Municipiossucre[11] = "526-Majagual";
            Municipiossucre[12] = "578-Morroa";
            Municipiossucre[13] = "624-Ovejas";
            Municipiossucre[14] = "640-Palmito";
            Municipiossucre[15] = "785-Sampués";
            Municipiossucre[16] = "795-San Benito Abad";
            Municipiossucre[17] = "827-San Juan de Betulia";
            Municipiossucre[18] = "839-San Marcos";
            Municipiossucre[19] = "847-San Onofre";
            Municipiossucre[20] = "852-San Pedro";
            Municipiossucre[21] = "914-Sincelejo";
            Municipiossucre[22] = "915-Sincé";
            Municipiossucre[23] = "943-Sucre";
            Municipiossucre[24] = "998-Tolú";
            Municipiossucre[25] = "999-Tolú Viejo";
            return Municipiossucre;
        }
        String[] Municipiostolima = new String[47];
        if (Departamento.equalsIgnoreCase("73-TOLIMA")) {
            Municipiostolima[0] = "25-Alpujarra";
            Municipiostolima[1] = "29-Alvarado";
            Municipiostolima[2] = "32-Ambalema";
            Municipiostolima[3] = "43-Anzoátegui";
            Municipiostolima[4] = "67-Armero (Guayabal)";
            Municipiostolima[5] = "70-Ataco";
            Municipiostolima[6] = "138-Cajamarca";
            Municipiostolima[7] = "166-Carmen de Apicalá";
            Municipiostolima[8] = "175-Casabianca";
            Municipiostolima[9] = "187-Chaparral";
            Municipiostolima[10] = "223-Coello";
            Municipiostolima[11] = "250-Coyaima";
            Municipiostolima[12] = "263-Cunday";
            Municipiostolima[13] = "280-Dolores";
            Municipiostolima[14] = "331-Espinal";
            Municipiostolima[15] = "333-Falan";
            Municipiostolima[16] = "337-Flandes";
            Municipiostolima[17] = "349-Fresno";
            Municipiostolima[18] = "395-Guamo";
            Municipiostolima[19] = "424-Herveo";
            Municipiostolima[20] = "427-Honda";
            Municipiostolima[21] = "428-Ibagué";
            Municipiostolima[22] = "429-Icononzo";
            Municipiostolima[23] = "514-Lérida";
            Municipiostolima[24] = "515-Líbano";
            Municipiostolima[25] = "540-Mariquita";
            Municipiostolima[26] = "552-Melgar";
            Municipiostolima[27] = "583-Murillo";
            Municipiostolima[28] = "592-Natagaima";
            Municipiostolima[29] = "621-Ortega";
            Municipiostolima[30] = "641-Palocabildo";
            Municipiostolima[31] = "662-Piedras";
            Municipiostolima[32] = "673-Planadas";
            Municipiostolima[33] = "683-Prado";
            Municipiostolima[34] = "721-Purificación";
            Municipiostolima[35] = "747-Rioblanco";
            Municipiostolima[36] = "754-Roncesvalles";
            Municipiostolima[37] = "757-Rovira";
            Municipiostolima[38] = "779-Saldaña";
            Municipiostolima[39] = "792-San Antonio";
            Municipiostolima[40] = "835-San Luis";
            Municipiostolima[41] = "875-Santa Isabel";
            Municipiostolima[42] = "954-Suárez";
            Municipiostolima[43] = "1040-Valle de San Juan";
            Municipiostolima[44] = "1046-Venadillo";
            Municipiostolima[45] = "1062-Villahermosa";
            Municipiostolima[46] = "1069-Villarrica";
            return Municipiostolima;
        }
        String[] Municipiosvalledelcauca = new String[42];
        if (Departamento.equalsIgnoreCase("76-VALLE DEL CAUCA")) {
            Municipiosvalledelcauca[0] = "19-Alcalá";
            Municipiosvalledelcauca[1] = "35-Andalucía";
            Municipiosvalledelcauca[2] = "42-Ansermanuevo";
            Municipiosvalledelcauca[3] = "62-Argelia";
            Municipiosvalledelcauca[4] = "113-Bolívar";
            Municipiosvalledelcauca[5] = "120-Buenaventura";
            Municipiosvalledelcauca[6] = "127-Buga";
            Municipiosvalledelcauca[7] = "128-Bugalagrande";
            Municipiosvalledelcauca[8] = "136-Caicedonia";
            Municipiosvalledelcauca[9] = "148-Calima (Darién)";
            Municipiosvalledelcauca[10] = "150-Calí";
            Municipiosvalledelcauca[11] = "157-Candelaria";
            Municipiosvalledelcauca[12] = "173-Cartago";
            Municipiosvalledelcauca[13] = "277-Dagua";
            Municipiosvalledelcauca[14] = "288-El Cairo";
            Municipiosvalledelcauca[15] = "295-El Cerrito";
            Municipiosvalledelcauca[16] = "302-El Dovio";
            Municipiosvalledelcauca[17] = "325-El Águila";
            Municipiosvalledelcauca[18] = "341-Florida";
            Municipiosvalledelcauca[19] = "370-Ginebra";
            Municipiosvalledelcauca[20] = "382-Guacarí";
            Municipiosvalledelcauca[21] = "441-Jamundí";
            Municipiosvalledelcauca[22] = "460-La Cumbre";
            Municipiosvalledelcauca[23] = "488-La Unión";
            Municipiosvalledelcauca[24] = "494-La Victoria";
            Municipiosvalledelcauca[25] = "610-Obando";
            Municipiosvalledelcauca[26] = "639-Palmira";
            Municipiosvalledelcauca[27] = "682-Pradera";
            Municipiosvalledelcauca[28] = "742-Restrepo";
            Municipiosvalledelcauca[29] = "748-Riofrío";
            Municipiosvalledelcauca[30] = "753-Roldanillo";
            Municipiosvalledelcauca[31] = "853-San Pedro";
            Municipiosvalledelcauca[32] = "904-Sevilla";
            Municipiosvalledelcauca[33] = "1004-Toro";
            Municipiosvalledelcauca[34] = "1008-Trujillo";
            Municipiosvalledelcauca[35] = "1011-Tulúa";
            Municipiosvalledelcauca[36] = "1027-Ulloa";
            Municipiosvalledelcauca[37] = "1051-Versalles";
            Municipiosvalledelcauca[38] = "1055-Vijes";
            Municipiosvalledelcauca[39] = "1086-Yotoco";
            Municipiosvalledelcauca[40] = "1087-Yumbo";
            Municipiosvalledelcauca[41] = "1092-Zarzal";
            return Municipiosvalledelcauca;
        }
        String[] Municipiosvaupes = new String[3];
        if (Departamento.equalsIgnoreCase("97-VAUPÉS")) {
            Municipiosvaupes[0] = "174-Carurú";
            Municipiosvaupes[1] = "560-Mitú";
            Municipiosvaupes[2] = "964-Taraira";
            return Municipiosvaupes;
        }
        String[] Municipiosvichada = new String[4];
        if (Departamento.equalsIgnoreCase("99-VICHADA")) {
            Municipiosvichada[0] = "260-Cumaribo";
            Municipiosvichada[1] = "480-La Primavera";
            Municipiosvichada[2] = "697-Puerto Carreño";
            Municipiosvichada[3] = "886-Santa Rosalía";
            return Municipiosvichada;
        }
        return null;
   }
    private void cbDepartamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbDepartamentoActionPerformed
    }//GEN-LAST:event_cbDepartamentoActionPerformed

    private void cbMunicipioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbMunicipioActionPerformed
    }//GEN-LAST:event_cbMunicipioActionPerformed

    private void BtnBuscarTrabajadorMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnBuscarTrabajadorMouseClicked
        ListaTrabajadores2 ventana;
        ventana = new ListaTrabajadores2();
        ventana.setVisible(true);
        this.hide();
    }//GEN-LAST:event_BtnBuscarTrabajadorMouseClicked

    private void jTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableMouseClicked
        try {
            String Idviaje, Cedulatrabajador, Placa, Departamento, Municipio, Fecha, Nummanifiesto, Valorflete;
            Idviaje = (String) jTable.getValueAt(jTable.getSelectedRow(), 0);
            Placa = (String) jTable.getValueAt(jTable.getSelectedRow(), 1);
            Cedulatrabajador = (String) jTable.getValueAt(jTable.getSelectedRow(), 2);
            Departamento = (String) jTable.getValueAt(jTable.getSelectedRow(), 3);
            Municipio = (String) jTable.getValueAt(jTable.getSelectedRow(), 4);
            Fecha = (String) jTable.getValueAt(jTable.getSelectedRow(), 5);
            Nummanifiesto = (String) jTable.getValueAt(jTable.getSelectedRow(), 6);
            Valorflete = (String) jTable.getValueAt(jTable.getSelectedRow(), 7);
            IdViajejTextField.setText(Idviaje);
            CedulaTrabajadorRecibejTextField.setText(Cedulatrabajador);
            PlacaRecibejTextField.setText(Placa);
            cbDepartamento.setSelectedItem(Departamento);
            cbMunicipio.setSelectedItem(Municipio);
            TxtFechajTextField.setText(Fecha);
            NumeroManifiestojTextField.setText(Nummanifiesto);
            ValorFletejTextField.setText(Valorflete);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Operacion No Permitida");
        }
    }//GEN-LAST:event_jTableMouseClicked

    private void ValorFletejTextFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ValorFletejTextFieldKeyTyped
      char c = evt.getKeyChar();
        if (c < '0' || c > '9') {
            evt.consume();
}
    }//GEN-LAST:event_ValorFletejTextFieldKeyTyped

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Viajes().setVisible(true);
            }
        });

    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BtnBuscarTrabajador;
    private javax.swing.JLabel BtnEliminar;
    private javax.swing.JLabel BtnGuardar;
    private javax.swing.JLabel BtnLimpiar;
    private javax.swing.JLabel BtnModificar;
    private javax.swing.JLabel Btnbuscarvehiculo;
    public static javax.swing.JTextField CedulaTrabajadorRecibejTextField;
    private com.toedter.calendar.JDateChooser FechajDateChooser;
    private javax.swing.JLabel FondojLabel;
    private javax.swing.JTextField IdViajejTextField;
    private javax.swing.JTextField NumeroManifiestojTextField;
    public static javax.swing.JTextField PlacaRecibejTextField;
    private javax.swing.JLabel Regresar;
    private javax.swing.JTextField TxtFechajTextField;
    private javax.swing.JTextField ValorFletejTextField;
    private javax.swing.JComboBox cbDepartamento;
    private javax.swing.JComboBox cbMunicipio;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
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
