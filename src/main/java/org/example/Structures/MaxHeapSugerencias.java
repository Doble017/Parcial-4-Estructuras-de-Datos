package org.example.Structures;

import org.example.Model.Sugerencia;

import java.util.ArrayList;
import java.util.List;
import java.util.spi.AbstractResourceBundleProvider;

public class MaxHeapSugerencias {

    private List<Sugerencia> heap;

    //Constructor
    public MaxHeapSugerencias(){

        heap = new ArrayList<>();
    }

    /**
     * Inserta una sugerencia
     */

    public void insertar(Sugerencia sugerencia){

        heap.add(sugerencia);

        heapifyUp(heap.size() - 1);
    }

    /**
     * Retorna si esta vacío.
     */

    public boolean estaVacio() {

        return  heap.isEmpty();
    }

    /**
     * Extrae máxima prioridad
     */

    public Sugerencia extraerMax() {

        if (heap.isEmpty()) {
            return null;
        }

        Sugerencia max = heap.get(0);

        Sugerencia ultimo = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {

            heap.set(0, ultimo);

            heapifDown(0);

        }

        return  max;
    }

    /**
     * Reorganiza hacia arriba.
     */

    private void heapifyUp(int indice) {

        while (indice > 0 ){

            int padre = (indice -1) / 2;

            if(heap.get(indice).getPrioridad() > heap.get(padre).getPrioridad()){

                intercambiar(indice, padre);

                indice = padre;

            }else{
                break;
            }
        }
    }

    /**
     * Reorganiza hacia abajo
     */

    private void heapifDown(int indice){

        int mayor = indice;

        int izquierda = (2* indice) +1;

        int derecha = (2* indice) +2;

        if(izquierda < heap.size() && heap.get(izquierda).getPrioridad() > heap.get(mayor).getPrioridad()){

            mayor = izquierda;
        }

        if (derecha < heap.size() && heap.get(derecha).getPrioridad() > heap.get(mayor).getPrioridad()){

            mayor = derecha;
        }

        if (mayor != indice){

            intercambiar (indice,mayor);

            heapifDown(mayor);
        }
    }

    /**
     * Intercambia posiciones
     */

    private void intercambiar(int i, int j){

        Sugerencia temp = heap.get(i);

        heap.set(i , heap.get(j));

        heap.set(j, temp);

    }

}
