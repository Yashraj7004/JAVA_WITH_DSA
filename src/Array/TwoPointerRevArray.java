package Array;

public class TwoPointerRevArray {
    public static void main(String[] args) {
        //  2pointer /  2 variable
        int[] arr={6,8,1,2,4,9};
        int n = arr.length-1;
        for (int ele:arr) System.out.print(ele+" ");
        System.out.println();
        int i=0;
        int j=n;
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        for(int ele:arr) System.out.print(ele+" ");
        //for loop keliye n/2
    }
}
