package org.example.Service;

import org.example.Model.Perfil;
import org.example.Model.Sugerencia;
import org.example.Structures.MaxHeapSugerencias;
import org.example.Structures.TablaHashUsuarios;

import java.util.HashSet;
import java.util.Set;

public class SugerenciaService {

    private TablaHashUsuarios tablaUsuarios;

    public SugerenciaService(TablaHashUsuarios tablaUsuarios){

        this.tablaUsuarios = tablaUsuarios;

    }

    /**
     * Sugiere amigos al usuario
     */

    public void sugerirAmigos(int userId){

        Perfil usuario = tablaUsuarios.buscarPerfil(userId);

        if (usuario == null){
            System.out.printf("Usuario no encontrado");

        }

        MaxHeapSugerencias heap = new MaxHeapSugerencias();

        Set<Integer> procesados = new HashSet<>();

        for(Integer amigoId : usuario.obtenerListaAmigos()){

            Perfil amigo = tablaUsuarios.buscarPerfil(amigoId);

            int prioridad = usuario.obtenerCalidadAmistad(amigoId);

            for (Integer fof : amigo.obtenerListaAmigos()){

                if(fof != userId && !usuario.esAmigo(fof) && !procesados.contains(fof)){

                    Perfil sugerido = tablaUsuarios.buscarPerfil(fof);

                    heap.insertar(new Sugerencia(sugerido, prioridad));

                    procesados.add(fof);
                }
            }

        }

        mostrarSugerencias(heap);

    }

    public void sugerirAmigos(int userId, String filtroGenero, int edadMin, int edadMax){

        Perfil usuario = tablaUsuarios.buscarPerfil(userId);

        if(usuario == null) {
            System.out.println("Usuario no encontrado");
        }
        MaxHeapSugerencias heap = new MaxHeapSugerencias();

        Set<Integer> procesados = new HashSet<>();

        for(Integer amigoId : usuario.obtenerListaAmigos()){

            Perfil amigo = tablaUsuarios.buscarPerfil(amigoId);
            int prioridad = usuario.obtenerCalidadAmistad(amigoId);

            for(Integer fof: amigo.obtenerListaAmigos() ){

                if(fof != userId && !usuario.esAmigo(fof) && !procesados.contains(fof)){

                    Perfil sugerido = tablaUsuarios.buscarPerfil(fof);

                    //Validar filtros

                    if(cumpleFiltros(sugerido, filtroGenero,edadMin,edadMax)){

                        heap.insertar(new Sugerencia(sugerido, prioridad));

                        procesados.add(fof);
                    }
                }
            }

        }

        mostrarSugerencias(heap);

    }

    /**
     * Verifica si un perfil cumple filtros
     */

    private boolean cumpleFiltros(Perfil perfil, String genero, int edadMin, int edadMax){

        boolean cumpleGenero = genero == null || perfil.getGenero().equalsIgnoreCase(genero);

        boolean cumpleEdad = (edadMin <= 0 || perfil.getEdad() >= edadMin) && (edadMax <= 0 || perfil.getEdad() <= edadMax);

        return cumpleGenero && cumpleEdad;
    }

    /**
     * Muestra sugerencias ordenandas
     */

    private void mostrarSugerencias(MaxHeapSugerencias heap){

        System.out.println("\n === SUGERENCIAS ===");

        while (!heap.estaVacio()) {

            System.out.println(heap.extraerMax());
        }
    }
}

