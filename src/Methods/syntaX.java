package Methods;

public class syntaX {
    public static void greet() {
        System.out.println("Good morning");

        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

    }

    public static void main(String[] args) {
        System.out.println("Start");
        greet();
        about();
        System.out.println("End");
    }

    public static void about() {
        System.out.println("How are you");
        table();
        System.out.println();
    }

    public static void table() {
        for (int i = 1; i <= 10; i++) {
            System.out.print(2 * i + " ");
        }
    }
}
