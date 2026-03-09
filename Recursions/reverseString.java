import java.util.*;
public class reverseString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        
        String rev="";
        String res=reverse(word,-1,word.length()-1,rev);
        System.out.println(res);
    }

    private static String reverse(String word, int i, int j, String rev) {
        if(i==j){
            return rev;
        }
        rev+=word.charAt(j);
        return reverse(word, i, j-1, rev);
    }
}
