package PractceJava;

import java.util.Arrays;

public class shiftNum {
    public static void main(String args[]) {
        // int arr[] = { 1, 0, 1, 1, 0, 0, 1, 0 };
        int arr[] = { 2, 5, 7, 3, 4, 8, 6, 1 };
        int left = 0, right = arr.length - 1;
        while (left < right) {
            while (left < right && arr[left] % 2 == 0) {
                left++;
            }
            while (left < right && arr[right] % 2 != 0) {
                right--;
            }
            if (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
            }
        }

        // for (int val : arr) {
        // System.out.print(val + " ");
        // }
        System.out.println(Arrays.toString(arr));
    }

}
