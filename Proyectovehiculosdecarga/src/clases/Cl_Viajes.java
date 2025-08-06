package clases;

import conexion.Conectar;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Cl_Viajes {

    ResultSet rs;

    public int getIdviaje() {
        return _idviaje;
    }

    public void setIdviaje(int _idviaje) {
        this._idviaje = _idviaje;
    }

    public String getPlaca() {
        return _placa;
    }

    public void setPlaca(String _placa) {
        this._placa = _placa;
    }

    public String getCedulatrabajador() {
        return _cedulatrabajador;
    }

    public void setCedulatrabajador(String _cedulatrabajador) {
        this._cedulatrabajador = _cedulatrabajador;
    }

    public String getId_departamento() {
        return _id_departamento;
    }

    public void setId_departamento(String _id_departamento) {
        this._id_departamento = _id_departamento;
    }

    public String getId_municipio() {
        return _id_municipio;
    }

    public void setId_municipio(String _id_municipio) {
        this._id_municipio = _id_municipio;
    }

    public String getFecha() {
        return _fecha;
    }

    public void setFecha(String _fecha) {
        this._fecha = _fecha;
    }

    public String getNummanifiesto() {
        return _nummanifiesto;
    }

    public void setNummanifiesto(String _nummanifiesto) {
        this._nummanifiesto = _nummanifiesto;
    }

    public double getValorflete() {
        return _valorflete;
    }

    public void setValorflete(double _valorflete) {
        this._valorflete = _valorflete;
    }

    public Cl_Viajes(String _placa, String _cedulatrabajador, String _id_departamento, String _id_municipio, String _fecha, String _nummanifiesto, double _valorflete) {
        this._placa = _placa;
        this._cedulatrabajador = _cedulatrabajador;
        this._id_departamento = _id_departamento;
        this._id_municipio = _id_municipio;
        this._fecha = _fecha;
        this._nummanifiesto = _nummanifiesto;
        this._valorflete = _valorflete;
    }
    private int _idviaje;
    private String _placa;
    private String _cedulatrabajador;
    private String _id_departamento;
    private String _id_municipio;
    private String _fecha;
    private String _nummanifiesto;
    private double _valorflete;

    public Cl_Viajes() {

    }

    public void Añadirviaje(String Placa, String Cedulatrabajador, String Departamento, String Municipio, String Fecha, String Nummanifiesto, double Valorflete) {
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();
            String sql = ("INSERT INTO `viajes` (`Placa`, `Cedulatrabajador`, `Departamento`, `Municipio`, `Fecha`, `Nummanifiesto`, `Valorflete`) VALUES (?,?,?,?,?,?,?)");
            PreparedStatement pst = cx.prepareStatement(sql);

            pst.setString(1, Placa);
            pst.setString(2, Cedulatrabajador);
            pst.setString(3, Departamento);
            pst.setString(4, Municipio);
            pst.setString(5, Fecha);
            pst.setString(6, Nummanifiesto);
            pst.setDouble(7, Valorflete);
            JOptionPane.showMessageDialog(null, "Viaje Registrado correctamente");
            pst.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);

        }
    }

    public DefaultTableModel MostrarViajes() {
        String[] nombreColumnas = {"Idviaje", "Placa ", "Cedula Trabajador", "Departamento", "Municipio ", "Fecha", "Numero manifiesto", "Valor flete"};
        String[] registros = new String[8];
        DefaultTableModel modelo = new DefaultTableModel(null, nombreColumnas);

        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();
            String sql = "select Idviaje , Placa, Cedulatrabajador , Departamento, Municipio, Fecha, Nummanifiesto,Valorflete from viajes";
            PreparedStatement pst = cx.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                registros[0] = rs.getString("Idviaje");
                registros[1] = rs.getString("Placa");
                registros[2] = rs.getString("Cedulatrabajador");
                registros[3] = rs.getString("Departamento");
                registros[4] = rs.getString("Municipio");
                registros[5] = rs.getString("Fecha");
                registros[6] = rs.getString("Nummanifiesto");
                registros[7] = rs.getString("Valorflete");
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

    public void EliminarViaje(String viajes, int Idviaje) throws SQLException {
        boolean rpta = false;
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();

            String sql = "DELETE FROM " + viajes + " WHERE Idviaje =?;";
            PreparedStatement pst = cx.prepareStatement(sql);

            pst = cx.prepareStatement(sql);
            pst.setInt(1, Idviaje);
            rpta = pst.executeUpdate() == 1;
            if (rpta == true) {
                JOptionPane.showMessageDialog(null, "Viaje Eliminado");
            } else {
                JOptionPane.showMessageDialog(null, "El Viaje no se ha encontrado");
            }
        } catch (HeadlessException | SQLException ex) {
            System.out.println(ex);

        }
    }

    public boolean ActualizarViajes(int Idviaje, String Placa, String Cedulatrabajador, String Departamento, String Municipio, String Fecha, String Nummanifiesto, double Valorflete) {
        boolean rpta = false;
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();

            String sql;
            sql = ("UPDATE `viajes` SET `Placa` = ?, `Cedulatrabajador` = ?, `Departamento` = ?, `Municipio` = ?, `Fecha` = ?,`Nummanifiesto` = ?,`Valorflete` = ? WHERE `viajes`.`Idviaje` = ?");

            PreparedStatement pst = cx.prepareStatement(sql);
            pst.setString(1, Placa);
            pst.setString(2, Cedulatrabajador);
            pst.setString(3, Departamento);
            pst.setString(4, Municipio);
            pst.setString(5, Fecha);
            pst.setString(6, Nummanifiesto);
            pst.setDouble(7, Valorflete);
            pst.setInt(8, Idviaje);
            rpta = pst.executeUpdate() == 1;
            if (rpta == true) {
                JOptionPane.showMessageDialog(null, "El Viaje Actualizado");
            } else {
                JOptionPane.showMessageDialog(null, "Registro NO ENCONTRADO");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);

        }
        return rpta;
    }

}
