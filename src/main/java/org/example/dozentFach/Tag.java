package org.example.dozentFach;

class Tag {
    private int TagImMonat;
    private int Monat;
    private int Jahr;
    private Dozent[] Dozenten;

    public Tag(int tagImMonat, int monat, int jahr, Dozent[] dozenten) {
        this.TagImMonat = tagImMonat;
        this.Monat = monat;
        this.Jahr = jahr;
        this.Dozenten = dozenten;
    }

    public int getTag() {
        return TagImMonat;
    }

    public int getMonat() {
        return Monat;
    }

    public int getJahr() {
        return Jahr;
    }

    public Dozent[] getDozenten() {
        return Dozenten;
    }
    public static Tag[] GetAlleTage(int monat, int Jahr) {
        // Simulierter Beispieldatensatz (Demo-Zwecke)
        Fach f1 = new Fach("Programmierung", 5);
        Fach f2 = new Fach("Datenbanken", 3);
        Fach f3 = new Fach("Netzwerktechnik", 2);

        Dozent d1 = new Dozent("Anna", "Meier", f1);
        Dozent d2 = new Dozent("Max", "Schulz", f2);
        Dozent d3 = new Dozent("Lisa", "Klein", f3);

        // 5 Tage Unterricht mit Beispieldaten
        return new Tag[] {
                new Tag(1, monat, Jahr, new Dozent[]{d1, d2}),
                new Tag(2, monat, Jahr, new Dozent[]{d1, d3}),
                new Tag(3, monat, Jahr, new Dozent[]{d1, d2, d3}),
                new Tag(4, monat, Jahr, new Dozent[]{d2}),
                new Tag(5, monat, Jahr, new Dozent[]{d3})
        };
    }
}