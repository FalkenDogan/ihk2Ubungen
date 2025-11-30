package org.example.day1811;

public class firstFrage {

    public static void main(String[] args) {


    }

    public static void firstAufgabe() {
        int[] a = {7, 9, 11, 13, 15, 17};
        int[] b = {8, 10, 12};

        int[] merged = new int[a.length + b.length];

        for (int i = 0; i < a.length; i++) {
            merged[i] = a[i];
        }

        for (int i = 0; i < b.length; i++) {
            merged[a.length + i] = b[i];
        }

        for (int n : merged) {
            System.out.print(n + ", ");
        }

    }

        public static void firstAufgabemitWhile() {
            int[] a = {7, 9, 11, 13, 15, 17};
            int[] b = {8, 10, 12};

            int[] re = new int[a.length + b.length];

            int ca=0;
            int cb=0;
            while (ca !=a.length-1 && cb !=b.length-1) {
                if(a[ca]<b[cb]){
                    re[ca+cb]=a[ca];
                    ca++;
                } else {
                    re[ca+cb]=b[cb];
                    cb++;
                }
            }
      if(ca==a.length-1){
          a=null;
      } else if (cb==b.length-1) {
          b=null;
      }
            for (int n : re) {
                System.out.print(n + ", ");
            }


        }


        public static void charAtExample() {
            String str = "TTFACETTT";
            int result=1;
              char ch = str.charAt(0); // 'W'
            int intCh  = (int) ch; // 87
            for (int i = 2; i < str.length()-2; i++) {
                char currentChar = str.charAt(i);
                int intCurrentChar = (int) currentChar;

                result = result * intCurrentChar;

                //System.out.println("Character at index " + i + ": " + currentChar + " (ASCII: " + intCurrentChar + ")");
                System.out.println( "Multiple Result : " + result);
            }


        }




}
