/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallermecanico;

/**
 *
 * @author user
 */
public class Mecanico {
    private String Nombre;
    private byte Identificacion;

    public Mecanico(String Nombre, byte Identificacion) {
        this.Nombre = Nombre;
        this.Identificacion = Identificacion;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public byte getIdentificacion() {
        return Identificacion;
    }

    public void setIdentificacion(byte Identificacion) {
        this.Identificacion = Identificacion;
    }
    
    
   
}
