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
public class Clinicas {

   
    private String nombre;
    private String direccion;
    private ArrayList<Odontologo> ListaOdontologo;
    private ArrayList<Pacientes> ListaPacientes;
    

    public Clinicas(String nombre, String direccion, ArrayList<Odontologo> ListaOdontologo, ArrayList<Pacientes> ListaPacientes) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.ListaOdontologo = ListaOdontologo;
        this.ListaPacientes = ListaPacientes;
    }
    
    public void agregarOdontologo(Odontologo odontologo){
        this.ListaOdontologo.add(odontologo);
    }
    
    public void eliminarOdontologo(Odontologo odontologo){
        this.ListaOdontologo.remove(odontologo);
    }
    
    public void agregarPacientes(Pacientes paciente){
        this.ListaPacientes.add(paciente);
    }
    
    public void eliminarPacientes(Pacientes paciente){
        this.ListaPacientes.remove(paciente);
    }
    
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    
    
    
    
}
