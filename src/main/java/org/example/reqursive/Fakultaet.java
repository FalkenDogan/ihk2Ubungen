package org.example.reqursive;

public class Fakultaet {

    public static void main(String[] args) {

        int n = 6;
        System.out.println(fakultaet(n));
    }

    public static int fakultaet(int n){

            if(n<=1){
                return 1 ;
            } else{
                return fakultaet(n-1)*n;
            }

    }



}
