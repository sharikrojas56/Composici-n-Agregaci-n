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

public class TurnosDiarios {

    private String horaInicio;
    private String horaFin;
    private ArrayList<Servicio> listaServicio;

    public TurnosDiarios(String horaInicio, String horaFin, ArrayList<Servicio> listaServicio) {
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.listaServicio = listaServicio;
    }

    public void agregarServicio(Servicio servicio){
        this.listaServicio.add(servicio);
    }

    public void eliminarServicio(Servicio servicio){
        this.listaServicio.remove(servicio);
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public ArrayList<Servicio> getListaServicio() {
        return listaServicio;
    }

    public void setListaServicio(ArrayList<Servicio> listaServicio) {
        this.listaServicio = listaServicio;
    }
}
