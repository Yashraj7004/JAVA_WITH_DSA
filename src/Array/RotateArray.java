package Array;

public class RotateArray {
    public static void rotateArr(int[]arr,int d){
        int n=arr.length;
        d%=n;
        rev(arr,0,d-1);
        rev(arr,d,n-1);
        rev(arr,0,n-1);
    }
    public static void rev(int[]arr,int i,int j){
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }
    public static void main(String[] args) {
        /*
        0 1 2 3 4 5 6
        | | | | | | |         d=3
        6 8 1 2 4 9 0                     6 8 1 rev   2 4 9 0 rev  and agn rev
        |   |
      d=0  d-1
         */

        int[]arr={2,3,4,5,6,7};
        int d=2;
        rotateArr(arr,d);
        for(int ele:arr) System.out.print(ele+" ");
    }
}
