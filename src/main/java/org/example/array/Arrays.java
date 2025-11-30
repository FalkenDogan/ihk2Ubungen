package org.example.array;

public class Arrays {

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5,3, 6, 7, 5, 8, 9, 5, 10};
        int[] arr2 = {11, 8, 12, 13, 3, 14, 15, 16, 17, 9, 18, 19, 20};

      // berechnetDurchschnitt(arr1);
        //  writeArray(arr1);

        //verbindetArray(arr1,arr2);

        // findGrosserElement(arr1);

        //arrSum(arr1);

      //countEvenNumbers(arr1);

       // reverseArrayWithNewArr(arr1);

        //rewerseArray(arr1);
      //  findElementWithBooleanFlag(arr1, 7);
      //  findElement(arr1, 7);

       // wiederholungZahl(arr1,58);
       // amWiederholsten(arr1);

      //  sortFirstGross(arr2);
        sortFirstKlein(arr2);


       //   bubbleSort(arr2);
    }
    private static void sortFirstGross(int[] arr) {
        for(int i=0; i<arr.length ; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }

        }
        for (int n : arr) {
            System.out.print(n + " ");
        }}
    private static void sortFirstKlein(int[] arr) {
       int count=0;
        for(int i=0; i<arr.length ; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                }  count++;
            }

        }
        for (int n : arr) {
            System.out.print(n + " ");
        }
        System.out.println("\nAnzahl der Vergleiche: " + count);

    }


    public static void bubbleSort(int[] arr) {

        int count = 0;
        int n = arr.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Tausche arr[j] und arr[j + 1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
                count++;
            }

            // Wenn kein Tausch stattgefunden hat, ist das Array bereits sortiert
            if (!swapped) break;
        }
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println("\nAnzahl der Vergleiche: " + count);

    }



    public static void amWiederholsten(int[] arr) {
        int[] counts = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            int counter = 0; // her eleman için sıfırla
            for (int j = 0; j < arr.length; j++) {
                if (i != j && arr[i] == arr[j]) {
                    counter++;
                }
            }
            counts[i] = counter;
        }

        for (int n: counts){
            System.out.print(n+" ");

        }
        System.out.println();

        // Find das element mit der höchsten Wiederholungszahl
        int maxCount = counts[0];
        int maxElement = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (counts[i] > maxCount) {
                maxCount = counts[i];
                maxElement = arr[i];
            }
        }

        System.out.println("Das am wiederholste vorhandene Element: " + maxElement +
                " (Wiederholungszahl: " + (maxCount+1) + ")");
    }


    public static void wiederholungZahl (int[] arr, int element){

        int counter = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==element){
                counter+=1;
            }
        }
        System.out.println("Der Zahl von gefundenes Elements : "+ counter);

    }
    private static void findElement(int[] arr, int element) {

       int i=0;
        for (i = 0; i < arr.length ; i++) {
            if (arr[i] == element) {
                System.out.print("Element ist gefunden");
                return;
            }
        }
            if (i==arr.length){
                System.out.print("Element ist nicht gefunden");
            }

        }






    public static void findElementWithBooleanFlag(int[] arr, int element){
        boolean isFound=false;

        for(int i=0; i<arr.length; i++){
            if(arr[i]==element){
                System.out.print("Element ist gefunden");
                isFound=true;
            }
        }
        if(!isFound){//oder isFound==false
            System.out.print("Element ist nicht gefunden");

        }
    }

    public static void rewerseArray(int[] arr){

        for(int i=arr.length-1; 0<=i; i--){

            System.out.print(arr[i]+" ");
        }
    }


    public static void reverseArrayWithNewArr(int[] arr){
        int[] newArr= new int[arr.length];

        for(int i=arr.length-1; 0<=i ; i--){
            newArr[newArr.length-1-i]=arr[i];
        }

        for(int n: newArr){
            System.out.print(n+" ");
        }
    }



    public static void countEvenNumbers(int[] arr) {
        int zaehler = 0;
        for (int n : arr) {
            if (n % 2 == 0) {
                zaehler += 1;
            }
        }
        System.out.print("Result : " + zaehler);
    }
    public static void arrSum(int[] arr){
        int result =0;
        for(int n: arr){
            result += n;
        }
        System.out.print("Result : "+ result);
    }

    public static void berechnetDurchschnitt(int[] arr){
        int arrLength=arr.length;
        double sum=0;

        for(int n: arr){
            sum += n;
        }

        System.out.print("Result : "+ (sum/arrLength));
    }
    private static void findGrosserElement(int[] arr) {

        int grosser = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > grosser) {
                grosser = arr[i];
            }
            System.out.println("Das grösste Element ist: " + grosser);
        }
    }

    private static void verbindetArray(int[] arr1, int[] arr2) {
        int[] result = new int[arr1.length + arr2.length];
        for (int i = 0; i < arr1.length; i++) {
            result[i] = arr1[i];
        }
        for (int i = 0; i < arr2.length; i++) {
            result[arr1.length + i] = arr2[i];
        }
        writeArray(result);

    }

    private static void writeArray(int[] arr) {

        for (int n : arr) {
            System.out.print(n + ", ");

        }


    }

}
