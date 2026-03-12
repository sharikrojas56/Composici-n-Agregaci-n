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


public class Autor {

    private String nombre;
    private String identificacion;
    private List<Libro> listaLibros;

    public Autor(String nombre, String identificacion) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.listaLibros = new ArrayList<>();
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

    public List<Libro> getListaLibros() {
        return listaLibros;
    }

    public void setListaLibros(List<Libro> listaLibros) {
        this.listaLibros = listaLibros;
    }

    // Métodos
    public void escribirLibro(Libro l) {
        listaLibros.add(l);
    }

    public void eliminarLibro(Libro l) {
        listaLibros.remove(l);
    }
}