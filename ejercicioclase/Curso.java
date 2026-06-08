package com;

public class Curso {

    private String Nombrecurso;
    private int cantmaxalumnos;
    private int cantinscritos;
     
    public Curso(String Nombrecurso, int cantinscritos){
        this.Nombrecurso=Nombrecurso;
    
    int capacidad = int (Math.random()* (10));
    this.cantmaxalumnos = capacidad;

    if(cantinscritos> capacidad){
        System.out.println("Ell número de estudiantes no puede exceder de "+ capacidad);
        this.cantinscritos=cantmaxalumnos;
        
        }else{
            this.cantinscritos=cantmaxalumnos;
        }
    }

    public String getNombtrecurso(){
        return Nombrecurso;
    }

    public int getcantmaxalumnos(){
        return cantmaxalumnos;
    }
    public int getcantinscritos(){
        return cantinscritos;
    }

    @Override 
    public String toString (){
        return "Curso: " + Nombrecurso + ", Inscritos: "+ cantinscritos + ", Capacidad MÁXIMA: "+ cantmaxalumnos;

    }
}
