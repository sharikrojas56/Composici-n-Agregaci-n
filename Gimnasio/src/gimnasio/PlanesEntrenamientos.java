/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gimnasio;

/**
 *
 * @author user
 */
import java.util.ArrayList;

public class PlanesEntrenamientos {

    private String nombrePlan;
    private int duracion;
    private ArrayList<Rutina> listaRutinas;

    public PlanesEntrenamientos(String nombrePlan, int duracion, ArrayList<Rutina> listaRutinas) {
        this.nombrePlan = nombrePlan;
        this.duracion = duracion;
        this.listaRutinas = listaRutinas;
    }

    public void agregarRutina(Rutina rutina){
        this.listaRutinas.add(rutina);
    }

    public void eliminarRutina(Rutina rutina){
        this.listaRutinas.remove(rutina);
    }

    public String getNombrePlan() {
        return nombrePlan;
    }

    public void setNombrePlan(String nombrePlan) {
        this.nombrePlan = nombrePlan;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public ArrayList<Rutina> getListaRutinas() {
        return listaRutinas;
    }

    public void setListaRutinas(ArrayList<Rutina> listaRutinas) {
        this.listaRutinas = listaRutinas;
    }
}