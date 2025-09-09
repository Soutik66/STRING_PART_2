package DSA.Stringpart2;

public class DeleteAndInsert {
    public static void main(String[] args) {
        StringBuilder   s = new StringBuilder("soutik");
        System.out.println(s);
        s.deleteCharAt(3);
        System.out.println(s);
        System.out.println(s.charAt(3));
        s.append("pratihar");
        System.out.println(s);
        s.delete(1, 5);
        System.out.println(s);
        s.insert(1,'o');
        System.out.println(s);
    }
}
