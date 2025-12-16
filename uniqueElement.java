package PractceJava;

import java.util.Arrays;

public class uniqueElement {
    public static void main(String[] args) {
        int arr[] = { 29, 5, 6, 45, 29, 6, 7 };
        Arrays.sort(arr);
        System.out.println("Sorted array is: ");
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println(" ");
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] != arr[i + 1]) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.print(arr[arr.length - 1]);
        // for (int val : arr) {
        // System.out.print(val);
        // }

    }

}
