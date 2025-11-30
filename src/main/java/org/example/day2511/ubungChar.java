package org.example.day2511;

import java.util.Scanner;

public class ubungChar {

   /**
     * Auto-generated code below aims at helping you parse
     * the standard input according to the problem statement.
     **/
       public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            String l = in.nextLine();

            char ch = l.charAt(0);

            if (Character.isLowerCase(ch)) {
                for (int i = ch+1; i <= 'z'; i++) {
                    System.out.println((char) i );
                }
            }
            else if (Character.isUpperCase(ch)) {
                for (int i = ch+1; i <= 'Z'; i++) {
                    System.out.println((char) i);
                }
            }
            else {
                System.out.println("Ungültige Angabe");
            }
        }

}
