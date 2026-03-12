/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clinicaodontologica;

/**
 *
 * @author user
 */
public class Odontologo {

    private String nombre;
    private String especialidad;
    private byte tarjetaProfesional;

    public Odontologo(String nombre, String especialidad, byte tarjetaProfesional) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.tarjetaProfesional = tarjetaProfesional;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public byte getTarjetaProfesional() {
        return tarjetaProfesional;
    }

    public void setTarjetaProfesional(byte tarjetaProfesional) {
        this.tarjetaProfesional = tarjetaProfesional;
    }
    
    
    public static void main(String[] args) {
       
    }
    
}
