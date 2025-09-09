package DSA.Stringpart2;

import java.util.Scanner;

public class FrequencyArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s =  sc.next();
        int[] freq = new int[26];
        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            int idx = (int)ch -97;
            freq[idx]++;
        } 
    }
}
