package Login;

import clases.CrearUsuario;
import java.awt.Image;
import java.awt.Toolkit;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class CrearUsuarioIntf extends javax.swing.JFrame {

    public CrearUsuarioIntf() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @Override
    public Image getIconImage() {
        Image retValue = Toolkit.getDefaultToolkit().
                getImage(ClassLoader.getSystemResource("Imagenes/icono.png"));

        return retValue;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BtnCrearUsuario = new javax.swing.JLabel();
        ContraseñajTextField = new javax.swing.JTextField();
        CrearusuariojLabel1 = new javax.swing.JLabel();
        NombrejTextField1 = new javax.swing.JTextField();
        UsuariojTextField1 = new javax.swing.JTextField();
        NombrejLabel = new javax.swing.JLabel();
        UsuariojLabel = new javax.swing.JLabel();
        ContraseñajLabel = new javax.swing.JLabel();
        jLabelFondo = new javax.swing.JLabel();
        BtnCrearUsuario1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jButtonsalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setIconImage(getIconImage());
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BtnCrearUsuario.setBackground(new java.awt.Color(255, 255, 255));
        BtnCrearUsuario.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        BtnCrearUsuario.setForeground(new java.awt.Color(0, 0, 0));
        BtnCrearUsuario.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        BtnCrearUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Camion.png"))); // NOI18N
        BtnCrearUsuario.setText("Crear Usuario");
        BtnCrearUsuario.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0)));
        BtnCrearUsuario.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnCrearUsuario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnCrearUsuarioMouseClicked(evt);
            }
        });
        getContentPane().add(BtnCrearUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 300, 190, 50));

        ContraseñajTextField.setBackground(new java.awt.Color(255, 255, 255));
        ContraseñajTextField.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        ContraseñajTextField.setForeground(new java.awt.Color(0, 0, 0));
        ContraseñajTextField.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        ContraseñajTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ContraseñajTextFieldActionPerformed(evt);
            }
        });
        getContentPane().add(ContraseñajTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 240, 340, 30));

        CrearusuariojLabel1.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        CrearusuariojLabel1.setForeground(new java.awt.Color(0, 0, 0));
        CrearusuariojLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        CrearusuariojLabel1.setText("Crear Usuario");
        getContentPane().add(CrearusuariojLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 80, 340, -1));

        NombrejTextField1.setBackground(new java.awt.Color(255, 255, 255));
        NombrejTextField1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        NombrejTextField1.setForeground(new java.awt.Color(0, 0, 0));
        NombrejTextField1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NombrejTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NombrejTextField1ActionPerformed(evt);
            }
        });
        getContentPane().add(NombrejTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 140, 340, 30));

        UsuariojTextField1.setBackground(new java.awt.Color(255, 255, 255));
        UsuariojTextField1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        UsuariojTextField1.setForeground(new java.awt.Color(0, 0, 0));
        UsuariojTextField1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        UsuariojTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UsuariojTextField1ActionPerformed(evt);
            }
        });
        getContentPane().add(UsuariojTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 190, 340, 30));

        NombrejLabel.setBackground(new java.awt.Color(0, 0, 0));
        NombrejLabel.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        NombrejLabel.setForeground(new java.awt.Color(0, 0, 0));
        NombrejLabel.setText("Nombre:");
        getContentPane().add(NombrejLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 140, -1, -1));

        UsuariojLabel.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        UsuariojLabel.setForeground(new java.awt.Color(0, 0, 0));
        UsuariojLabel.setText("Usuario:");
        getContentPane().add(UsuariojLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 190, -1, -1));

        ContraseñajLabel.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        ContraseñajLabel.setForeground(new java.awt.Color(0, 0, 0));
        ContraseñajLabel.setText("Contraseña:");
        getContentPane().add(ContraseñajLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 240, -1, -1));

        jLabelFondo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Logo Admin Truck 500x500.png"))); // NOI18N
        jLabelFondo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabelFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 290, 450));

        BtnCrearUsuario1.setBackground(new java.awt.Color(255, 255, 255));
        BtnCrearUsuario1.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        BtnCrearUsuario1.setForeground(new java.awt.Color(0, 0, 0));
        BtnCrearUsuario1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        BtnCrearUsuario1.setText("Regresar ");
        BtnCrearUsuario1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0)));
        BtnCrearUsuario1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnCrearUsuario1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnCrearUsuario1MouseClicked(evt);
            }
        });
        getContentPane().add(BtnCrearUsuario1, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 300, 160, 50));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 300, 160, 50));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 300, 190, 50));

        jPanel4.setBackground(new java.awt.Color(37, 117, 163));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButtonsalir.setBackground(new java.awt.Color(255, 255, 255));
        jButtonsalir.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jButtonsalir.setForeground(new java.awt.Color(0, 0, 0));
        jButtonsalir.setText("Salir");
        jButtonsalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonsalirActionPerformed(evt);
            }
        });
        jPanel4.add(jButtonsalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 10, 80, 30));

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 820, 470));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnCrearUsuarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCrearUsuarioMouseClicked
 if (NombrejTextField1.getText().equals("") || UsuariojTextField1.getText().equals("") || ContraseñajTextField.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Datos Incompletos", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
String nombre, usuario, contraseña;
        nombre = NombrejTextField1.getText();
        usuario = UsuariojTextField1.getText();
        contraseña = ContraseñajTextField.getText();

        CrearUsuario crearusuario = new CrearUsuario();
        try {
            crearusuario.Crearusuario(nombre, usuario, contraseña);
        } catch (SQLException ex) {
            Logger.getLogger(CrearUsuarioIntf.class.getName()).log(Level.SEVERE, null, ex);
        }
        JOptionPane.showMessageDialog(null, "Registro guardado exitosamente");  
}
    }//GEN-LAST:event_BtnCrearUsuarioMouseClicked

    private void ContraseñajTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ContraseñajTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ContraseñajTextFieldActionPerformed

    private void NombrejTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NombrejTextField1ActionPerformed
        
    }//GEN-LAST:event_NombrejTextField1ActionPerformed

    private void UsuariojTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UsuariojTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_UsuariojTextField1ActionPerformed

    private void BtnCrearUsuario1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCrearUsuario1MouseClicked
        Frm_login ventana;
        ventana = new Frm_login();
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BtnCrearUsuario1MouseClicked

    private void jButtonsalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonsalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_jButtonsalirActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new CrearUsuarioIntf().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BtnCrearUsuario;
    private javax.swing.JLabel BtnCrearUsuario1;
    private javax.swing.JLabel ContraseñajLabel;
    private javax.swing.JTextField ContraseñajTextField;
    private javax.swing.JLabel CrearusuariojLabel1;
    private javax.swing.JLabel NombrejLabel;
    private javax.swing.JTextField NombrejTextField1;
    private javax.swing.JLabel UsuariojLabel;
    private javax.swing.JTextField UsuariojTextField1;
    private javax.swing.JButton jButtonsalir;
    private javax.swing.JLabel jLabelFondo;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    // End of variables declaration//GEN-END:variables
}
