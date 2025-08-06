package clasesprueba;

import conexion.Conectar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class PruebaPersona {

    ResultSet rs;
    private int _idPersona;
    private String _apellidos;
    private String _nombres;
    private double _salario;
    private String _genero;

    public PruebaPersona(String _apellidos, String _nombres, double _salario, String _genero) {
        this._apellidos = _apellidos;
        this._nombres = _nombres;
        this._salario = _salario;
        this._genero = _genero;
    }

    public PruebaPersona() {

    }

    public int getIdPersona() {
        return _idPersona;
    }

    public void setIdPersona(int _idPersona) {
        this._idPersona = _idPersona;
    }

    public String getApellidos() {
        return _apellidos;
    }

    public void setApellidos(String _apellidos) {
        this._apellidos = _apellidos;
    }

    public String getNombres() {
        return _nombres;
    }

    public void setNombres(String _nombres) {
        this._nombres = _nombres;
    }

    public double getSalario() {
        return _salario;
    }

    public void setSalario(double _salario) {
        this._salario = _salario;
    }

    public String getGenero() {
        return _genero;
    }

    public void setGenero(String _genero) {
        this._genero = _genero;
    }

    public void insertarPruebaPersonas(String apellidos, String nombres, double salario, String genero) {
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();
            String sql = ("INSERT INTO `pruebapersonas` (`Apellidos`, `Nombres`, `Salario`, `Genero`) VALUES (?,?,?,?)");
            PreparedStatement pst = cx.prepareStatement(sql);
            pst.setString(1, apellidos);
            pst.setString(2, nombres);
            pst.setDouble(3, salario);
            pst.setString(4, genero);
            JOptionPane.showMessageDialog(null, "El registro ha sido insertado correctamente");
            pst.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);

        }
    }

    public DefaultTableModel mostrarPruebapersonas() {
        String[] nombreColumnas = {"IdPersona", "Apellidos", "Nombres", "Salario", "Genero"};
        String[] registros = new String[5];
        DefaultTableModel modelo = new DefaultTableModel(null, nombreColumnas);

        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();
            String sql = "select IdPersona, Apellidos, Nombres, Salario, Genero from pruebapersonas";
            PreparedStatement pst = cx.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                registros[0] = rs.getString("IdPersona");
                registros[1] = rs.getString("Apellidos");
                registros[2] = rs.getString("Nombres");
                registros[3] = rs.getString("Salario");
                registros[4] = rs.getString("Genero");
                modelo.addRow(registros);
            }

            // _totalRegistros= modelo.getRowCount();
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

    public void eliminarPruebapersonas(String pruebapersonas, int idPersona) {
        boolean rpta = false;
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();

            String sql = "DELETE FROM " + pruebapersonas + " WHERE IdPersona =?;";
            PreparedStatement pst = cx.prepareStatement(sql);

            pst = cx.prepareStatement(sql);
            pst.setInt(1, idPersona);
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

    public boolean actualizarPruebapersonas(int IdPersona, String apellidos, String nombres, double salario, String genero) {
        boolean rpta = false;
        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();

            String sql;
            sql = ("UPDATE `pruebapersonas` SET `Apellidos` = ?, `Nombres` = ?, `Salario` = ?, `Genero` = ? WHERE `pruebapersonas`.`IdPersona` = ?;");

            PreparedStatement pst = cx.prepareStatement(sql);

            pst.setString(1, apellidos);
            pst.setString(2, nombres);
            pst.setDouble(3, salario);
            pst.setString(4, genero);
            pst.setInt(5, IdPersona);
            rpta = pst.executeUpdate() == 1;
            if (rpta == true) {
                JOptionPane.showMessageDialog(null, "Registro Actualizado");
            } else {
                JOptionPane.showMessageDialog(null, "Registro NO ENCONTRADO");
            }
            // pst.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);

        }
        return rpta;
    }

}
