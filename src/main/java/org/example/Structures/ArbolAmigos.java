package org.example.Structures;


import java.util.ArrayList;
import java.util.List;

public class ArbolAmigos {

    private NodoAmigo raiz;

    /**
     * Inserta un amigo en el árbol.
     */
    public void insertar(int friendId, int calidad) {

        raiz = insertarRecursivo(
                raiz,
                friendId,
                calidad
        );
    }

    /**
     * Inserción recursiva BST.
     */
    private NodoAmigo insertarRecursivo(
            NodoAmigo actual,
            int friendId,
            int calidad) {

        if (actual == null) {

            return new NodoAmigo(friendId, calidad);
        }

        if (friendId < actual.getFriendId()) {

            actual.setIzquierda(
                    insertarRecursivo(
                            actual.getIzquierda(),
                            friendId,
                            calidad
                    )
            );

        } else if (friendId > actual.getFriendId()) {

            actual.setDerecha(
                    insertarRecursivo(
                            actual.getDerecha(),
                            friendId,
                            calidad
                    )
            );
        }

        return actual;
    }

    /**
     * Verifica si un amigo existe.
     */
    public boolean existeAmigo(int friendId) {

        return buscarNodo(raiz, friendId) != null;
    }

    /**
     * Obtiene calidad de amistad.
     */
    public int obtenerCalidad(int friendId) {

        NodoAmigo nodo =
                buscarNodo(raiz, friendId);

        if (nodo == null) {
            return -1;
        }

        return nodo.getCalidad();
    }

    /**
     * Busca un nodo recursivamente.
     */
    private NodoAmigo buscarNodo(
            NodoAmigo actual,
            int friendId) {

        if (actual == null) {
            return null;
        }

        if (actual.getFriendId() == friendId) {
            return actual;
        }

        if (friendId < actual.getFriendId()) {

            return buscarNodo(
                    actual.getIzquierda(),
                    friendId
            );
        }

        return buscarNodo(
                actual.getDerecha(),
                friendId
        );
    }

    /**
     * Retorna lista de IDs de amigos.
     */
    public List<Integer> obtenerAmigos() {

        List<Integer> amigos =
                new ArrayList<>();

        recorridoInOrder(raiz, amigos);

        return amigos;
    }

    /**
     * Recorrido InOrder.
     */
    private void recorridoInOrder(NodoAmigo actual, List<Integer> lista) {

        if (actual != null) {

            recorridoInOrder(actual.getIzquierda(), lista);

            lista.add(actual.getFriendId());

            recorridoInOrder(actual.getDerecha(), lista);
        }
    }

    /**
     * Retorna la cantidad de amigos
     * almacenados en el árbol.
     */
    public int cantidadAmigos() {

        return contarNodos(raiz);
    }

    /**
     * Cuenta nodos recursivamente.
     */
    private int contarNodos(NodoAmigo actual) {

        if (actual == null) {
            return 0;
        }

        return 1
                + contarNodos(actual.getIzquierda())
                + contarNodos(actual.getDerecha());
    }

    /**
     * Imprime árbol visualmente.
     */
    public void imprimirArbol() {

        imprimirRecursivo(raiz, "", true);
    }

    /**
     * Impresión visual recursiva.
     */
    private void imprimirRecursivo(
            NodoAmigo nodo,
            String prefijo,
            boolean esUltimo) {

        if (nodo != null) {

            System.out.println(
                    prefijo +
                            (esUltimo ? "└── " : "├── ") +
                            "ID: " +
                            nodo.getFriendId() +
                            " (" +
                            nodo.getCalidad() +
                            " estrellas)"
            );

            imprimirRecursivo(
                    nodo.getIzquierda(),
                    prefijo + (esUltimo ? "    " : "│   "),
                    false
            );

            imprimirRecursivo(
                    nodo.getDerecha(),
                    prefijo + (esUltimo ? "    " : "│   "),
                    true
            );
        }
    }

    /**
     * Actualiza calidad de amistad
     */

    public void actualizarCalidad( int friendId, int incremento){

        NodoAmigo nodo = buscarNodo(raiz, friendId);

        if (nodo != null){

            nodo.setCalidad(nodo.getCalidad() + incremento);
        }
    }

}
