package org.example.Structures;

import org.example.Model.Perfil;
import org.example.Structures.UnionFind;

import java.util.HashMap;
import java.util.Map;

public class TablaHashUsuarios {

    private Map<Integer, Perfil> tablaUsuarios;
    private UnionFind unionFind;

    //Constructor.
    public TablaHashUsuarios() {

        tablaUsuarios = new HashMap<>();
        unionFind = new UnionFind();
    }

    /**
     * Inserta un perfil en la tabla hash.
     *
     * @param perfil Perfil a insertar
     */
    public void insertarPerfil(Perfil perfil) {

        tablaUsuarios.put(perfil.getUserId(), perfil);
        unionFind.agregarUsuario(perfil.getUserId());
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

    /**
     * Elimina un perfil por ID.
     */
    public Perfil eliminarPerfil(int userId) {

        return tablaUsuarios.remove(userId);
    }

    /**
     * Retorna la estructura Union-Find para componentes.
     */
    public UnionFind getUnionFind() {

        return unionFind;
    }
}
