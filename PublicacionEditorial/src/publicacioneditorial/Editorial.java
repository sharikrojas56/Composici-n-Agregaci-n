/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package publicacioneditorial;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author user
 */


public class Editorial {

    private String nombre;
    private List<Libro> listaLibros;

    public Editorial(String nombre) {
        this.nombre = nombre;
        this.listaLibros = new ArrayList<>();
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Libro> getListaLibros() {
        return listaLibros;
    }

    public void setListaLibros(List<Libro> listaLibros) {
        this.listaLibros = listaLibros;
    }

    // Métodos
    public void agregarLibro(Libro l) {
        listaLibros.add(l);
    }

    public void eliminarLibro(Libro l) {
        listaLibros.remove(l);
    }
}
