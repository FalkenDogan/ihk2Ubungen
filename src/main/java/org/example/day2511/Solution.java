package org.example.day2511;

class Solution {

    public static void main(String[] args) {
        String input = "07:45:00AM";

        String amPm = input.substring(8, 10);  // AM veya PM
        int hour = Integer.parseInt(input.substring(0, 2));
        String rest = input.substring(2, 8);   // ":45:00"

        if (amPm.equals("AM")) {
            // 12AM -> 00
            if (hour == 12) {
                hour = 0;
            }
        } else { // PM
            // 12PM -> 12 (değişmez)
            if (hour != 12) {
                hour += 12;
            }
        }

        // Saati iki haneli formatla yazdır
      //  String result = String.format("%02d%s", hour, rest);
        String hourStr = "";
        if (hour < 10) {
            hourStr = "0" + hour;
        } else {
            hourStr = "" + hour;
        }

        String result = hourStr + rest;

        System.out.println(result);
    }
}
