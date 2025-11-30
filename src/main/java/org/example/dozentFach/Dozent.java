package org.example.dozentFach;

class Dozent {
    private String Vorname;
    private String Nachname;
    private Fach fach;

    public Dozent(String vorname, String nachname, Fach fach) {
        this.Vorname = vorname;
        this.Nachname = nachname;
        this.fach = fach;
    }

    public String getVorname() {
        return Vorname;
    }

    public String getNachname() {
        return Nachname;
    }

    public Fach getFach() {
        return fach;
    }
}
