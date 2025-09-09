package DSA.Stringpart2;

import java.util.Scanner;

public class StringBuilderReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder str = new StringBuilder(sc.nextLine());
        // System.out.println(str.reverse());
        int n = str.length();
        int i=0;
        int j=n-1;
        
        while(i<j){
            char ch1 = str.charAt(i);
            char ch2 = str.charAt(j);
            // char temp = ch1;
            // ch1=ch2;
            // ch2=temp;
            str.setCharAt(i, ch2);
            str.setCharAt(j, ch1);
            i++;
            j--;
        }
        System.out.println(str);
    }
}
