package PractceJava;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class charCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        Map<Character, Integer> countMap = new LinkedHashMap<>();
        for (char ch : str.toCharArray()) {
            countMap.put(ch, countMap.getOrDefault(ch, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : countMap.entrySet()) {
            System.out.print(entry.getKey() + "" + entry.getValue());
            // System.out.print(entry.getKey());
            // if (entry.getValue() > 1) {
            // System.out.print(entry.getValue());
            // }
        }

    }

}
