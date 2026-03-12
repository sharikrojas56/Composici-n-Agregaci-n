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

public class Curso {

    private String nombre;
    private String codigo;
    private ArrayList<Evaluaciones> listaEvaluaciones;

    public Curso(String nombre, String codigo, ArrayList<Evaluaciones> listaEvaluaciones) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.listaEvaluaciones = listaEvaluaciones;
    }

    public void agregarEvaluacion(Evaluaciones evaluacion){
        this.listaEvaluaciones.add(evaluacion);
    }

    public void eliminarEvaluacion(Evaluaciones evaluacion){
        this.listaEvaluaciones.remove(evaluacion);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public ArrayList<Evaluaciones> getListaEvaluaciones() {
        return listaEvaluaciones;
    }

    public void setListaEvaluaciones(ArrayList<Evaluaciones> listaEvaluaciones) {
        this.listaEvaluaciones = listaEvaluaciones;
    }
}
