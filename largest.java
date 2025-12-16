package PractceJava;

import java.util.Scanner;

public class largest {
    public static void main(String[] args) {
        // program for largest and smallest in array
        // int arr[] = { 1, 2, 4, 7, 7, 5 };
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of Array ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }
        System.out.println("largest elemnet is" + largest);
        System.out.println("Smallest element is " + smallest);

    }
}
