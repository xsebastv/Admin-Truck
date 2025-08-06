package Login;

import Formularios.MDIPrincipal;
import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.JOptionPane;

public class Frm_login extends javax.swing.JFrame {

    public Frm_login() {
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

        jButtonsalir = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        TxtUsuario = new javax.swing.JTextField();
        Txtcontraseña = new javax.swing.JPasswordField();
        jLabelusuario = new javax.swing.JLabel();
        jLabelcontraseña = new javax.swing.JLabel();
        jLabelFondo = new javax.swing.JLabel();
        BtnIniciarSesion = new javax.swing.JLabel();
        BtnCrearUsuario = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        CrearusuariojLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setIconImage(getIconImage());
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButtonsalir.setBackground(new java.awt.Color(255, 255, 255));
        jButtonsalir.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jButtonsalir.setForeground(new java.awt.Color(0, 0, 0));
        jButtonsalir.setText("Salir");
        jButtonsalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonsalirActionPerformed(evt);
            }
        });
        getContentPane().add(jButtonsalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 10, 80, 30));

        jPanel1.setBackground(new java.awt.Color(37, 117, 163));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jPanel1.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TxtUsuario.setBackground(new java.awt.Color(255, 255, 255));
        TxtUsuario.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        TxtUsuario.setForeground(new java.awt.Color(0, 0, 0));
        TxtUsuario.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TxtUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtUsuarioActionPerformed(evt);
            }
        });
        jPanel1.add(TxtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 200, 290, 30));

        Txtcontraseña.setBackground(new java.awt.Color(255, 255, 255));
        Txtcontraseña.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        Txtcontraseña.setForeground(new java.awt.Color(0, 0, 0));
        Txtcontraseña.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Txtcontraseña.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtcontraseñaActionPerformed(evt);
            }
        });
        jPanel1.add(Txtcontraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 250, 290, 30));

        jLabelusuario.setBackground(new java.awt.Color(255, 255, 255));
        jLabelusuario.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        jLabelusuario.setForeground(new java.awt.Color(0, 0, 0));
        jLabelusuario.setText("Usuario:");
        jPanel1.add(jLabelusuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 200, 120, 30));

        jLabelcontraseña.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        jLabelcontraseña.setForeground(new java.awt.Color(0, 0, 0));
        jLabelcontraseña.setText("Contraseña:");
        jPanel1.add(jLabelcontraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(346, 250, 130, 30));

        jLabelFondo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Logo Admin Truck 500x500.png"))); // NOI18N
        jLabelFondo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jPanel1.add(jLabelFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 300, 450));

        BtnIniciarSesion.setBackground(new java.awt.Color(255, 255, 255));
        BtnIniciarSesion.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        BtnIniciarSesion.setForeground(new java.awt.Color(0, 0, 0));
        BtnIniciarSesion.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        BtnIniciarSesion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Camion.png"))); // NOI18N
        BtnIniciarSesion.setText("Iniciar Sesion");
        BtnIniciarSesion.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0)));
        BtnIniciarSesion.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnIniciarSesion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnIniciarSesionMouseClicked(evt);
            }
        });
        jPanel1.add(BtnIniciarSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 310, 190, 50));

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
        jPanel1.add(BtnCrearUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 310, 190, 50));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 310, 190, 50));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 310, 190, 50));

        CrearusuariojLabel1.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        CrearusuariojLabel1.setForeground(new java.awt.Color(0, 0, 0));
        CrearusuariojLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        CrearusuariojLabel1.setText("Inicio De Sesión");
        jPanel1.add(CrearusuariojLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 140, 290, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 820, 470));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonsalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonsalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_jButtonsalirActionPerformed

    private void TxtUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtUsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtUsuarioActionPerformed

    private void TxtcontraseñaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtcontraseñaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtcontraseñaActionPerformed

    private void BtnIniciarSesionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnIniciarSesionMouseClicked
        if (TxtUsuario.getText().equals("") || Txtcontraseña.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Datos Incompletos", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            MDIPrincipal ventana;
            ventana = new MDIPrincipal();
            ventana.setVisible(true);
            this.dispose();
         }    }//GEN-LAST:event_BtnIniciarSesionMouseClicked

    private void BtnCrearUsuarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCrearUsuarioMouseClicked
        CrearUsuarioIntf ventana;
        ventana = new CrearUsuarioIntf();
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BtnCrearUsuarioMouseClicked

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new Frm_login().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BtnCrearUsuario;
    private javax.swing.JLabel BtnIniciarSesion;
    private javax.swing.JLabel CrearusuariojLabel1;
    private javax.swing.JTextField TxtUsuario;
    private javax.swing.JPasswordField Txtcontraseña;
    private javax.swing.JButton jButtonsalir;
    private javax.swing.JLabel jLabelFondo;
    private javax.swing.JLabel jLabelcontraseña;
    private javax.swing.JLabel jLabelusuario;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    // End of variables declaration//GEN-END:variables
}
