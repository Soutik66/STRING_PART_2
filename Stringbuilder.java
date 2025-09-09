package DSA.Stringpart2;

import java.util.Scanner;

public class Stringbuilder {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = new String("abc");
        StringBuilder sb = new StringBuilder("xyz");
        System.out.println(sb);
        // input of String builder...
        StringBuilder str = new StringBuilder(sc.nextLine());
        System.out.println(str);
        str.setCharAt(2,'g' );
         System.out.println(str);
    }
}
