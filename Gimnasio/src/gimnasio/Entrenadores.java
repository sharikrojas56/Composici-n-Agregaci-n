 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gimnasio;

/**
 *
 * @author user
 */
import java.util.ArrayList;

public class Entrenadores {

    private String nombre;
    private String identificacion;
    private ArrayList<Clientes> listaClientes;

    public Entrenadores(String nombre, String identificacion, ArrayList<Clientes> listaClientes) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.listaClientes = listaClientes;
    }

    public void agregarCliente(Clientes cliente){
        this.listaClientes.add(cliente);
    }

    public void eliminarCliente(Clientes cliente){
        this.listaClientes.remove(cliente);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public ArrayList<Clientes> getListaClientes() {
        return listaClientes;
    }

    public void setListaClientes(ArrayList<Clientes> listaClientes) {
        this.listaClientes = listaClientes;
    }
}
