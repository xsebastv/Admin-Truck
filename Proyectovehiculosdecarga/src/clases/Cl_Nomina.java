package clases;

import conexion.Conectar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Cl_Nomina {

    ResultSet rs;

    public String getCedulatrabajador() {
        return _cedulatrabajador;
    }

    public void setCedulatrabajador(String _cedulatrabajador) {
        this._cedulatrabajador = _cedulatrabajador;
    }

    public String getFecha() {
        return _fecha;
    }

    public void setFecha(String _fecha) {
        this._fecha = _fecha;
    }

    public String getNombregastotrabajador() {
        return _nombregastotrabajador;
    }

    public void setNombregastotrabajador(String _nombregastotrabajador) {
        this._nombregastotrabajador = _nombregastotrabajador;
    }

    public String getObservaciongastotrabajador() {
        return _observaciongastotrabajador;
    }

    public void setObservaciongastotrabajador(String _observaciongastotrabajador) {
        this._observaciongastotrabajador = _observaciongastotrabajador;
    }

    public double getValormantenimiento() {
        return _valormantenimiento;
    }

    public void setValormantenimiento(double _valormantenimiento) {
        this._valormantenimiento = _valormantenimiento;
    }

    public Cl_Nomina(String _cedulatrabajador, String _fecha, String _nombregastotrabajador, String _observaciongastotrabajador, double _valormantenimiento) {
        this._cedulatrabajador = _cedulatrabajador;
        this._fecha = _fecha;
        this._nombregastotrabajador = _nombregastotrabajador;
        this._observaciongastotrabajador = _observaciongastotrabajador;
        this._valormantenimiento = _valormantenimiento;
    }



    private String _cedulatrabajador;
    private String _fecha;
    private String _nombregastotrabajador;
    private String _observaciongastotrabajador;
    private double _valormantenimiento;

    public Cl_Nomina() {

    }

    public void Añadirnomina(String Cedulatrabajador, String Fecha, String Nombregastotrabajador, String Observaciongastotrabajador, double Valorgastotrabajador) {
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();
            String sql = ("INSERT INTO `nomina` ( `Cedulatrabajador`, `Fecha`, `Nombregastotrabajador`, `Observaciongastotrabajador`, `Valorgastotrabajador`) VALUES (?,?,?,?,?)");
            PreparedStatement pst = cx.prepareStatement(sql);

            pst.setString(1, Cedulatrabajador);
            pst.setString(2, Fecha);
            pst.setString(3, Nombregastotrabajador);
            pst.setString(4, Observaciongastotrabajador);
            pst.setDouble(5, Valorgastotrabajador);
            JOptionPane.showMessageDialog(null, "El registro ha sido insertado correctamente");
            pst.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);

        }
    }

    public DefaultTableModel MostrarNomina() {
        String[] nombreColumnas = {"Id Nomina", "Cedula Trabajador", "Fecha", "Nombre Gasto", "Observacion Gasto", "Valor Gasto"};
        String[] registros = new String[6];
        DefaultTableModel modelo = new DefaultTableModel(null, nombreColumnas);

        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();
            String sql = "select Idnomina , Cedulatrabajador, Fecha , Nombregastotrabajador, Observaciongastotrabajador, Valorgastotrabajador from nomina";
            PreparedStatement pst = cx.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                registros[0] = rs.getString("Idnomina");
                registros[1] = rs.getString("Cedulatrabajador");
                registros[2] = rs.getString("Fecha");
                registros[3] = rs.getString("Nombregastotrabajador");
                registros[4] = rs.getString("Observaciongastotrabajador");
                registros[5] = rs.getString("Valorgastotrabajador");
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

    public void EliminarNomina(String nomina, int Idnomina ) throws SQLException {
        boolean rpta = false;
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();

            String sql = "DELETE FROM " + nomina + " WHERE Idnomina =?;";
            PreparedStatement pst = cx.prepareStatement(sql);

            pst = cx.prepareStatement(sql);
            pst.setInt(1, Idnomina);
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

    public boolean ActualizarNomina(int Idnomina, String Cedulatrabajador, String Fecha, String Nombregastotrabajador, String Observaciongastotrabajador, double Valorgastotrabajador) {
        boolean rpta = false;
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();

            String sql;
            sql = ("UPDATE `nomina` SET `Cedulatrabajador` = ?, `Fecha` = ?, `Nombregastotrabajador` = ?, `Observaciongastotrabajador` = ?, `Valorgastotrabajador` = ? WHERE `nomina`.`Idnomina` = ?");

            PreparedStatement pst = cx.prepareStatement(sql);
            pst.setString(1, Cedulatrabajador);
            pst.setString(2, Fecha);
            pst.setString(3, Nombregastotrabajador);
            pst.setString(4, Observaciongastotrabajador);
            pst.setDouble(5, Valorgastotrabajador);
            pst.setInt(6, Idnomina);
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
