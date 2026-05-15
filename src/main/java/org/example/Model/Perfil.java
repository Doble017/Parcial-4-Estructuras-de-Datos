package org.example.Model;

import org.example.Structures.ArbolAmigos;

import java.util.List;


public class Perfil {

    private int userId;
    private String nombreCompleto;
    private int edad;
    private String genero;


    /**
     * Lista de amistades:
     * friendID -> calidad de amistad
     */
    private ArbolAmigos amigos;


    //Constructor del perfil.
    public Perfil(int userId, String nombreCompleto, int edad, String genero) {

        this.userId = userId;
        this.nombreCompleto = nombreCompleto;
        this.edad = edad;
        this.genero = genero;

        this.amigos = new ArbolAmigos();
    }

    // GETTERS Y SETTERS
    public int getUserId() {
        return userId;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public int getEdad() {
        return edad;
    }

    public String getGenero() {
        return genero;
    }

    public ArbolAmigos getAmigos() {
        return amigos;
    }

    public void agregarAmigo(int friendId, int calidad) {

        amigos.insertar(friendId, calidad);
    }

    public boolean esAmigo(int friendId) {

        return amigos.existeAmigo(friendId);
    }

    public int obtenerCalidadAmistad(int friendId) {

        return amigos.obtenerCalidad(friendId);
    }

    public void mostrarAmigos() {

        amigos.imprimirArbol();
    }

    /**
     *Retorna la lista de IDs de amigos.
     */
    public  List<Integer> obtenerListaAmigos(){

        return amigos.obtenerAmigos();
    }

    /**
     *Incrementa la calidad de amistad
     */

    public void incrementarCalidadAmistad(int friendId, int incremento){

        amigos.actualizarCalidad(friendId, incremento);
    }


    @Override
    public String toString() {

        return "\n=== PERFIL ===" +
                "\nID: " + userId +
                "\nNombre: " + nombreCompleto +
                "\nEdad: " + edad +
                "\nGenero: " + genero +
                "\nCantidad Amigos: " + amigos.cantidadAmigos();
    }
}
