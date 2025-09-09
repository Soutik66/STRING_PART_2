package DSA.Stringpart2;

import java.util.Arrays;

public class StringSort {
    public static void main(String[] args) {
        String s = "soutik";
        char[] ch = s.toCharArray();
        for(char ele:ch){
            System.out.print(ele);
        }
        Arrays.sort(ch);
        System.out.println();
        for(char ele:ch){
            System.out.print(ele);
        }
    }
}
