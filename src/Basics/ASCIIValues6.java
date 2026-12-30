package Basics;

public class ASCIIValues6 {
    public static void main(String[] args) {
        // a=97 b= 98 c=99 ....z=122
        // A=65 B=66 C=67 .... Z=90
        // 0=48 1=49 2=50 ....9=57    32 DIFF GAP
        char ch = 'A';
        int x = ch;//implicit typecasting
        System.out.println(x);

        char vh = 'a';
        int y = (int) vh;//explicit typecasting
        System.out.println(y);

        char sh = '3';
        int z = (int) sh;
        System.out.println(z);
        // System.out.println((int)sh);

        /*char sc= 'a';
        System.out.println(sc+0);
        System.out.println(sc+sc);
        System.out.println(sc*sc);
        System.out.println(sc*2);
        */
        // INTEGER TO CHAR
        int x1=65;
        char bc =(char)x1;
        System.out.println(bc);
    }
}
