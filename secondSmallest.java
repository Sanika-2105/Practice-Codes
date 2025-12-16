package PractceJava;

public class secondSmallest {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 4, 7, 7, 5 };
        int smallest = Integer.MAX_VALUE;
        int secSmallest = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < smallest) {
                secSmallest = smallest;
                smallest = arr[i];
            } else if (arr[i] < secSmallest && arr[i] != smallest) {
                secSmallest = arr[i];
            }
        }
        System.out.println("Second Smallest is " + secSmallest);

    }

}
