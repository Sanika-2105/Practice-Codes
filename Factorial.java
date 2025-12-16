package PractceJava;

public class Factorial {
    public static void main(String[] args) {
        int num = 5;
        int fact = 1;
        while (num > 0) {
            fact = fact * num;
            num--;
        }
        System.out.println("Factorial of " + num + " is : " + fact);
    }

}
