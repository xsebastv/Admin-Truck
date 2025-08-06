package conexion;

import java.sql.*;
import javax.swing.*;


public class Conectar {
Connection conect = null;
   public Connection conexion()
    {
      try {
            
           Class.forName("com.mysql.jdbc.Driver");
           conect = DriverManager.getConnection("jdbc:mysql://localhost/bdvehiculosdecarga","root","");
           System.out.println("Conectado");

        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null,"Error "+e);
        }
        return conect;
     
}}
