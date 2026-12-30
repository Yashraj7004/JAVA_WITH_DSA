package Array;

public class LinearSearch {
    public static void main(String[] args) {
        int[]arr={12,3,45,65,34,53,93};
        int target = 53;
        int idx=0;
        boolean flag=false;
        for (int i =0;i<arr.length;i++){
            if(arr[i]==target) {
                idx=i;
                flag=true;
                break;
            }
        }
        if(flag) System.out.println("Exists at "+idx);
        else System.out.println("Not exists");
    }
}
