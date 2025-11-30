package org.example.day2511;

public class CharWert {

    public static void main(String args[]) {
        String M1 = "DEF";
        int m1length= M1.length();
        for(int i=0; i<M1.length(); i++){
            int charWert=M1.charAt(i)+m1length;;
            System.out.print((char)charWert);

        }
}}
