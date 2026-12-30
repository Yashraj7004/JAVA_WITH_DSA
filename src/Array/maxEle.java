package Array;

public class maxEle {
    public static void main(String[] args) {
        int [] arr={2,4,12,1,8,19,5,11};
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
          //  if(arr[i]>max) max=arr[i];
            if(arr[i]<min)min=arr[i];
        }
        //System.out.println(max);
        System.out.println(min);
    }
}
