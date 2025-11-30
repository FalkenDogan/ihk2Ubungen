package org.example.ady2611;

import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class day01 {

    public static void main(String[] args) throws IOException {

        Path filePath = Path.of("src/main/java/org/example/ady2611/list.txt");
        String arr[] = Files.readAllLines(filePath).toArray(new String[0]);

        dayOnePart2(arr);



    }








    private static void dayOnePart2( String[] arr) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("src/main/java/org/example/ady2611/listNew.txt"))) {

            for (String s : arr) {
                String result = findUndChangeFirstAndLastIndex(s);
                writer.write(result);   // Dosyaya yaz
                writer.newLine();       // Her sonuç için yeni satır
            }
        }
        Path filePath = Path.of("src/main/java/org/example/ady2611/listNew.txt");
        String newArr[] = Files.readAllLines(filePath).toArray(new String[0]);
        dayOnePart1( newArr);

    }

    public static String findUndChangeFirstAndLastIndex(String text) {
        String[] words = {"zero","one","two","three","four","five","six","seven","eight","nine"};

        String minWord = null;
        String maxWord = null;

        int minIndex = Integer.MAX_VALUE;
        int maxIndex = Integer.MIN_VALUE;

        for (String w : words) {
            int firstIndex = text.indexOf(w);
            int lastIndex = text.lastIndexOf(w);

            if (firstIndex != -1) {
                if (firstIndex < minIndex) {
                    minIndex = firstIndex;
                    minWord = w;
                }
                if (lastIndex > maxIndex) {
                    maxIndex = lastIndex;
                    maxWord = w;
                }
            }
        }

        // find und veraendert minWord
        if (minWord != null && minIndex != -1) {
            text = text.substring(0, minIndex)
                    + wordToNumber(minWord)
                    + text.substring(minIndex + minWord.length());
        }

        // find und veraendert maxWord
        if (maxWord != null) {
            int maxIndexCheck = text.lastIndexOf(maxWord);
            if (maxIndexCheck != -1) {
                text = text.substring(0, maxIndexCheck)
                        + wordToNumber(maxWord)
                        + text.substring(maxIndexCheck + maxWord.length());
            }
        }

        return text;
    }


    public static String wordToNumber(String word) {
        return switch (word.toLowerCase())  {
            case "zero" -> "0";
            case "one" -> "1";
            case "two" -> "2";
            case "three" -> "3";
            case "four" -> "4";
            case "five" -> "5";
            case "six" -> "6";
            case "seven" -> "7";
            case "eight" -> "8";
            case "nine" -> "9";
            default -> "";
        };


    }


    private static void dayOnePart1( String[] arr) throws IOException {



      //  String arr[] = {"1abc2", "pqr3stu8vwx", "a1b2c3d4e5f", "treb7uchet"};
        String result = "";
        for (String s : arr) {
            //String[] newArray= s.split("");
            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);
                if (Character.isDigit(ch)) {
                    result += ch;
                }

            }
            result += ", ";


        }
        System.out.println("Gefundene Zahlen: " + result);
        System.out.println();

        String[] zahlen= result.split(", ");
        int summe=0;
        for (String zahl: zahlen){
                String fistChar= zahl.substring(0,1);
                String lastChar= zahl.substring(zahl.length()-1);
                String endZahl= fistChar+lastChar;
                int endZahlInt= Integer.parseInt(endZahl);
                System.out.println("EndZahl: "+endZahlInt);
                summe= summe+ endZahlInt;

        }
        System.out.print("Summe: "+summe);
    }


}
