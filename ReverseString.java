
package PractceJava;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "aba";
        String rev_str = " ";
        for (int i = 0; i < str.length(); i++) {
            // char ch = str.charAt(i);
            rev_str = str.charAt(i) + rev_str;
        }
        // System.out.println(rev_str);
        // System.out.println(str);
        if (str.equalsIgnoreCase(rev_str)) {
            System.out.print("palindrome");
        } else {
            System.out.print("not palindrome");
        }

    }

}
