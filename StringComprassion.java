package DSA.Stringpart2;

public class StringComprassion {
    public static void main(String[] args) {
        String s = "bbbsssdddggthhhrruueetthhkkwwghjttrrjjl";
        char[] arr = s.toCharArray();
        int i =0,j=0;
        String ans = "";
        while(j<arr.length){
            if(arr[i]==arr[j]){
                 j++;
            }else{
                ans+=arr[i];
                if(j-i>1){
                    ans+=j-i;
                }
                i=j;
            }
        }
        ans+=arr[i];
        if(j-i>1){
        ans+=j-i;
        }
        i=j;
        System.out.println(ans);
    }
}
