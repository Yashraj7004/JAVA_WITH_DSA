package Array;
import java.util.Arrays;
public class ShallowCopyDeepCopy {
    public static void main(String[] args) {
        int [] arr = {10,20,30,40};
        int [] x= arr; // x is shallow copy of arr ...means x is arr       chng is possible
        //shallow copy means dusre variables ke naam se original arr ko acess krna changes krskte hai
        /*x[0]=100;
        System.out.println(arr[0]); */

//deep copy means
        int [] deep = Arrays.copyOf(arr,arr.length);//deep copy    chng nhi hoga
        deep[0]=100;
        System.out.println(deep[0]);
        System.out.println(arr[0]);
    }
}
