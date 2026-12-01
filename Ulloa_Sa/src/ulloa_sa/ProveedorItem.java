/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ulloa_sa;

/**
 *
 * @author USER
 */
public class ProveedorItem {
    public final int id;
    public final String razonSocial;

    public ProveedorItem(int id, String razonSocial) {
        this.id = id;
        this.razonSocial = razonSocial;
    }

    @Override
    public String toString() {
        return razonSocial;
    }
    
}
