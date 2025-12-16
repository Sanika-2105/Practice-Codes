package PractceJava;

import java.util.Scanner;

public class primeNumber {

    public static boolean isPrime(int n) {
        // int count = 0;
        if (n < 2)
            return false;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                return false;

            }
        }
        return true;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Eanter the lower value");
        int lower = sc.nextInt();
        System.out.println("Eanter the upper value");
        int upper = sc.nextInt();
        for (int i = lower; i <= upper; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }

    }
}
