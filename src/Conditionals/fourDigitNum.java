package Conditionals;

import java.util.Scanner;

public class fourDigitNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        if(999<n && n<10000) System.out.println("4 Digit num");
        else System.out.println("not 4 digit number");
    }
}
