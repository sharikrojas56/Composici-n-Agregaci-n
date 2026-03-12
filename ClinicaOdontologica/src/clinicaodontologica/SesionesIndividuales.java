/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clinicaodontologica;
import java.time.LocalDate;

/**
 *
 * @author user
 */
public class SesionesIndividuales {

    private LocalDate Fecha;
    private String ProcedimientoRealizado;

    public SesionesIndividuales(LocalDate Fecha, String ProcedimientoRealizado) {
        this.Fecha = Fecha;
        this.ProcedimientoRealizado = ProcedimientoRealizado;
    }
    
    

    public LocalDate getFecha() {
        return Fecha;
    }

    public void setFecha(LocalDate Fecha) {
        this.Fecha = Fecha;
    }

    public String getProcedimientoRealizado() {
        return ProcedimientoRealizado;
    }

    public void setProcedimientoRealizado(String ProcedimientoRealizado) {
        this.ProcedimientoRealizado = ProcedimientoRealizado;
    }
    
    
    
}
