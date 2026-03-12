/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package publicacioneditorial;

/**
 *
 * @author user
 */
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Libro {

    private String titulo;
    private String ISBN;
    private Date fechaPublicacion;
    private List<Capitulo> listaCapitulos;

    public Libro(String titulo, String ISBN, Date fechaPublicacion) {
        this.titulo = titulo;
        this.ISBN = ISBN;
        this.fechaPublicacion = fechaPublicacion;
        this.listaCapitulos = new ArrayList<>();
    }

    // Getters y Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String iSBN) {
        ISBN = iSBN;
    }

    public Date getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(Date fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public List<Capitulo> getListaCapitulos() {
        return listaCapitulos;
    }

    public void setListaCapitulos(List<Capitulo> listaCapitulos) {
        this.listaCapitulos = listaCapitulos;
    }

    // Métodos (Composición)
    public void agregarCapitulo(Capitulo c) {
        listaCapitulos.add(c);
    }

    public void eliminarCapitulo(Capitulo c) {
        listaCapitulos.remove(c);
    }
}