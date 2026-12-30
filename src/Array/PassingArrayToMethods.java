package Array;

public class PassingArrayToMethods {
    public static void change(int[] x) {
        x[2] = 99;
    }

    public static void main(String[] args) {
        int[] arr = {12, 45, 65, 78, 25, 35};
        System.out.println(arr[2]);
        change(arr);//reference variable
        //arr can be access by both arr[] and x[]
        // in java variable mein pass value variable ko nhin bhejte but in array variable ko bhejte h reference
        System.out.println(arr[2]);
    }
}
