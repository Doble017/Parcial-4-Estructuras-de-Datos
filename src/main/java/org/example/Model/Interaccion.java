package org.example.Model;

public class Interaccion {

    private int userOrigen;
    private int userDestino;

    private TipoInteraccion tipo;

    //Constructor
    public Interaccion(int userOrigen, int userDestino, TipoInteraccion tipo){

        this.userOrigen = userOrigen;
        this.userDestino = userDestino;
        this.tipo = tipo;
    }

    public int getUserOrigen(){
        return userOrigen;
    }

    public int getUserDestino() {
        return userDestino;
    }

    public TipoInteraccion getTipo() {
        return tipo;
    }

    @Override
    public String toString(){

        return userOrigen + " -> " + userDestino + " | " + tipo;
    }
}
