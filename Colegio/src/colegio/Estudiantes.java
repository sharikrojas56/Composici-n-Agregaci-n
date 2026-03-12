/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package colegio;

/**
 *
 * @author user
 */
import java.util.ArrayList;

public class Estudiantes {

    private String nombre;
    private String identificacion;
    private ArrayList<Curso> listaCurso;

    public Estudiantes(String nombre, String identificacion, ArrayList<Curso> listaCurso) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.listaCurso = listaCurso;
    }

    public void agregarCurso(Curso curso){
        this.listaCurso.add(curso);
    }

    public void eliminarCurso(Curso curso){
        this.listaCurso.remove(curso);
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

    public ArrayList<Curso> getListaCurso() {
        return listaCurso;
    }

    public void setListaCurso(ArrayList<Curso> listaCurso) {
        this.listaCurso = listaCurso;
    }
}
