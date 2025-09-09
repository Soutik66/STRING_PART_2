package DSA.Stringpart2;

import java.util.Arrays;
import java.util.Scanner;

public class ValidAnagram {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();
        char[] ch1 = a.toCharArray();
        char[] ch2 = b.toCharArray();
        for(char ele:ch1){
            System.out.print(ele);
        }
        System.out.println();
        for(char ele:ch2){
            System.out.print(ele);
        }
        System.out.println();
        Arrays.sort(ch1);
        System.out.println(ch1);
        Arrays.sort(ch2);
        System.out.println(ch2);
        boolean isanagram = false;
        int i=0;
        int j=0;
        while(i<ch1.length && j<ch2.length){
            if(ch1[i]==ch2[j]){
                i++;
                j++;
                isanagram = true;
            }else{
                isanagram = false;
                break;
            }
        }
        if(isanagram==true){
            System.out.println("strings are anagram");
        }else{
            System.out.println("strings are not anagram.");
        }
        }
}