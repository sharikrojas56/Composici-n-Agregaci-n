/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package streaming;

/**
 *
 * @author user
 */
import java.util.ArrayList;

public class Temporada {

    private byte cantidad;
    private ArrayList<Episodios> listaEpisodios;

    public Temporada(byte cantidad, ArrayList<Episodios> listaEpisodios) {
        this.cantidad = cantidad;
        this.listaEpisodios = listaEpisodios;
    }

    public void agregarEpisodio(Episodios episodio){
        this.listaEpisodios.add(episodio);
    }

    public void eliminarEpisodio(Episodios episodio){
        this.listaEpisodios.remove(episodio);
    }

    public byte getCantidad() {
        return cantidad;
    }

    public void setCantidad(byte cantidad) {
        this.cantidad = cantidad;
    }

    public ArrayList<Episodios> getListaEpisodios() {
        return listaEpisodios;
    }

    public void setListaEpisodios(ArrayList<Episodios> listaEpisodios) {
        this.listaEpisodios = listaEpisodios;
    }
}
