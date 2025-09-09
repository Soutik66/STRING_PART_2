package DSA.Stringpart2;

public class UpdateString {
    public static void main(String[] args) {
        String s = "soutik";
        int n = s.length();
        String m = "";
        for(int i=0;i<n;i++){
            if(i==0 || i%2==0){
               m+='a';
            }else{
                m+=s.charAt(i);
            }
        }
        System.out.println(m);

    }
}
