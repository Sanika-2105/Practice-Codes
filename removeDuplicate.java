package PractceJava;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class removeDuplicate {
    public static void main(String args[]) {
        int arr[] = { 3, 2, 1, 3, 2, 4 };
        // brute force approach
        System.out.println("duplicate elements are: ");
        // for (int i = 0; i < arr.length - 1; i++) {
        // for (int j = i + 1; j < arr.length; j++) {
        // if (arr[j] == arr[i]) {
        // System.out.print(arr[j] + " ");
        // }
        // }
        // }

        // Set

        // Set<Integer> s = new HashSet<>();
        // for (int num : arr) {
        // boolean b = s.add(num);
        // if (b == false) {
        // System.out.print(num + " ");
        // }
        // }

        // using HashTable
        Map<Integer, Integer> map = new HashMap<>();
        for (int val : arr) {
            Integer count = map.get(val);
            if (count == null) {
                map.put(val, 1);
            } else {
                count++;
                map.put(val, count);
            }
        }
        Set<Map.Entry<Integer, Integer>> es = map.entrySet();
        for (Map.Entry<Integer, Integer> entry : es) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " ");
            }
        }

    }

}
