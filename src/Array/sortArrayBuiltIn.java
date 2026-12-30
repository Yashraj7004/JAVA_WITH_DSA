package Array;

import java.util.Arrays;

public class sortArrayBuiltIn {
    public static void main(String[] args) {
        int[] arr = {4, 1, 7, 5, -3, 10, 2};
        print(arr);
        Arrays.sort(arr);
        print(arr);
    }

    public static void print(int[] x) {
        for (int i = 0; i < x.length; i++) {
            System.out.print(x[i] + " ");
        }
        System.out.println();
    }
}
