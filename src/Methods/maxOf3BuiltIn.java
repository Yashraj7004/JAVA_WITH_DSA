package Methods;

import java.util.Scanner;

public class maxOf3BuiltIn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numbers = ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int ans = Math.max((Math.max(a,b)),c);
        System.out.println(ans);
    }
}
