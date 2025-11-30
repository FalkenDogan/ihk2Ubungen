package org.example.reqursive;

import java.util.*;

public class Tiefensuche {
    private Map<Integer, List<Integer>> graph = new HashMap<>();
    private Set<Integer> besucht = new HashSet<>();

    public void addKante(int von, int nach) {
        graph.computeIfAbsent(von, k -> new ArrayList<>()).add(nach);
    }

    public void dfs(int knoten) {
        if (besucht.contains(knoten)) return;
        besucht.add(knoten);
        System.out.println("Besucht: " + knoten);

        for (int nachbar : graph.getOrDefault(knoten, new ArrayList<>())) {
            dfs(nachbar); // Rekursiver Aufruf
        }
    }

    public static void main(String[] args) {
        Tiefensuche g = new Tiefensuche();
        g.addKante(1, 2);
        g.addKante(1, 3);
        g.addKante(2, 4);
        g.addKante(3, 5);

        g.dfs(1);
    }
}
