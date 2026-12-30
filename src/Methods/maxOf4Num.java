package Methods;
import java.util.Scanner;
public class maxOf4Num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numbers = ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int ans = Math.max(Math.max(a,b),Math.max(c,d));
        System.out.println(ans);
        System.out.println(Math.pow(2,6));
    }
}
