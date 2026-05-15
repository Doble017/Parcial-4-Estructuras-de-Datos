package org.example.Structures;

import org.example.Model.Perfil;

import java.util.HashMap;
import java.util.Map;

public class TablaHashUsuarios {

    private Map<Integer, Perfil> tablaUsuarios;

    //Constructor.
    public TablaHashUsuarios() {

        tablaUsuarios = new HashMap<>();
    }

    /**
     * Inserta un perfil en la tabla hash.
     *
     * @param perfil Perfil a insertar
     */
    public void insertarPerfil(Perfil perfil) {

        tablaUsuarios.put(perfil.getUserId(), perfil);
    }

    /**
     * Busca un perfil por ID.
     *
     * @param userId ID del usuario
     * @return Perfil encontrado o null
     */
    public Perfil buscarPerfil(int userId) {

        return tablaUsuarios.get(userId);
    }

    /**
     * Verifica si existe un usuario.
     *
     * @param userId ID del usuario
     * @return true si existe
     */
    public boolean existeUsuario(int userId) {

        return tablaUsuarios.containsKey(userId);
    }

    /**
     * Retorna todos los perfiles.
     */
    public Map<Integer, Perfil> obtenerTodos() {

        return tablaUsuarios;
    }

}
