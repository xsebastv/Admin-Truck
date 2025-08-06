package Formularios;

import clases.ListaGeneral;
import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ListaTrabajadores2 extends javax.swing.JFrame {

    DefaultTableModel modelo;

    public ListaTrabajadores2() {
        initComponents();
        this.setLocationRelativeTo(null);
        mostrar();
    }

    public void mostrar() {
        ListaGeneral listageneral = new ListaGeneral();
        DefaultTableModel modelo = listageneral.mostrarTrabajadores();
        jTable.setModel(modelo);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Regresar = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        NombreEnviojTextField = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        CedulaTrabajadorEnviojTextField = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));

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

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Lista De Trabajadores");

        jLabel2.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Seleccione un elemento con doble Click");

        NombreEnviojTextField.setEditable(false);
        NombreEnviojTextField.setBackground(new java.awt.Color(255, 255, 255));
        NombreEnviojTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        NombreEnviojTextField.setForeground(new java.awt.Color(0, 0, 0));
        NombreEnviojTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NombreEnviojTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NombreEnviojTextFieldActionPerformed(evt);
            }
        });
        NombreEnviojTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                NombreEnviojTextFieldKeyTyped(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Cedula Trabajador:");

        jLabel4.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Nombre:");

        CedulaTrabajadorEnviojTextField.setEditable(false);
        CedulaTrabajadorEnviojTextField.setBackground(new java.awt.Color(255, 255, 255));
        CedulaTrabajadorEnviojTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        CedulaTrabajadorEnviojTextField.setForeground(new java.awt.Color(0, 0, 0));
        CedulaTrabajadorEnviojTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        CedulaTrabajadorEnviojTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CedulaTrabajadorEnviojTextFieldActionPerformed(evt);
            }
        });
        CedulaTrabajadorEnviojTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                CedulaTrabajadorEnviojTextFieldKeyTyped(evt);
            }
        });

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
        jTable.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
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
        jTable.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jTable.setDoubleBuffered(true);
        jTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Regresar)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(CedulaTrabajadorEnviojTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(NombreEnviojTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Regresar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(CedulaTrabajadorEnviojTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NombreEnviojTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void RegresarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RegresarMouseClicked
        String Placa;
        Placa = Viajes.PlacaRecibejTextField.getText();
        Viajes ventana;
        ventana = new Viajes();
        ventana.setVisible(true);
this.hide();
        Viajes.PlacaRecibejTextField.setText(Placa);
        Viajes.CedulaTrabajadorRecibejTextField.setText(CedulaTrabajadorEnviojTextField.getText());

    }//GEN-LAST:event_RegresarMouseClicked

    private void NombreEnviojTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NombreEnviojTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NombreEnviojTextFieldActionPerformed

    private void NombreEnviojTextFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NombreEnviojTextFieldKeyTyped
        char c = evt.getKeyChar();
        if ((c < 'A' || c > 'Z') && (c != (char) KeyEvent.VK_SPACE)) {
            evt.consume();
        }
    }//GEN-LAST:event_NombreEnviojTextFieldKeyTyped

    private void CedulaTrabajadorEnviojTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CedulaTrabajadorEnviojTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CedulaTrabajadorEnviojTextFieldActionPerformed

    private void CedulaTrabajadorEnviojTextFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CedulaTrabajadorEnviojTextFieldKeyTyped
        char c = evt.getKeyChar();
        if (c < '0' || c > '0') {
            evt.consume();
        }
    }//GEN-LAST:event_CedulaTrabajadorEnviojTextFieldKeyTyped

    private void jTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableMouseClicked
        try {
            String Cedulatrabajador, Nombre;
            Cedulatrabajador = (String) jTable.getValueAt(jTable.getSelectedRow(), 0);
            Nombre = (String) jTable.getValueAt(jTable.getSelectedRow(), 1);

            CedulaTrabajadorEnviojTextField.setText(Cedulatrabajador);
            NombreEnviojTextField.setText(Nombre);
            Viajes.CedulaTrabajadorRecibejTextField.setText(CedulaTrabajadorEnviojTextField.getText());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Operacion No Permitida");
        }

    }//GEN-LAST:event_jTableMouseClicked

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new ListaTrabajadores2().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static javax.swing.JTextField CedulaTrabajadorEnviojTextField;
    public static javax.swing.JTextField NombreEnviojTextField;
    private javax.swing.JLabel Regresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable;
    // End of variables declaration//GEN-END:variables
}
