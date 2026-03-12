/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empresaeventos;

import java.time.LocalTime;

/**
 *
 * @author user
 */
public class Actividades {
    	private LocalTime horaInicio;
	private byte duracion;
	private String responsableAsignado;

    public Actividades(LocalTime horaInicio, byte duracion, String responsableAsignado) {
        this.horaInicio = horaInicio;
        this.duracion = duracion;
        this.responsableAsignado = responsableAsignado;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public byte getDuracion() {
        return duracion;
    }

    public void setDuracion(byte duracion) {
        this.duracion = duracion;
    }

    public String getResponsableAsignado() {
        return responsableAsignado;
    }

    public void setResponsableAsignado(String responsableAsignado) {
        this.responsableAsignado = responsableAsignado;
    }

    
    
}
