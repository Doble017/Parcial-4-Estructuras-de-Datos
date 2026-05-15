package org.example.Structures;

public class NodoAmigo {

    private int friendId;
    private int calidad;

    private NodoAmigo izquierda;
    private NodoAmigo derecha;

    /**
     * Constructor del nodo.
     *
     * @param friendId ID del amigo
     * @param calidad Calidad de amistad
     */
    public NodoAmigo(int friendId, int calidad) {

        this.friendId = friendId;
        this.calidad = calidad;
    }

    // GETTERS Y SETTERS

    public int getFriendId() {
        return friendId;
    }

    public int getCalidad() {
        return calidad;
    }

    public void setCalidad(int calidad) {
        this.calidad = calidad;
    }

    public NodoAmigo getIzquierda() {
        return izquierda;
    }

    public void setIzquierda(NodoAmigo izquierda) {
        this.izquierda = izquierda;
    }

    public NodoAmigo getDerecha() {
        return derecha;
    }

    public void setDerecha(NodoAmigo derecha) {
        this.derecha = derecha;
    }
}
