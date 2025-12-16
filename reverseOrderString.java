package PractceJava;

import java.util.Scanner;

public class reverseOrderString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String: ");
        String str = sc.nextLine();
        String revStr = " ";
        String words[] = str.split(" ");
        // for (String s : words) {
        // System.out.println(s);
        // }
        for (int i = words.length - 1; i >= 0; i--) {
            revStr = revStr + words[i] + " ";
        }

        System.out.println("Reversed String: ");
        System.out.println(revStr.trim());

    }

}
