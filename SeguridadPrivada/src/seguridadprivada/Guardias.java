/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package seguridadprivada;

/**
 *
 * @author user
 */
import java.util.ArrayList;

public class Guardias {

    private String nombre;
    private String identificacion;
    private ArrayList<TurnosDiarios> listaTurnos;

    public Guardias(String nombre, String identificacion, ArrayList<TurnosDiarios> listaTurnos) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.listaTurnos = listaTurnos;
    }

    public void agregarTurno(TurnosDiarios turno){
        this.listaTurnos.add(turno);
    }

    public void eliminarTurno(TurnosDiarios turno){
        this.listaTurnos.remove(turno);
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

    public ArrayList<TurnosDiarios> getListaTurnos() {
        return listaTurnos;
    }

    public void setListaTurnos(ArrayList<TurnosDiarios> listaTurnos) {
        this.listaTurnos = listaTurnos;
    }
}
