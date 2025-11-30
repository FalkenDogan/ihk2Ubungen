package org.example.day2511;

import java.util.Scanner;

public class ubungNummerTH {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();

        String suffix;
        if (N % 100 >= 11 && N % 100 <= 13) {
            suffix = "th"; // istisna: 11, 12, 13
        } else {
            switch (N % 10) {
                case 1 -> suffix = "st";
                case 2 -> suffix = "nd";
                case 3 -> suffix = "rd";
                default -> suffix = "th";
            }
        }

        System.out.println(N + suffix);
    }
}
