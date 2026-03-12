/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenciaviajes;

/**
 *
 * @author user
 */
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Viaje {

    private String destino;
    private Date fecha;
    private double costo;
    private List<ReservaHotel> listaReservasHotel;
    private List<Actividad> listaActividades;

    public Viaje(String destino, Date fecha, double costo) {
        this.destino = destino;
        this.fecha = fecha;
        this.costo = costo;
        this.listaReservasHotel = new ArrayList<>();
        this.listaActividades = new ArrayList<>();
    }

    // Getters y Setters
    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public List<ReservaHotel> getListaReservasHotel() {
        return listaReservasHotel;
    }

    public void setListaReservasHotel(List<ReservaHotel> listaReservasHotel) {
        this.listaReservasHotel = listaReservasHotel;
    }

    public List<Actividad> getListaActividades() {
        return listaActividades;
    }

    public void setListaActividades(List<Actividad> listaActividades) {
        this.listaActividades = listaActividades;
    }

    // Métodos (Composición)
    public void agregarReserva(ReservaHotel r) {
        listaReservasHotel.add(r);
    }

    public void eliminarReserva(ReservaHotel r) {
        listaReservasHotel.remove(r);
    }

    public void agregarActividad(Actividad a) {
        listaActividades.add(a);
    }

    public void eliminarActividad(Actividad a) {
        listaActividades.remove(a);
    }
}
