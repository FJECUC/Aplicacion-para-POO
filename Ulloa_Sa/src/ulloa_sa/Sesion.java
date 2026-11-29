/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ulloa_sa;

/**
 *
 * @author Fernando
 */
public class Sesion {
    public int idUsuario;
    public String usuario;
    public int idArea;
    public String nombreArea;
    
    public void mostrarDatosSesion(){
        System.out.println("Mostrando datos de sesion:");
        System.out.println("idUsuario: "+this.idUsuario);
        System.out.println("usuario: "+this.usuario);
        System.out.println("idArea: "+this.idArea);
        System.out.println("nombreArea: "+this.nombreArea);
    }
    public void resetearDatos(){
        this.idUsuario = -1;
        this.usuario = "";
        this.idArea = -1;
        this.nombreArea = "";
    }
}
