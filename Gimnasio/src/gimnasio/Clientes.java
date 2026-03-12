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

public class Clientes {

    private String nombre;
    private String identificacion;
    private ArrayList<PlanesEntrenamientos> listaPlanes;

    public Clientes(String nombre, String identificacion, ArrayList<PlanesEntrenamientos> listaPlanes) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.listaPlanes = listaPlanes;
    }

    public void contratarPlan(PlanesEntrenamientos plan){
        this.listaPlanes.add(plan);
    }

    public void cancelarPlan(PlanesEntrenamientos plan){
        this.listaPlanes.remove(plan);
    }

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

    public ArrayList<PlanesEntrenamientos> getListaPlanes() {
        return listaPlanes;
    }

    public void setListaPlanes(ArrayList<PlanesEntrenamientos> listaPlanes) {
        this.listaPlanes = listaPlanes;
    }
}