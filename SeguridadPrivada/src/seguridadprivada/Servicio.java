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
import java.util.Date;

public class Servicio {

    private Date fechaInicio;
    private int duracion;
    private String empresaContratante;
    private ArrayList<Guardias> listaGuardias;

    public Servicio(Date fechaInicio, int duracion, String empresaContratante, ArrayList<Guardias> listaGuardias) {
        this.fechaInicio = fechaInicio;
        this.duracion = duracion;
        this.empresaContratante = empresaContratante;
        this.listaGuardias = listaGuardias;
    }

    public void agregarGuardia(Guardias guardia){
        this.listaGuardias.add(guardia);
    }

    public void eliminarGuardia(Guardias guardia){
        this.listaGuardias.remove(guardia);
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getEmpresaContratante() {
        return empresaContratante;
    }

    public void setEmpresaContratante(String empresaContratante) {
        this.empresaContratante = empresaContratante;
    }

    public ArrayList<Guardias> getListaGuardias() {
        return listaGuardias;
    }

    public void setListaGuardias(ArrayList<Guardias> listaGuardias) {
        this.listaGuardias = listaGuardias;
    }
}
