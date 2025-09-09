package DSA.Stringpart2;

import java.util.Scanner;

public class ReverseWordofSentence {
    public static void reverse(StringBuilder sb ,int i, int j){
        int n = sb.length();
        // i=0;
        // j=n-1;
        while(i<=j){
            char temp = sb.charAt(i);
            sb.setCharAt(i,sb.charAt(j));
            sb.setCharAt(j, temp);
            i++;
            j--;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder str = new StringBuilder(sc.nextLine());
        int n = str.length();
        int i =0;
        int j =0;
        while(j<n){
            if(str.charAt(j)!=' '){
                j++;
            }else{
                reverse(str, i, j-1);
                i=j+1;
                j=i;
            }
        }
        reverse(str, i, j-1);
        System.out.println(str);
    }
}
