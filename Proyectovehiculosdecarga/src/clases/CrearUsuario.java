/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package clases;

import conexion.Conectar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class CrearUsuario {

    public int getIdusuario() {
        return _idusuario;
    }

    public void setIdusuario(int _idusuario) {
        this._idusuario = _idusuario;
    }

    public String getNombre() {
        return _nombre;
    }

    public void setNombre(String _nombre) {
        this._nombre = _nombre;
    }

    public String getUsuario() {
        return _usuario;
    }

    public void setUsuario(String _usuario) {
        this._usuario = _usuario;
    }

    public String getContraseña() {
        return _contraseña;
    }

    public void setContraseña(String _contraseña) {
        this._contraseña = _contraseña;
    }

    public CrearUsuario(String _nombre, String _usuario, String _contraseña) {
        this._nombre = _nombre;
        this._usuario = _usuario;
        this._contraseña = _contraseña;
    }

    public CrearUsuario()
    {
        
    }
    private int _idusuario;
    private String _nombre;
    private String _usuario;
    private String _contraseña;
    
       public void Crearusuario(String nombre, String usuario, String contraseña) throws SQLException
    {
         try {             
                Conectar c=new Conectar();
                Connection cx=c.conexion();
                //boolean encontrado = registroEncontrado(numeroDocumento);
                //if (encontrado == true)
                //{   JOptionPane.showMessageDialog(null, "La cedula ya existe: " +numeroDocumento + " El registro No fue guardado");
                //  return ;
                //}
                             
                String sql=("INSERT INTO `login` (`Nombre`,`Usuario`, `Contraseña`) VALUES (?,?,?)");
                PreparedStatement pst=cx.prepareStatement(sql);
                pst.setString(1, nombre);
                pst.setString(2, usuario);
                pst.setString(3, contraseña);
                JOptionPane.showMessageDialog(null, "El registro ha sido insertado correctamente");
                pst.executeUpdate();

            } catch(SQLException e){
                JOptionPane.showMessageDialog(null, e);

              }            
    }
          
            
}
