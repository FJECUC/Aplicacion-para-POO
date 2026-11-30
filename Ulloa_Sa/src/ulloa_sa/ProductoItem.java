/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ulloa_sa;

/**
 *
 * @author USER
 */
public class ProductoItem {
    public final String codigo;
    public final String nombre;
    public final String tipo;
    
    public ProductoItem(String codigo, String nombre, String tipo){
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipo = tipo;
    }
    @Override
    public String toString(){
        return this.nombre;
    }
}
