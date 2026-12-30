package Methods;
//return type is also there
public class Arguments {
    public static int prod(int a, int b){
        int ans = a*b;
        return ans;
    }

    public static void sum(int a, int b) {//parameters
        System.out.println(a + b);
    }

    public static void main(String[] args) {
        sum(5,6);//arguments
        System.out.println(  prod(5,4));

    }
}
