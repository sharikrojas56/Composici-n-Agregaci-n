/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenciaviajes;

/**
 *
 * @author user
 */
import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String nombre;
    private String identificacion;
    private List<Viaje> listaViajes;

    public Cliente(String nombre, String identificacion) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.listaViajes = new ArrayList<>();
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public List<Viaje> getListaViajes() {
        return listaViajes;
    }

    public void setListaViajes(List<Viaje> listaViajes) {
        this.listaViajes = listaViajes;
    }

    // Métodos
    public void reservarViaje(Viaje v) {
        listaViajes.add(v);
    }

    public void cancelarReserva(Viaje v) {
        listaViajes.remove(v);
    }
}
