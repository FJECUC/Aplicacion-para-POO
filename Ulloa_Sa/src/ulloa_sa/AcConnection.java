/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ulloa_sa;
import java.sql.*;

/**
 *
 * @author Fernando Espinoza
 */
public class AcConnection {
    public AcConnection(){
        loadDriver();
    }
    private String url = "jdbc:ucanaccess://C:\\Users\\USER\\Documents\\2026-20\\POO\\Ulloa_SA\\Ulloa_Sa\\Ulloa_SA_DB.accdb";
    private String usr = "";
    private String pswd="";
    private Connection con = null;
    
    private void loadDriver(){
        try{
            Class.forName("net.ucanacess.jdbc.UcanaccessDriver");
        }catch(ClassNotFoundException e){
            System.out.println("Error al crear el puente JDBC-Access");
        }
    }
    public Connection ObtenerConexion(){
        System.out.println("Estableciendo conexion con "+url);
        try{
            con = DriverManager.getConnection(url,usr,pswd);
        }catch(SQLException e){
            System.out.println("No se pudo establecer la conexion");
            return null;
        }
        System.out.println("Conexion establecida con: "+url);
        return con; //Regresa la conexion
    }
    public boolean closeConnection(){
        try{
            con.close();
        }catch(SQLException e){
            System.out.println("No se cerro la conexion");
        }
        System.out.println("Conexion cerrada con exito");
        return true;
    }
}
