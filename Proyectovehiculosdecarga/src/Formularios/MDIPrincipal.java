
package Formularios;

import FormulariosPruebas.PruebaspersonasJInternalFrame;
import formulariospruebas.ComisionistasPrincipalJFrame;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.ImageIcon;

public class MDIPrincipal extends javax.swing.JFrame {

    public MDIPrincipal() {
        initComponents();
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

        ImageIcon icon = new ImageIcon(getClass().getResource("/Imagenes/Fondo 1080.jpg"));
        Image image = icon.getImage();
        jDesktopPane1 = new javax.swing.JDesktopPane(){

            public void paintComponent(Graphics g){
                g.drawImage(image,0,0,getWidth(),getHeight(),this);
            }
        };
        TrabajadoresBtn = new javax.swing.JLabel();
        VehiculosBtn = new javax.swing.JLabel();
        ViajesBtn = new javax.swing.JLabel();
        NominaBtn = new javax.swing.JLabel();
        MantenimientosBtn = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenuArchivo = new javax.swing.JMenu();
        jMenuItemSalir = new javax.swing.JMenuItem();
        jMenuInicio = new javax.swing.JMenu();
        jMenuItemVehiculos = new javax.swing.JMenuItem();
        jMenuItemTrabajadores = new javax.swing.JMenuItem();
        jMenuViajes = new javax.swing.JMenu();
        jMenuItemViaje = new javax.swing.JMenuItem();
        jMenuGastos = new javax.swing.JMenu();
        MantenimientojMenuItem = new javax.swing.JMenuItem();
        AñadirNominajMenuItem = new javax.swing.JMenuItem();
        jMenuAcercade = new javax.swing.JMenu();
        jMenuItemInformacion = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setAlwaysOnTop(true);
        setExtendedState(6);
        setIconImage(getIconImage());
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jDesktopPane1.setBackground(new java.awt.Color(255, 255, 255));
        jDesktopPane1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TrabajadoresBtn.setBackground(new java.awt.Color(255, 255, 255));
        TrabajadoresBtn.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        TrabajadoresBtn.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TrabajadoresBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Trabajador.png"))); // NOI18N
        TrabajadoresBtn.setText("Trabajadores");
        TrabajadoresBtn.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        TrabajadoresBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        TrabajadoresBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TrabajadoresBtnMouseClicked(evt);
            }
        });
        jDesktopPane1.add(TrabajadoresBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 20, 590, 190));

        VehiculosBtn.setBackground(new java.awt.Color(0, 102, 204));
        VehiculosBtn.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        VehiculosBtn.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        VehiculosBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Vehiculo.png"))); // NOI18N
        VehiculosBtn.setText("Vehiculos");
        VehiculosBtn.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        VehiculosBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        VehiculosBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                VehiculosBtnMouseClicked(evt);
            }
        });
        jDesktopPane1.add(VehiculosBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 560, 190));

        ViajesBtn.setBackground(new java.awt.Color(255, 255, 255));
        ViajesBtn.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        ViajesBtn.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ViajesBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Ruta.png"))); // NOI18N
        ViajesBtn.setText("Añadir Viaje");
        ViajesBtn.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        ViajesBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        ViajesBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ViajesBtnMouseClicked(evt);
            }
        });
        jDesktopPane1.add(ViajesBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1320, 20, 560, 190));

        NominaBtn.setBackground(new java.awt.Color(255, 255, 255));
        NominaBtn.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        NominaBtn.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        NominaBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Nomina.png"))); // NOI18N
        NominaBtn.setText("Nomina");
        NominaBtn.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        NominaBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        NominaBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                NominaBtnMouseClicked(evt);
            }
        });
        jDesktopPane1.add(NominaBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 280, 590, 200));

        MantenimientosBtn.setBackground(new java.awt.Color(255, 255, 255));
        MantenimientosBtn.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        MantenimientosBtn.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        MantenimientosBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/mantenimiento png.png"))); // NOI18N
        MantenimientosBtn.setText("Mantenimientos");
        MantenimientosBtn.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        MantenimientosBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        MantenimientosBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                MantenimientosBtnMouseClicked(evt);
            }
        });
        jDesktopPane1.add(MantenimientosBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, 560, 200));

        getContentPane().add(jDesktopPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 1010));

        jMenuArchivo.setText("Archivo");
        jMenuArchivo.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        jMenuItemSalir.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jMenuItemSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Salir 36x36.png"))); // NOI18N
        jMenuItemSalir.setText("Salir");
        jMenuItemSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemSalirActionPerformed(evt);
            }
        });
        jMenuArchivo.add(jMenuItemSalir);

        jMenuBar1.add(jMenuArchivo);

        jMenuInicio.setText("Inicio");
        jMenuInicio.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        jMenuItemVehiculos.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jMenuItemVehiculos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Vehiculo 30x32.png"))); // NOI18N
        jMenuItemVehiculos.setText("Vehiculos");
        jMenuItemVehiculos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemVehiculosActionPerformed(evt);
            }
        });
        jMenuInicio.add(jMenuItemVehiculos);

        jMenuItemTrabajadores.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jMenuItemTrabajadores.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Trabajador 32x36.png"))); // NOI18N
        jMenuItemTrabajadores.setText("Trabajadores");
        jMenuItemTrabajadores.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemTrabajadoresActionPerformed(evt);
            }
        });
        jMenuInicio.add(jMenuItemTrabajadores);

        jMenuBar1.add(jMenuInicio);

        jMenuViajes.setText("Viajes");
        jMenuViajes.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        jMenuItemViaje.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jMenuItemViaje.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Ruta 36x36.png"))); // NOI18N
        jMenuItemViaje.setText("Añadir Viaje");
        jMenuItemViaje.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemViajeActionPerformed(evt);
            }
        });
        jMenuViajes.add(jMenuItemViaje);

        jMenuBar1.add(jMenuViajes);

        jMenuGastos.setText("Gastos");
        jMenuGastos.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        MantenimientojMenuItem.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        MantenimientojMenuItem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/mantenimiento 36x36.png"))); // NOI18N
        MantenimientojMenuItem.setText("Añadir Mantenimiento");
        MantenimientojMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MantenimientojMenuItemActionPerformed(evt);
            }
        });
        jMenuGastos.add(MantenimientojMenuItem);

        AñadirNominajMenuItem.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        AñadirNominajMenuItem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Nomina 36x36.png"))); // NOI18N
        AñadirNominajMenuItem.setText("Añadir Nomina");
        AñadirNominajMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AñadirNominajMenuItemActionPerformed(evt);
            }
        });
        jMenuGastos.add(AñadirNominajMenuItem);

        jMenuBar1.add(jMenuGastos);

        jMenuAcercade.setText("Acerca De");
        jMenuAcercade.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        jMenuItemInformacion.setText("Informacion");
        jMenuItemInformacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemInformacionActionPerformed(evt);
            }
        });
        jMenuAcercade.add(jMenuItemInformacion);

        jMenuBar1.add(jMenuAcercade);

        setJMenuBar(jMenuBar1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuItemSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_jMenuItemSalirActionPerformed

    private void jMenuItemViajeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemViajeActionPerformed
        Viajes ventana;
        ventana = new Viajes();
        ventana.setVisible(true);
        this.hide();
    }//GEN-LAST:event_jMenuItemViajeActionPerformed

    private void jMenuItemInformacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemInformacionActionPerformed
        AcercaDeJInternalFrame acercade = new AcercaDeJInternalFrame();
        jDesktopPane1.add(acercade);
        Dimension desktopSize = jDesktopPane1.getSize();
        Dimension FrameSize = acercade.getSize();
        acercade.setLocation((desktopSize.width - FrameSize.width) / 2, (desktopSize.height - FrameSize.height) / 2);
        acercade.show();
    }//GEN-LAST:event_jMenuItemInformacionActionPerformed

    private void jMenuItemTrabajadoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemTrabajadoresActionPerformed
        TrabajadoresJInternalFrame trabajadores = new TrabajadoresJInternalFrame();
        jDesktopPane1.add(trabajadores);
        Dimension desktopSize = jDesktopPane1.getSize();
        Dimension FrameSize = trabajadores.getSize();
        trabajadores.setLocation((desktopSize.width - FrameSize.width) / 2, (desktopSize.height - FrameSize.height) / 2);
        trabajadores.show();
    }//GEN-LAST:event_jMenuItemTrabajadoresActionPerformed

    private void jMenuItemVehiculosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemVehiculosActionPerformed
        VehiculosJInternalFrame vehiculos = new VehiculosJInternalFrame();
        jDesktopPane1.add(vehiculos);
        Dimension desktopSize = jDesktopPane1.getSize();
        Dimension FrameSize = vehiculos.getSize();
        vehiculos.setLocation((desktopSize.width - FrameSize.width) / 2, (desktopSize.height - FrameSize.height) / 2);
        vehiculos.show();
    }//GEN-LAST:event_jMenuItemVehiculosActionPerformed

    private void MantenimientojMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MantenimientojMenuItemActionPerformed
        Mantenimientos ventana;
        ventana = new Mantenimientos();
        ventana.setVisible(true);
      this.hide();
    }//GEN-LAST:event_MantenimientojMenuItemActionPerformed

    private void AñadirNominajMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AñadirNominajMenuItemActionPerformed
        Nomina ventana;
        ventana = new Nomina();
        ventana.setVisible(true);
      this.hide();
    }//GEN-LAST:event_AñadirNominajMenuItemActionPerformed

    private void TrabajadoresBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TrabajadoresBtnMouseClicked
        TrabajadoresJInternalFrame trabajadores = new TrabajadoresJInternalFrame();
        jDesktopPane1.add(trabajadores);
        Dimension desktopSize = jDesktopPane1.getSize();
        Dimension FrameSize = trabajadores.getSize();
        trabajadores.setLocation((desktopSize.width - FrameSize.width) / 2, (desktopSize.height - FrameSize.height) / 2);
        trabajadores.show();
    }//GEN-LAST:event_TrabajadoresBtnMouseClicked

    private void ViajesBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ViajesBtnMouseClicked
        Viajes ventana;
        ventana = new Viajes();
        ventana.setVisible(true);
      this.hide();
    }//GEN-LAST:event_ViajesBtnMouseClicked

    private void MantenimientosBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MantenimientosBtnMouseClicked
        Mantenimientos ventana;
        ventana = new Mantenimientos();
        ventana.setVisible(true);
       this.hide();
    }//GEN-LAST:event_MantenimientosBtnMouseClicked

    private void NominaBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NominaBtnMouseClicked
         Nomina ventana;
        ventana = new Nomina();
        ventana.setVisible(true);
      this.hide();
    }//GEN-LAST:event_NominaBtnMouseClicked

    private void VehiculosBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_VehiculosBtnMouseClicked
        VehiculosJInternalFrame vehiculos = new VehiculosJInternalFrame();
        jDesktopPane1.add(vehiculos);
        Dimension desktopSize = jDesktopPane1.getSize();
        Dimension FrameSize = vehiculos.getSize();
        vehiculos.setLocation((desktopSize.width - FrameSize.width) / 2, (desktopSize.height - FrameSize.height) / 2);
        vehiculos.show();
    }//GEN-LAST:event_VehiculosBtnMouseClicked

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new MDIPrincipal().setVisible(true);
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem AñadirNominajMenuItem;
    private javax.swing.JMenuItem MantenimientojMenuItem;
    private javax.swing.JLabel MantenimientosBtn;
    private javax.swing.JLabel NominaBtn;
    private javax.swing.JLabel TrabajadoresBtn;
    private javax.swing.JLabel VehiculosBtn;
    private javax.swing.JLabel ViajesBtn;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JMenu jMenuAcercade;
    private javax.swing.JMenu jMenuArchivo;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenu jMenuGastos;
    private javax.swing.JMenu jMenuInicio;
    private javax.swing.JMenuItem jMenuItemInformacion;
    private javax.swing.JMenuItem jMenuItemSalir;
    private javax.swing.JMenuItem jMenuItemTrabajadores;
    private javax.swing.JMenuItem jMenuItemVehiculos;
    private javax.swing.JMenuItem jMenuItemViaje;
    private javax.swing.JMenu jMenuViajes;
    // End of variables declaration//GEN-END:variables
}
