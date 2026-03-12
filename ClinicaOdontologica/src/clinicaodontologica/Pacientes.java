/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clinicaodontologica;

import java.util.ArrayList;

/**
 *
 * @author user
 */
public class Pacientes {

    private String nombre;
    private byte documento;
    private byte telefono;
    private ArrayList<Tratamientos>listaTratamientos;

    public Pacientes(String nombre, byte documento, byte telefono, ArrayList listaTratamientos) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.listaTratamientos = listaTratamientos;
    }
    
    public void agregarTratamiento(Tratamientos tratamiento){
        this.listaTratamientos.add(tratamiento);
    }
    
    public void eliminarTratamiento(Tratamientos tratamiento){
        this.listaTratamientos.remove(tratamiento);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public byte getDocumento() {
        return documento;
    }

    public void setDocumento(byte documento) {
        this.documento = documento;
    }

    public byte getTelefono() {
        return telefono;
    }

    public void setTelefono(byte telefono) {
        this.telefono = telefono;
    }
    
    
    
}
