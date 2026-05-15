package org.example.Service;

import org.example.Model.Perfil;
import org.example.Structures.TablaHashUsuarios;

public class PerfilService {

    private TablaHashUsuarios tablaUsuarios;

    public PerfilService(TablaHashUsuarios tablaUsuarios) {

        this.tablaUsuarios = tablaUsuarios;
    }

    /**
     * Crea un nuevo perfil.
     */
    public void crearPerfil(int id,
                            String nombre,
                            int edad,
                            String genero) {

        if (tablaUsuarios.existeUsuario(id)) {

            System.out.println("ERROR: El usuario ya existe.");
            return;
        }

        Perfil perfil = new Perfil(id, nombre, edad, genero);

        tablaUsuarios.insertarPerfil(perfil);

        System.out.println("Perfil creado correctamente.");
    }

    /**
     * Busca un perfil y lo imprime.
     */
    public void buscarPerfil(int id) {

        Perfil perfil = tablaUsuarios.buscarPerfil(id);

        if (perfil == null) {

            System.out.println("Usuario no encontrado.");
            return;
        }

        System.out.println(perfil);
    }
}
