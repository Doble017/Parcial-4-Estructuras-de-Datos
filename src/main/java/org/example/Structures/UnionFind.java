package org.example.Structures;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class UnionFind {

    private Map<Integer, Integer> parent;
    private Map<Integer, Integer> rank;

    public UnionFind() {
        parent = new HashMap<>();
        rank = new HashMap<>();
    }

    public void agregarUsuario(int userId) {
        if (!parent.containsKey(userId)) {
            parent.put(userId, userId);
            rank.put(userId, 0);
        }
    }

    public int find(int userId) {
        if (!parent.containsKey(userId)) {
            return userId;
        }

        int raiz = parent.get(userId);
        if (raiz != userId) {
            raiz = find(raiz);
            parent.put(userId, raiz);
        }

        return raiz;
    }

    public void union(int a, int b) {
        agregarUsuario(a);
        agregarUsuario(b);

        int raizA = find(a);
        int raizB = find(b);

        if (raizA == raizB) {
            return;
        }

        if (rank.get(raizA) < rank.get(raizB)) {
            parent.put(raizA, raizB);
        } else if (rank.get(raizA) > rank.get(raizB)) {
            parent.put(raizB, raizA);
        } else {
            parent.put(raizB, raizA);
            rank.put(raizA, rank.get(raizA) + 1);
        }
    }

    public boolean conectado(int a, int b) {
        return find(a) == find(b);
    }

    public Map<Integer, Set<Integer>> obtenerComponentes() {
        Map<Integer, Set<Integer>> componentes = new HashMap<>();

        for (Integer usuario : parent.keySet()) {
            int raiz = find(usuario);
            componentes.computeIfAbsent(raiz, k -> new HashSet<>()).add(usuario);
        }

        return componentes;
    }
}
