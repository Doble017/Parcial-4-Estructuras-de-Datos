package org.example.Visualization;

import org.example.Model.Perfil;
import org.example.Structures.TablaHashUsuarios;

public class ArbolVisualizer {

    public static void visualizarArbolPerfil(Perfil perfil) {
        System.out.println("\n=== ÁRBOL BINARIO DE AMIGOS DE " + perfil.getNombreCompleto() + " (ID: " + perfil.getUserId() + ") ===");
        if (perfil.obtenerListaAmigos().isEmpty()) {
            System.out.println("Sin amigos directos.");
        } else {
            perfil.mostrarAmigos();
        }
    }

    public static void visualizarArboles(TablaHashUsuarios tablaHashUsuarios) {
        tablaHashUsuarios.obtenerTodos()
                .values()
                .forEach(ArbolVisualizer::visualizarArbolPerfil);
    }
}
