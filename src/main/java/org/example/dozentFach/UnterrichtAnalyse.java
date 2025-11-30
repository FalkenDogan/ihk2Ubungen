package org.example.dozentFach;

import java.util.ArrayList;
import java.util.List;

public class UnterrichtAnalyse {
    public static void main(String[] args) {
        UnterrichtProMonat(3, 2025); // März 2025
    }

    public static void UnterrichtProMonat(int monat, int jahr) {
        Tag[] tageListe = Tag.GetAlleTage(monat, jahr); // çağrı güncel imzaya uygun
        List<Fach> faecherListe = new ArrayList<>();

        // Alle Tage durchlaufen
        for (Tag tag : tageListe) {
            for (Dozent dozent : tag.getDozenten()) {
                Fach fach = dozent.getFach();
                boolean gefunden = false;

                // prüfen, ob Fach schon vorhanden ist
                for (Fach f : faecherListe) {
                    if (f.getThema().equals(fach.getThema())) {
                        f.addToUe(fach.getUE());
                        gefunden = true;
                        break;
                    }
                }

                // neues Fach hinzufügen
                if (!gefunden) {
                    faecherListe.add(new Fach(fach.getThema(), fach.getUE()));
                }
            }
        }

        // sortieren nach UE (absteigend)
        faecherListe.sort((f1, f2) -> Integer.compare(f2.getUE(), f1.getUE()));

        // Ausgabe
        SchreibeMonat(monat, jahr);
        SchreibeAlleFaecher(faecherListe);
    }

    public static void SchreibeMonat(int monat, int jahr) {
        String[] monate = {"Januar", "Februar", "März", "April", "Mai", "Juni",
                "Juli", "August", "September", "Oktober", "November", "Dezember"};
        System.out.println("\n--- Unterrichtsauswertung für " + monate[monat - 1] + " " + jahr + " ---");
    }

    public static void SchreibeAlleFaecher(List<Fach> faecher) {
        for (Fach f : faecher) {
            System.out.println(f);
        }
    }
}
