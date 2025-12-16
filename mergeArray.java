package PractceJava;

public class mergeArray {
    public static void main(String args[]) {
        int a[] = { 15, 8, 10 };
        int b[] = { 5, 17, 3 };
        // System.out.println(a.length);
        int mergedArr[] = new int[a.length + b.length];
        for (int i = 0; i < a.length; i++) {
            mergedArr[i] = a[i];
        }
        for (int j = 0; j < b.length; j++) {
            mergedArr[a.length + j] = b[j];
        }
        System.out.println("Merged array is: ");
        for (int val : mergedArr) {
            System.out.print(val + " ");
        }
        // Arrays.sort(mergedArr);
        // manual sorting
        for (int k = 0; k < mergedArr.length - 1; k++) {
            for (int l = 0; l < mergedArr.length - 1 - k; l++) {
                if (mergedArr[l] > mergedArr[l + 1]) {
                    int temp = mergedArr[l];
                    mergedArr[l] = mergedArr[l + 1];
                    mergedArr[l + 1] = temp;
                }
            }
        }
        System.out.println("Sorted array is: ");
        for (int val : mergedArr) {
            System.out.print(val + " ");
        }
    }

}
