/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gimnasio;

/**
 *
 * @author user
 */
import java.util.ArrayList;

public class Rutina {

    private String nombreRutina;
    private ArrayList<Ejercicio> listaEjercicios;

    public Rutina(String nombreRutina, ArrayList<Ejercicio> listaEjercicios) {
        this.nombreRutina = nombreRutina;
        this.listaEjercicios = listaEjercicios;
    }

    public void agregarEjercicio(Ejercicio ejercicio){
        this.listaEjercicios.add(ejercicio);
    }

    public void eliminarEjercicio(Ejercicio ejercicio){
        this.listaEjercicios.remove(ejercicio);
    }

    public String getNombreRutina() {
        return nombreRutina;
    }

    public void setNombreRutina(String nombreRutina) {
        this.nombreRutina = nombreRutina;
    }

    public ArrayList<Ejercicio> getListaEjercicios() {
        return listaEjercicios;
    }

    public void setListaEjercicios(ArrayList<Ejercicio> listaEjercicios) {
        this.listaEjercicios = listaEjercicios;
    }
}