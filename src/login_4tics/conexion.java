/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package login_4tics;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author gnoe2
 */
public class conexion {
     Connection cn;
    
    public Connection conectar(){
        try {
        
   Class.forName("com.mysql.cj.jdbc.Driver");
    cn= (Connection)DriverManager.getConnection("jdbc:mysql://localhost/logintics4","root","");
    System.out.print("conectado");
    } catch (Exception e) {

          System.out.println("error de conexion en la bd" + e );
    }
    return cn;
}
 }


