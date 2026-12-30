package Methods;
import java.util.Scanner;
public class swap2Num {
    public static void swap(int x,int y){
        int temp=x;
        x=y;
        y=temp;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        // int temp=a
        //  a=b
        //  b=temp
       swap(a,b);
        System.out.println(a+" "+b);
    }
}
