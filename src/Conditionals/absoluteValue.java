package Conditionals;
import java.util.Scanner;
public class absoluteValue {
    public static void main(String[] args) {
        // Take integer input N FIND absolute value of that integer
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n>=0) System.out.println(n);
        else System.out.println(-n);
    }
}
