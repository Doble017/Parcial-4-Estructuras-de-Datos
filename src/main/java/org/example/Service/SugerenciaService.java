package org.example.Service;

import org.example.Model.Perfil;
import org.example.Model.Sugerencia;
import org.example.Structures.MaxHeapSugerencias;
import org.example.Structures.TablaHashUsuarios;

import java.util.HashMap;
import java.util.Map;

public class SugerenciaService {

    private TablaHashUsuarios tablaUsuarios;

    public SugerenciaService(TablaHashUsuarios tablaUsuarios){
        this.tablaUsuarios = tablaUsuarios;
    }

    /**
     * Sugiere amigos al usuario.
     */
    public void sugerirAmigos(int userId){
        sugerirAmigos(userId, null, 0, 0);
    }

    public void sugerirAmigos(int userId, String filtroGenero, int edadMin, int edadMax){

        Perfil usuario = tablaUsuarios.buscarPerfil(userId);

        if(usuario == null) {
            System.out.println("Usuario no encontrado");
            return;
        }

        Map<Integer, Integer> prioridades = new HashMap<>();

        for(Integer amigoId : usuario.obtenerListaAmigos()){
            Perfil amigo = tablaUsuarios.buscarPerfil(amigoId);
            if (amigo == null) {
                continue;
            }

            int prioridad = usuario.obtenerCalidadAmistad(amigoId);

            for(Integer fof: amigo.obtenerListaAmigos()) {
                if(fof == userId || usuario.esAmigo(fof)){
                    continue;
                }

                Perfil sugerido = tablaUsuarios.buscarPerfil(fof);
                if (sugerido == null) {
                    continue;
                }

                if(!cumpleFiltros(sugerido, filtroGenero, edadMin, edadMax)){
                    continue;
                }

                prioridades.merge(fof, prioridad, Math::max);
            }
        }

        MaxHeapSugerencias heap = new MaxHeapSugerencias();
        for(Map.Entry<Integer, Integer> entry : prioridades.entrySet()){
            Perfil sugerido = tablaUsuarios.buscarPerfil(entry.getKey());
            if (sugerido != null) {
                heap.insertar(new Sugerencia(sugerido, entry.getValue()));
            }
        }

        String titulo = filtroGenero == null && edadMin <= 0 && edadMax <= 0
                ? "=== SUGERENCIAS ==="
                : "=== SUGERENCIAS FILTRADAS ===";
        mostrarSugerencias(heap, titulo);
    }

    private boolean cumpleFiltros(Perfil perfil, String genero, int edadMin, int edadMax){

        boolean cumpleGenero = genero == null || genero.isBlank() || perfil.getGenero().equalsIgnoreCase(genero);

        boolean cumpleEdad = (edadMin <= 0 || perfil.getEdad() >= edadMin) && (edadMax <= 0 || perfil.getEdad() <= edadMax);

        return cumpleGenero && cumpleEdad;
    }

    private void mostrarSugerencias(MaxHeapSugerencias heap, String titulo){

        System.out.println("\n" + titulo);

        if (heap.estaVacio()) {
            System.out.println("No se encontraron sugerencias.");
            return;
        }

        while (!heap.estaVacio()) {
            System.out.println(heap.extraerMax());
        }
    }
}

