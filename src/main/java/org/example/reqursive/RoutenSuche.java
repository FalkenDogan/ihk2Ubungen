package org.example.reqursive;

public class RoutenSuche {

    static int[][] verbindung = {
            //  0  1  2  3  4
            { 0, 1, 1, 0, 0 }, // 0: Duisburg
            { 1, 0, 1, 1, 1 }, // 1: Oberhausen
            { 1, 1, 0, 1, 0 }, // 2: Mülheim
            { 0, 1, -1, 0, 1 }, // 3: Essen
            { 0, 1, 0, 1, 0 }  // 4: Dortmund
    };

    static String[] stadt = {"Duisburg", "Oberhausen", "Mülheim", "Essen", "Dortmund"};

    public static void main(String[] args) {
        int start = 3;
        int ziel = 4;

        System.out.println("Suche Route von " + stadt[start] + " nach " + stadt[ziel] + " ...\n");

        String route = suche(start, ziel, new boolean[5], 0);

        if (route != null) {
            System.out.println("\n✅ Gefundene Route: " + route);
        } else {
            System.out.println("\n❌ Keine Route gefunden.");
        }
    }

    static String suche(int start, int ziel, boolean[] visited, int depth) {
        // girinti oluştur (recursive derinliğe göre)
        String indent = "  ".repeat(depth);
        System.out.println(indent + "➡️ Betrete Stadt: " + stadt[start]);

        // eğer zaten ziyaret edildiyse durdur
        if (visited[start]) {
            System.out.println(indent + "⚠️  " + stadt[start] + " wurde schon besucht. Abbruch.");
            return null;
        }

        visited[start] = true; // bu şehri ziyaret ettik

        // her bağlantıyı kontrol et
        for (int i = 0; i < verbindung[start].length; i++) {
            if (verbindung[start][i] == 1 && !visited[i]) {
                System.out.println(indent + "🔍 Prüfe Verbindung: " + stadt[start] + " -> " + stadt[i]);

                if (i == ziel) {
                    System.out.println(indent + "🎯 Ziel gefunden: " + stadt[i]);
                    return stadt[start] + " -> " + stadt[i];
                }

                // recursive çağrı
                String path = suche(i, ziel, visited, depth + 1);
                if (path != null) {
                    return stadt[start] + " -> " + path;
                } else {
                    System.out.println(indent + "↩️  Kein Weg von " + stadt[i] + " aus gefunden, zurück.");
                }
            }
        }

        System.out.println(indent + "🚫 Keine weiteren Verbindungen von " + stadt[start]);
        return null;
    }
}
