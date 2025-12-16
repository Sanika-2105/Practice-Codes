package PractceJava;

public class DecToBin {
    public static void main(String[] args) {
        int num = 10;
        int pow = 0, binNum = 0;
        while (num > 0) {
            int rem = num % 2;
            binNum += rem * ((int) Math.pow(10, pow));
            pow++;
            num = num / 2;
        }
        System.out.println("Decimal of " + num + " is: " + binNum);
    }

}
