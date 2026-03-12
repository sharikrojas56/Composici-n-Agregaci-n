/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empresaeventos;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

/**
 *
 * @author user
 */
public class Evento {
    private String Nombre;
    private LocalDate Fecha;
    private String Lugar;
    private ArrayList<ClienteResponsable> ListaClientes;
    private ArrayList<Proveedores>ListaProveedores;
    private ArrayList<Actividades>ListaActividades;

    public Evento(String Nombre, LocalDate Fecha, String Lugar, ArrayList<ClienteResponsable> ListaClientes, ArrayList<Proveedores> ListaProveedores, ArrayList<Actividades> ListaActividades) {
        this.Nombre = Nombre;
        this.Fecha = Fecha;
        this.Lugar = Lugar;
        this.ListaClientes = ListaClientes;
        this.ListaProveedores = ListaProveedores;
        this.ListaActividades = ListaActividades;
    }
    
    //Agregación
    
    public void agregarClientes(ClienteResponsable cliente){
        this.ListaClientes.add(cliente);
    }
    
    public void eliminarClientes(ClienteResponsable cliente){
        this.ListaClientes.remove(cliente);
    }
    
    public void agregarProveedores(Proveedores proveedor){
        this.ListaProveedores.add(proveedor);
    }
    
    public void eliminarProveedores(Proveedores proveedor){
        this.ListaProveedores.remove(proveedor);
    }
    
    //Composición
        
    public void agregarActividad(LocalTime horaInicio, byte duracion, String responsableAsignado){
        Actividades actividad = new Actividades(horaInicio,duracion,responsableAsignado);
        this.ListaActividades.add(actividad);
    }
    
   public void eliminarActividad(LocalTime horaInicio, String responsableAsignado) {
    ListaActividades.removeIf(a -> 
        a.getHoraInicio().equals(horaInicio) &&
        a.getResponsableAsignado().equals(responsableAsignado)
    );
}
    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public LocalDate getFecha() {
        return Fecha;
    }

    public void setFecha(LocalDate Fecha) {
        this.Fecha = Fecha;
    }

    public String getLugar() {
        return Lugar;
    }

    public void setLugar(String Lugar) {
        this.Lugar = Lugar;
    }
    
    
    
}
