package clases;

import conexion.Conectar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Trabajadores {

    ResultSet rs;

    public int getCedulatrabajador() {
        return _cedulatrabajador;
    }

    public void setCedulatrabajador(int _cedulatrabajador) {
        this._cedulatrabajador = _cedulatrabajador;
    }

    public String getNombre() {
        return _nombre;
    }

    public void setNombre(String _nombre) {
        this._nombre = _nombre;
    }

    public String getApellido() {
        return _apellido;
    }

    public void setApellido(String _apellido) {
        this._apellido = _apellido;
    }

    public String getDireccion() {
        return _direccion;
    }

    public void setDireccion(String _direccion) {
        this._direccion = _direccion;
    }

    public String getTelefono() {
        return _telefono;
    }

    public void setTelefono(String _telefono) {
        this._telefono = _telefono;
    }

    public Trabajadores(String _nombre, String _apellido, String _direccion, String _telefono) {
        this._nombre = _nombre;
        this._apellido = _apellido;
        this._direccion = _direccion;
        this._telefono = _telefono;
    }


    private int _cedulatrabajador;
    private String _nombre;
    private String _apellido;
    private String _direccion;
    private String _telefono;

    public Trabajadores() {

    }

    public void Añadirtrabajadores(int Cedulatrabajador, String nombre, String apellido, String direccion, String telefono) throws SQLException {
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();
            String sql = ("INSERT INTO `trabajadores` (`Cedulatrabajador`,`Nombre`, `Apellido`, `Direccion`, `Telefono`) VALUES (?,?,?,?,?)");
            PreparedStatement pst = cx.prepareStatement(sql);
            pst.setInt(1, Cedulatrabajador);
            pst.setString(2, nombre);
            pst.setString(3, apellido);
            pst.setString(4, direccion);
            pst.setString(5, telefono);
            JOptionPane.showMessageDialog(null, "Trabajador Ingresado Correctamente");
            pst.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error De Registro, Cedula Ya Registrada");
        }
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
                registros[4]= rs.getString("Telefono");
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

    public void eliminarTrabajador(String trabajadores, String Cedulatrabajador) throws SQLException {
        boolean rpta = false;
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();

            String sql = "DELETE FROM " + trabajadores + " WHERE Cedulatrabajador =?;";
            PreparedStatement pst = cx.prepareStatement(sql);

            pst = cx.prepareStatement(sql);
            pst.setString(1, Cedulatrabajador);
            rpta = pst.executeUpdate() == 1;
            if (rpta == true) {
                JOptionPane.showMessageDialog(null, "Trabajador Eliminado");
            } else {
                JOptionPane.showMessageDialog(null, "El Trabajador no se ha encontrado");
            }
        } catch (Exception ex) {
            System.out.println(ex);

        }
    }

    public boolean actualizartrabajadores(int Cedulatrabajador, String Nombre, String Apellido, String Direccion, String Telefono) {
        boolean rpta = false;
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();
            String sql;
            sql = ("UPDATE `trabajadores` SET `Nombre` = ?, `Apellido` = ?, `Direccion` = ?, `Telefono` = ? WHERE `trabajadores`.`Cedulatrabajador` = ?;");

            PreparedStatement pst = cx.prepareStatement(sql);

            pst.setString(1, Nombre);
            pst.setString(2, Apellido);
            pst.setString(3, Direccion);
            pst.setString(4, Telefono);
            pst.setInt(5, Cedulatrabajador );
            rpta = pst.executeUpdate() == 1;
            if (rpta == true) {
                JOptionPane.showMessageDialog(null, "Trabajador Actualizado");
            } else {
                JOptionPane.showMessageDialog(null, "Trabajador No Encontrado");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);

        }
        return rpta;
    }

}
