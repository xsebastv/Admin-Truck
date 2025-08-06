package clases;

import clasesprueba.*;
import conexion.Conectar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ListaGeneral {

    ResultSet rs;

    public DefaultTableModel mostrarVehiculos() {
        String[] nombreColumnas = {"Placa", "Capacidad Carga", "Tipo Vehiculo", "Modelo", "Marca"};
        String[] registros = new String[5];
        DefaultTableModel modelo = new DefaultTableModel(null, nombreColumnas);

        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();
            String sql = "select Placa, CapacidadCarga , TipoVehiculo, Modelo, Marca from vehiculos";
            PreparedStatement pst = cx.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                registros[0] = rs.getString("Placa");
                registros[1] = rs.getString("CapacidadCarga");
                registros[2] = rs.getString("TipoVehiculo");
                registros[3] = rs.getString("Modelo");
                registros[4] = rs.getString("Marca");
                modelo.addRow(registros);
            }

         
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());

        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e);
            }
        }
        return modelo;
   
    }

    public DefaultTableModel mostrarTrabajadores() {
        String[] nombreColumnas = {"Cedula Trabajador", "Nombre", "Apellidos", "Direccion", "Telefono"};
        String[] registros = new String[5];
        DefaultTableModel modelo = new DefaultTableModel(null, nombreColumnas);

        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();
            String sql = "select Cedulatrabajador, Nombre, Apellido, Direccion, Telefono from trabajadores";
            PreparedStatement pst = cx.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                registros[0] = rs.getString("Cedulatrabajador");
                registros[1] = rs.getString("Nombre");
                registros[2] = rs.getString("Apellido");
                registros[3] = rs.getString("Direccion");
                registros[4] = rs.getString("Telefono");
                modelo.addRow(registros);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());

        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e);
            }
        }
        return modelo;
    }
}
