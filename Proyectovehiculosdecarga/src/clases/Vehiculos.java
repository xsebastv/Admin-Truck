package clases;

import conexion.Conectar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Vehiculos {

    ResultSet rs;

    public String getPlaca() {
        return _placa;
    }

    public void setPlaca(String _placa) {
        this._placa = _placa;
    }

    public String getCapacidadcarga() {
        return _capacidadcarga;
    }

    public void setCapacidadcarga(String _capacidadcarga) {
        this._capacidadcarga = _capacidadcarga;
    }

    public String getTipovehiculo() {
        return _tipovehiculo;
    }

    public void setTipovehiculo(String _tipovehiculo) {
        this._tipovehiculo = _tipovehiculo;
    }

    public String getModelo() {
        return _modelo;
    }

    public void setModelo(String _modelo) {
        this._modelo = _modelo;
    }

    public String getMarca() {
        return _marca;
    }

    public void setMarca(String _marca) {
        this._marca = _marca;
    }

    public Vehiculos(String _capacidadcarga, String _tipovehiculo, String _modelo, String _marca) {
        this._capacidadcarga = _capacidadcarga;
        this._tipovehiculo = _tipovehiculo;
        this._modelo = _modelo;
        this._marca = _marca;
    }

    private String _placa;
    private String _capacidadcarga;
    private String _tipovehiculo;
    private String _modelo;
    private String _marca;

    public Vehiculos() {

    }

    public void Crearvehiculo(String placa, String capacidadcarga, String tipovehiculo, String modelo, String marca) throws SQLException {
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();
            String sql = ("INSERT INTO `vehiculos` (`Placa`,`CapacidadCarga`, `TipoVehiculo`, `Modelo`, `Marca`) VALUES (?,?,?,?,?)");
            PreparedStatement pst = cx.prepareStatement(sql);
            pst.setString(1, placa);
            pst.setString(2, capacidadcarga);
            pst.setString(3, tipovehiculo);
            pst.setString(4, modelo);
            pst.setString(5, marca);
            JOptionPane.showMessageDialog(null, "Vehiculo Guardado exitosamente");
            pst.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error Al Ingresar El Vehiculo");

        }
    }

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

    public void eliminarVehiculos(String vehiculos, String Placa) {
        boolean rpta = false;
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();

            String sql = "DELETE FROM " + vehiculos + " WHERE Placa =?;";
            PreparedStatement pst = cx.prepareStatement(sql);

            pst = cx.prepareStatement(sql);
            pst.setString(1, Placa);
            rpta = pst.executeUpdate() == 1;
            if (rpta == true) {
                JOptionPane.showMessageDialog(null, "Vehiculo Eliminado");
            } else {
                JOptionPane.showMessageDialog(null, "El Vehiculo no se ha encontrado");
            }
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public boolean actualizarVehiculos(String Placa, String CapacidadCarga, String TipoVehiculo, String Modelo, String Marca) {
        boolean rpta = false;
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();

            String sql;
            sql = ("UPDATE `vehiculos` SET `CapacidadCarga` = ?, `TipoVehiculo` = ?, `Modelo` = ?, `Marca` = ? WHERE `vehiculos`.`Placa` = ?;");

            PreparedStatement pst = cx.prepareStatement(sql);

           
            pst.setString(1, CapacidadCarga);
            pst.setString(2, TipoVehiculo);
            pst.setString(3, Modelo);
            pst.setString(4, Marca);
 pst.setString(5, Placa);
           
            rpta = pst.executeUpdate() == 1;
            if (rpta == true) {
                JOptionPane.showMessageDialog(null, "Vehiculo Actualizado");
            } else {
                JOptionPane.showMessageDialog(null, "Vehiculo No Encontrado");
            }
            pst.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);

        }
        return rpta;
    }

}
