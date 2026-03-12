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


public class Plan {

    private String nombre;
    private float precioMensual;
    private String beneficios;
    private ArrayList<Series> listaSeries;

    public Plan(String nombre, float precioMensual, String beneficios, ArrayList<Series> listaSeries) {
        this.nombre = nombre;
        this.precioMensual = precioMensual;
        this.beneficios = beneficios;
        this.listaSeries = listaSeries;
    }

    public void agregarSerie(Series serie){
        this.listaSeries.add(serie);
    }

    public void eliminarSerie(Series serie){
        this.listaSeries.remove(serie);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getPrecioMensual() {
        return precioMensual;
    }

    public void setPrecioMensual(float precioMensual) {
        this.precioMensual = precioMensual;
    }

    public String getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(String beneficios) {
        this.beneficios = beneficios;
    }

    public ArrayList<Series> getListaSeries() {
        return listaSeries;
    }

    public void setListaSeries(ArrayList<Series> listaSeries) {
        this.listaSeries = listaSeries;
    }
}
