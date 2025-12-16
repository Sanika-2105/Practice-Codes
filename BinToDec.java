package PractceJava;

public class BinToDec {
    // Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        int binNum = 111;
        int num = binNum;
        int pow = 0, decNum = 0;
        while (binNum > 0) {
            int last_digit = binNum % 10;
            decNum = decNum + last_digit * ((int) Math.pow(2, pow));
            pow++;
            binNum = binNum / 10;
        }
        System.out.println("Binary of " + num + " is: " + decNum);
    }

}
