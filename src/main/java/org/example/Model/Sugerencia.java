package org.example.Model;

public class Sugerencia {

    private Perfil perfil;
    private int prioridad;

    //Constructor

    public Sugerencia(Perfil perfil, int prioridad){
        this.perfil = perfil;
        this.prioridad = prioridad;
    }

    public Perfil getPerfil(){
        return perfil;
    }

    public int getPrioridad(){
        return prioridad;
    }

    @Override
    public String toString(){

        return  perfil.getNombreCompleto() + " | Prioridad: " + prioridad;
    }
}
