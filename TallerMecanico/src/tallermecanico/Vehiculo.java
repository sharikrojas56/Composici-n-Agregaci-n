/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallermecanico;

/**
 *
 * @author user
 */
import java.util.ArrayList;

public class Vehiculo {

    private String placa;
    private String color;
    private String marca;
    private ArrayList<OrdenServicio> listaOrden;

    public Vehiculo(String placa, String color, String marca, ArrayList<OrdenServicio> listaOrden) {
        this.placa = placa;
        this.color = color;
        this.marca = marca;
        this.listaOrden = listaOrden;
    }

    public void agregarOrden(OrdenServicio orden){
        this.listaOrden.add(orden);
    }

    public void eliminarOrden(OrdenServicio orden){
        this.listaOrden.remove(orden);
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public ArrayList<OrdenServicio> getListaOrden() {
        return listaOrden;
    }

    public void setListaOrden(ArrayList<OrdenServicio> listaOrden) {
        this.listaOrden = listaOrden;
    }
}