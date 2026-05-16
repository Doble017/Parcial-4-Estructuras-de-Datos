package org.example.Service;

import org.example.Model.Perfil;
import org.example.Structures.TablaHashUsuarios;
import org.example.Visualization.ArbolVisualizer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class AmistadService {

    private TablaHashUsuarios tablaUsuarios;
    private Random random;

    public AmistadService(
            TablaHashUsuarios tablaUsuarios) {

        this.tablaUsuarios = tablaUsuarios;
        this.random = new Random();
    }

    /**
     * Genera amistad bidireccional.
     */
    public void generarLazo(
            int idA,
            int idB,
            int calidad) {

        Perfil perfilA =
                tablaUsuarios.buscarPerfil(idA);

        Perfil perfilB =
                tablaUsuarios.buscarPerfil(idB);

        if (perfilA == null || perfilB == null) {

            System.out.println(
                    "ERROR: Usuario no encontrado."
            );

            return;
        }

        if (perfilA.esAmigo(idB)) {

            System.out.println(
                    "Ya existe amistad."
            );

            return;
        }

        perfilA.agregarAmigo(idB, calidad);
        perfilB.agregarAmigo(idA, calidad);
        tablaUsuarios.getUnionFind().union(idA, idB);

        System.out.println(
                "Amistad creada correctamente."
        );
    }

    public void generarLazosMasivosConCalidades(List<Integer> idsUsuarios) {
        int n = idsUsuarios.size();
        if (n < 2) {
            return;
        }

        int maxAmigos = Math.min(3, n - 1);

        for (int i = 0; i < n; i++) {
            int userId = idsUsuarios.get(i);
            Perfil perfil = tablaUsuarios.buscarPerfil(userId);
            if (perfil == null) {
                continue;
            }

            List<Integer> candidatos = new ArrayList<>(idsUsuarios);
            candidatos.remove(i);
            Collections.shuffle(candidatos, random);

            int cantidadAmigos = random.nextInt(maxAmigos) + 1;
            for (int j = 0; j < cantidadAmigos && j < candidatos.size(); j++) {
                generarLazo(userId, candidatos.get(j), random.nextInt(5) + 1);
            }
        }
    }

    public void mostrarComponentesConectados() {
        System.out.println("\n=== COMPONENTES CONECTADOS ===");

        tablaUsuarios.getUnionFind().obtenerComponentes()
                .values()
                .forEach(componente -> {
                    System.out.println("Componente: " + componente);
                });
    }

    public void mostrarArbolesBinariosDeUsuarios() {
        System.out.println("\n=== VISUALIZACIÓN DE ÁRBOLES BINARIOS DE CADA USUARIO ===");
        ArbolVisualizer.visualizarArboles(tablaUsuarios);
    }
}


