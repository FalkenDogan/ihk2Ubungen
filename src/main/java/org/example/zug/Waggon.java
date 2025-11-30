package org.example.zug;

class Waggon {
    String zielbahnhof;
    int gefahrgutklasse;
    int prioritaet;

    public Waggon(String zielbahnhof, int gefahrgutklasse, int prioritaet) {
        this.zielbahnhof = zielbahnhof;
        this.gefahrgutklasse = gefahrgutklasse;
        this.prioritaet = prioritaet;
    }

    @Override
    public String toString() {
        return "{" +
                "Ziel: " + zielbahnhof +
                ", Klasse: " + gefahrgutklasse +
                ", Prio: " + prioritaet +
                "}";
    }
}
