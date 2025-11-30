package org.example.dozentFach;

class Fach {
    private int EinsatzInUe;
    private String Themenname;

    public Fach(String fach, int ue) {
        this.Themenname = fach;
        this.EinsatzInUe = ue;
    }

    public int getUE() {
        return EinsatzInUe;
    }

    public String getThema() {
        return Themenname;
    }

    public void addToUe(int ue) {
        this.EinsatzInUe += ue;
    }

    @Override
    public String toString() {
        return Themenname + " – " + EinsatzInUe + " UE";
    }
}
