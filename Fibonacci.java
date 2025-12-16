package PractceJava;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        int first = 0, second = 1;
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print(first + " ");
            int third = first + second;
            first = second;
            second = third;
        }
    }
}
