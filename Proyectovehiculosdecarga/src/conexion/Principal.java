package conexion;


import java.sql.Connection;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Principal {

    public static void main(String[] args) {
        Login.Frm_login.main(args);

          try{
            Conectar c=new Conectar();
            Connection cx=c.conexion();
            System.out.println("Conectado con la Base de datos");
       }
       catch (Exception ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
