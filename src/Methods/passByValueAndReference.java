package Methods;

public class passByValueAndReference {
    public static void change(int x) {
        x = 10;
    }

    public static void main(String[] args) {
        int x = 6;
        System.out.println(x);//6
        change(x);// here pass by value
        System.out.println(x);//6
    }
}
