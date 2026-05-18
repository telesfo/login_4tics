/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package login_4tics;

import java.sql.Connection;
/**
 *
 * @author gnoe2
 */
public class pruebaconexion {
    public static void main(String[] args) {

        conexion con = new conexion();
        Connection cn2 = con.conectar();

        if (cn2 != null) {
            System.out.println("CONEXIÓN EXITOSA A LA BASE DE DATOS");
        } else {
            System.out.println("NO SE PUDO CONECTAR");
        }
        
    }
}
    