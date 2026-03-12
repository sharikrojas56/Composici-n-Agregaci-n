/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenciaviajes;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author user
 */

public class Agencia {

    private String nombre;
    private List<Viaje> listaViajes;

    public Agencia(String nombre) {
        this.nombre = nombre;
        this.listaViajes = new ArrayList<>();
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Viaje> getListaViajes() {
        return listaViajes;
    }

    public void setListaViajes(List<Viaje> listaViajes) {
        this.listaViajes = listaViajes;
    }

    // Métodos
    public void agregarViaje(Viaje v) {
        listaViajes.add(v);
    }

    public void eliminarViaje(Viaje v) {
        listaViajes.remove(v);
    }
}