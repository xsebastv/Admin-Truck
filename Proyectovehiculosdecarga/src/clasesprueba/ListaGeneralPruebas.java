package clasesprueba;

import conexion.Conectar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ListaGeneralPruebas {
    ResultSet rs;
    
        public DefaultTableModel mostrarComisionistasPrueba() {
        String[] nombreColumnas = {"IdComisionista", "Apellidos", "Nombres", "Direccion"};
        String[] registros = new String[4];
        DefaultTableModel modelo = new DefaultTableModel(null, nombreColumnas);

        try {
            Conectar c = new Conectar();
            Connection cx = c.conexion();
            String sql = "select IdComisionista , Apellidos , Nombre, Direccion from comisionistasprueba";
            PreparedStatement pst = cx.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                registros[0] = rs.getString("IdComisionista");
                registros[1] = rs.getString("Apellidos");
                registros[2] = rs.getString("Nombre");
                registros[3] = rs.getString("Direccion");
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
