/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package streaming;
import java.util.ArrayList;
/**
 *
 * @author user
 */


public class Series {

    private String nombre;
    private String genero;
    private ArrayList<Temporada> listaTemporada;

    public Series(String nombre, String genero, ArrayList<Temporada> listaTemporada) {
        this.nombre = nombre;
        this.genero = genero;
        this.listaTemporada = listaTemporada;
    }

    public void agregarTemporada(Temporada temporada){
        this.listaTemporada.add(temporada);
    }

    public void eliminarTemporada(Temporada temporada){
        this.listaTemporada.remove(temporada);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public ArrayList<Temporada> getListaTemporada() {
        return listaTemporada;
    }

    public void setListaTemporada(ArrayList<Temporada> listaTemporada) {
        this.listaTemporada = listaTemporada;
    }
}
