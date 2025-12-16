package PractceJava;

public class secondLargestElement {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 4, 7, 7, 5 };
        int largest = Integer.MIN_VALUE;
        int secLargest = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                secLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secLargest && arr[i] != largest) {
                secLargest = arr[i];
            }
        }
        System.out.println("Second largest element is " + secLargest);
    }

}
