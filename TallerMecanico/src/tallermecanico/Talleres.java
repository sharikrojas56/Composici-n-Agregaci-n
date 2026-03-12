/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallermecanico;

import java.util.ArrayList;

/**
 *
 * @author user
 */
public class Talleres {
    private String Nombre;
    private String Direccion;
    private ArrayList<Mecanico> ListaMecanicos;

    public Talleres(String Nombre, String Direccion, ArrayList<Mecanico> ListaMecanicos) {
        this.Nombre = Nombre;
        this.Direccion = Direccion;
        this.ListaMecanicos = ListaMecanicos;
    }
    
    //Agregación
    
    public void AgregarMecanico(Mecanico mecanico){
        this.ListaMecanicos.add(mecanico);
        
    }
    public void EliminarMecanico(Mecanico mecanico){
        this.ListaMecanicos.remove(mecanico);
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getDireccion() {
        return Direccion;
    }

    public void setDireccion(String Direccion) {
        this.Direccion = Direccion;
    }
    
    
    
    
}
