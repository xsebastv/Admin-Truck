package clases;

import conexion.Conectar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Cl_Mantenimientos {

    ResultSet rs;

    public String getPlaca() {
        return _placa;
    }

    public void setPlaca(String _placa) {
        this._placa = _placa;
    }

    public String getFecha() {
        return _fecha;
    }

    public void setFecha(String _fecha) {
        this._fecha = _fecha;
    }

    public String getNombremantenimiento() {
        return _nombremantenimiento;
    }

    public void setNombremantenimiento(String _nombremantenimiento) {
        this._nombremantenimiento = _nombremantenimiento;
    }

    public String getObservacionmantenimiento() {
        return _observacionmantenimiento;
    }

    public void setObservacionmantenimiento(String _observacionmantenimiento) {
        this._observacionmantenimiento = _observacionmantenimiento;
    }

    public double getValormantenimiento() {
        return _valormantenimiento;
    }

    public void setValormantenimiento(double _valormantenimiento) {
        this._valormantenimiento = _valormantenimiento;
    }

    public Cl_Mantenimientos(String _fecha, String _nombremantenimiento, String _observacionmantenimiento, double _valormantenimiento) {
        this._fecha = _fecha;
        this._nombremantenimiento = _nombremantenimiento;
        this._observacionmantenimiento = _observacionmantenimiento;
        this._valormantenimiento = _valormantenimiento;
    }

    private String _placa;
    private String _fecha;
    private String _nombremantenimiento;
    private String _observacionmantenimiento;
    private double _valormantenimiento;

    public Cl_Mantenimientos() {

    }

    public void Añadirmantenimiento(String Placa, String Fecha, String Nombremantenimiento, String Observacionmantenimiento, double Valormantenimiento) {
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();
            String sql = ("INSERT INTO `mantenimientos` ( `Placa`, `Fecha`, `Nombremantenimiento`, `Observacionmantenimiento`, `Valormantenimiento`) VALUES (?,?,?,?,?)");
            PreparedStatement pst = cx.prepareStatement(sql);

            pst.setString(1, Placa);
            pst.setString(2, Fecha);
            pst.setString(3, Nombremantenimiento);
            pst.setString(4, Observacionmantenimiento);
            pst.setDouble(5, Valormantenimiento);
            JOptionPane.showMessageDialog(null, "El registro ha sido insertado correctamente");
            pst.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Operacion No Permitida");

        }
    }

    public DefaultTableModel MostrarMantenimientos() {
        String[] nombreColumnas = {"Id Mantenimiento ", "Placa ", "Fecha", "Nombre Mantenimiento", "Observacion Mantenimiento", "Valor Mantenimiento"};
        String[] registros = new String[6];
        DefaultTableModel modelo = new DefaultTableModel(null, nombreColumnas);

        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();
            String sql = "select Idmantenimiento , Placa, Fecha , Nombremantenimiento, Observacionmantenimiento, Valormantenimiento from mantenimientos";
            PreparedStatement pst = cx.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                registros[0] = rs.getString("Idmantenimiento");
                registros[1] = rs.getString("Placa");
                registros[2] = rs.getString("Fecha");
                registros[3] = rs.getString("Nombremantenimiento");
                registros[4] = rs.getString("Observacionmantenimiento");
                registros[5] = rs.getString("Valormantenimiento");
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

    public void EliminarMantenimiento(String mantenimientos, int Idmantenimiento) throws SQLException {
        boolean rpta = false;
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();

            String sql = "DELETE FROM " + mantenimientos + " WHERE Idmantenimiento =?;";
            PreparedStatement pst = cx.prepareStatement(sql);

            pst = cx.prepareStatement(sql);
            pst.setInt(1, Idmantenimiento);
            rpta = pst.executeUpdate() == 1;
            if (rpta == true) {
                JOptionPane.showMessageDialog(null, "Registro Eliminado");
            } else {
                JOptionPane.showMessageDialog(null, "El Registro no se ha encontrado");
            }
        } catch (Exception ex) {
            System.out.println(ex);

        }
    }

    public boolean ActualizarMantenimiento(int Idmantenimiento, String Placa, String Fecha, String Nombremantenimiento, String Observacionmantenimiento, double Valormantenimiento) {
        boolean rpta = false;
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();

            String sql;
            sql = ("UPDATE `mantenimientos` SET `Placa` = ?, `Fecha` = ?, `Nombremantenimiento` = ?, `Observacionmantenimiento` = ?, `Valormantenimiento` = ? WHERE `mantenimientos`.`Idmantenimiento` = ?");

            PreparedStatement pst = cx.prepareStatement(sql);
            pst.setString(1, Placa);
            pst.setString(2, Fecha);
            pst.setString(3, Nombremantenimiento);
            pst.setString(4, Observacionmantenimiento);
            pst.setDouble(5, Valormantenimiento);
            pst.setInt(6, Idmantenimiento);
            rpta = pst.executeUpdate() == 1;
            if (rpta == true) {
                JOptionPane.showMessageDialog(null, "Registro Actualizado");
            } else {
                JOptionPane.showMessageDialog(null, "Registro NO ENCONTRADO");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);

        }
        return rpta;
    }

}
