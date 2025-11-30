package org.example.day2511;

public class fibonacci {
    public static void main(String[] args) {
      int n = 10;

        int f0 = 0, f1 = 1;
        System.out.print(f0 + " " + f1 + " ");

        for (int i = 2; i < n; i++) {
            int fn = f0 + f1;
            System.out.print(fn + " ");
            f0 = f1;
            f1 = fn;
        }
    }


}
