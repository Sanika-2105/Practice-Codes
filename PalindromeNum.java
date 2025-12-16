package PractceJava;

import java.util.Scanner;

public class PalindromeNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int num = sc.nextInt();
        PalindromeNum obj = new PalindromeNum();
        obj.checkPalindrome(num);
    }

    void checkPalindrome(int num) {
        int myNum = num;
        int rev = 0;
        while (num != 0) {
            int rem = num % 10;
            rev = rev * 10 + rem;
            num = num / 10;
        }
        System.out.println(rev);
        if (rev == myNum) {
            System.out.println("Palindrome");
        } else {
            System.out.println(" not Palindrome");
        }
    }

}
