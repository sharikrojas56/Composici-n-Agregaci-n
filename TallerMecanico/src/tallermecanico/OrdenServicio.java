/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallermecanico;

import java.time.LocalDate;
import java.util.ArrayList;
/**
 *
 * @author user
 */
public class OrdenServicio {
    private LocalDate Fecha;
    private String DescripcionProblema;
    private String MecanicoAsigando;
    private ArrayList<TrabajoRealizado> ListaTrabajos;
    
    public OrdenServicio(LocalDate Fecha, String DescripcionProblema, String MecanicoAsigando, ArrayList<TrabajoRealizado> ListaTrabajos) {
        this.Fecha = Fecha;
        this.DescripcionProblema = DescripcionProblema;
        this.MecanicoAsigando = MecanicoAsigando;
        this.ListaTrabajos = ListaTrabajos;
    }
    
    
    //Agregacion
    
    public void AgregarTrabajo(TrabajoRealizado trabajo){
        this.ListaTrabajos.add(trabajo);
    }
    
    public void EliminarTrabajo(TrabajoRealizado trabajo){
        this.ListaTrabajos.remove(trabajo);
    }

    public LocalDate getFecha() {
        return Fecha;
    }

    public void setFecha(LocalDate Fecha) {
        this.Fecha = Fecha;
    }

    public String getMecanicoAsigando() {
        return MecanicoAsigando;
    }

    public void setMecanicoAsigando(String MecanicoAsigando) {
        this.MecanicoAsigando = MecanicoAsigando;
    }
    
    
    
   
    
}
