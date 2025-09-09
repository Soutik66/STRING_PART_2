package DSA.Stringpart2;

public class Equals {
    public static void main(String[] args) {
        String s ="abcxyz";
        String b =new String(s);
        String c = "abc";
        c = c+"xyz";
        System.out.println(s==b);
        System.out.println(s.equals(b));
        System.out.println(s.equals(c));
    }
}
