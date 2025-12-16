package PractceJava;

import java.util.Scanner;

public class CountSpecificChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        String str = "sanika";
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (ch == str.toCharArray()[i]) {
                count++;
            }
        }
        System.out.println(count);
    }

}
