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

public class Docente {

    private String nombre;
    private String identificacion;
    private String especializacion;
    private ArrayList<Curso> listaCursos;

    public Docente(String nombre, String identificacion, String especializacion, ArrayList<Curso> listaCursos) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.especializacion = especializacion;
        this.listaCursos = listaCursos;
    }

    public void agregarCurso(Curso curso){
        this.listaCursos.add(curso);
    }

    public void eliminarCurso(Curso curso){
        this.listaCursos.remove(curso);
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

    public String getEspecializacion() {
        return especializacion;
    }

    public void setEspecializacion(String especializacion) {
        this.especializacion = especializacion;
    }

    public ArrayList<Curso> getListaCursos() {
        return listaCursos;
    }

    public void setListaCursos(ArrayList<Curso> listaCursos) {
        this.listaCursos = listaCursos;
    }
}
