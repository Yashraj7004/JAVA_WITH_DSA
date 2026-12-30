package Basics;

import java.util.Scanner;

public class areaOfCircle4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius-");
        double r = sc.nextDouble();
        System.out.println("Your area of circle is : ");
        double area = (4*3.1416*r*r*r)/3;// 3.14 * r * r
        System.out.println(area);
        // variable can be begin from _, alphabets and $
    }
}
