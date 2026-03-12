/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clinicaodontologica;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author user
 */
public class Tratamientos {
   private LocalDate fechaInicio;
   private String Diagnostico;
   private float precioEstimado;
   private ArrayList<SesionesIndividuales> ListaSesiones; 

    public Tratamientos(LocalDate fechaInicio, String Diagnostico, float precioEstimado, ArrayList ListaSesiones) {
        this.fechaInicio = fechaInicio;
        this.Diagnostico = Diagnostico;
        this.precioEstimado = precioEstimado;
        this.ListaSesiones = ListaSesiones;
    }
    
    //COMPOSICION
    public void agregarSesion(LocalDate Fecha,String ProcedimientoRealizado){
        SesionesIndividuales sesion = new SesionesIndividuales(Fecha,ProcedimientoRealizado);
        this.ListaSesiones.add(sesion);
    }
    
    public void eliminarSesion(LocalDate fecha, String procedimiento) {
    ListaSesiones.removeIf(s -> 
        s.getFecha().equals(fecha) &&
        s.getProcedimientoRealizado().equals(procedimiento)
    );
}
    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getDiagnostico() {
        return Diagnostico;
    }

    public void setDiagnostico(String Diagnostico) {
        this.Diagnostico = Diagnostico;
    }

    public float getPrecioEstimado() {
        return precioEstimado;
    }

    public void setPrecioEstimado(float precioEstimado) {
        this.precioEstimado = precioEstimado;
    }
   
   
    
}
