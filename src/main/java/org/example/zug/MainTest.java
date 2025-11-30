package org.example.zug;

import java.util.ArrayList;

public class MainTest {

    // Başlangıç vagon listesini oluşturan yardımcı metot
    private static ArrayList<Waggon> createInitialWaggons() {
        ArrayList<Waggon> waggons = new ArrayList<>();
        // Tabloya göre vagonlar (Index 0-6)
        waggons.add(new Waggon("Dortmund", 0, 2)); // W0
        waggons.add(new Waggon("Kassel", 1, 0));    // W1
        waggons.add(new Waggon("Dresden", 1, 0));   // W2
        waggons.add(new Waggon("Dresden", 2, 1));   // W3
        waggons.add(new Waggon("Dresden", 0, 2));   // W4
        waggons.add(new Waggon("Dortmund", 1, 2));  // W5
        waggons.add(new Waggon("Dresden", 1, 0));   // W6
        return waggons;
    }

    public static void main(String[] args) {
        Waggondisposition disposition = new Waggondisposition();

        // Senaryo 1: Dresden'e giden Sınıf 1 treni (max 5 vagon)
        System.out.println("--- SENARYO 1: Dresden (Klasse 1, Max 5) ---");
        ArrayList<Waggon> waggons1 = createInitialWaggons();
        String ziel1 = "Dresden";
        int klasse1 = 1;
        int max1 = 5;

        // Metodu çalıştır
        ArrayList<Waggon> zug1 = disposition.zugreihung(waggons1, ziel1, klasse1, max1);

        System.out.println("Oluşturulan Tren (" + zug1.size() + " Vagon):");
        System.out.println(zug1);
        // Beklenen: W2, W6 (Tam eşleşme), + Doldurma yok (Kurala uyan yok)
        // Not: W3 (Klasse 2) ve W4 (Prio 2, Klasse 0) kurala uymaz

        System.out.println("\nKalan Vagonlar (" + waggons1.size() + " Vagon):");
        System.out.println(waggons1);


        System.out.println("\n--- SENARYO 2: Dortmund (Klasse 0, Max 2) ---");
        // Senaryo 2: Dortmund'a giden Sınıf 0 treni (max 2 vagon)
        ArrayList<Waggon> waggons2 = createInitialWaggons(); // Listeyi sıfırla
        String ziel2 = "Dortmund";
        int klasse2 = 0;
        int max2 = 2;

        // Metodu çalıştır
        ArrayList<Waggon> zug2 = disposition.zugreihung(waggons2, ziel2, klasse2, max2);

        System.out.println("Oluşturulan Tren (" + zug2.size() + " Vagon):");
        System.out.println(zug2);
        // Beklenen: W0 (Klasse 0, Prio 2) -> Tam eşleşme.
        // Doldurma: Yok (max 2), ama olsaydı W5 (Klasse 1) kural dışı kalırdı.

        System.out.println("\nKalan Vagonlar (" + waggons2.size() + " Vagon):");
        System.out.println(waggons2);
    }
}