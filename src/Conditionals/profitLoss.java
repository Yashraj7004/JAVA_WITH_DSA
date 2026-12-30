package Conditionals;
import java.util.Scanner;

public class profitLoss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Cost Price : ");
        int cp = sc.nextInt();
        System.out.print("Enter the Selling Price : ");
        int sp = sc.nextInt();
        if (cp > sp) {
            System.out.println("Loss and the loss is " + (cp - sp));
        } else if (sp > cp) {
            System.out.println("Profit and the profit is " + (sp - cp));
        } else System.out.println("No loss or profit");
    }
}
