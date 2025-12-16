package PractceJava;

import java.util.Scanner;

public class rightRotate {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        int n = arr.length;
        int temp[] = new int[n];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rotations: ");
        int d = sc.nextInt();
        for (int i = 0; i < n; i++) {
            temp[(i + d) % n] = arr[i];
        }
        for (int i = 0; i < n; i++) {
            System.out.print(temp[i] + " ");
        }
    }
}
