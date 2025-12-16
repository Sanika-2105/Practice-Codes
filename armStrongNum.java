package PractceJava;

import java.util.Scanner;

public class armStrongNum {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        int count = 0;
        int org_num = num;
        int rem = 0;
        double sum = 0;
        while (num != 0) {
            num = num / 10;
            count = count + 1;
        }
        System.out.println(count);
        num = org_num;
        while (num != 0) {
            rem = num % 10;
            sum = sum + Math.pow(rem, count);
            // System.out.println(sum);
            num = num / 10;
        }
        System.out.println(sum);
        if (org_num == sum) {
            System.out.println(org_num + " is an Armstrong Number");
        } else {
            System.out.println(org_num + " is not an Armstrong Number");
        }
    }

}
