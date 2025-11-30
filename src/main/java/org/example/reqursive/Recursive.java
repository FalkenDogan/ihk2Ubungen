package org.example.reqursive;

public class Recursive {
    public static void main(String[] args) {


        System.out.println(suche(4,1));

    }


    static String suche( int start, int ziel){


        int[][] verbindung = {
                // 0  1  2  3  4 (Hedef Şehirler)
                { 0, 1, 0, 0, 0 }, // 0: Duisburg
                { 1, 0, 1, 0, 1 }, // 1: Oberhausen
                { 1, 1, 0, -1, 0 }, // 2: Mülheim
                { 0, 1, 1, 0, 0 }, // 3: Essen
                { 0, 0, 0, 1, 0 }  // 4: Dortmund
        };

        String result = "";
        for (int i = 0; i < 5; i++) {
            if(verbindung[start][i] == 1){
                if(i == ziel){
                    return   start+" "+ziel;
                } else {
                    return start + " "+ suche(i, ziel);
                }
            }

        }
    return null;
    }
}
