/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package streaming;
import java.util.ArrayList;
/**
 *
 * @author user
 */


public class Usuarios {

    private String nombre;
    private byte identificacion;
    private String correo;
    private byte telefono;
    private ArrayList<Plan> listaPlan;

    public Usuarios(String nombre, byte identificacion, String correo, byte telefono, ArrayList<Plan> listaPlan) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.correo = correo;
        this.telefono = telefono;
        this.listaPlan = listaPlan;
    }

    public void agregarPlan(Plan plan){
        this.listaPlan.add(plan);
    }

    public void eliminarPlan(Plan plan){
        this.listaPlan.remove(plan);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public byte getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(byte identificacion) {
        this.identificacion = identificacion;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public byte getTelefono() {
        return telefono;
    }

    public void setTelefono(byte telefono) {
        this.telefono = telefono;
    }

    public ArrayList<Plan> getListaPlan() {
        return listaPlan;
    }

    public void setListaPlan(ArrayList<Plan> listaPlan) {
        this.listaPlan = listaPlan;
    }
}
