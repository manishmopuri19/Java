import java.util.*;
public class polindromeString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();

        boolean is_polindrome=Polindrome(word,0,word.length()-1);
        System.out.println(is_polindrome);
    }    

    private static boolean Polindrome(String word, int i, int j) {
        if(i>j){
            return true;
        }
        if(word.charAt(i)!=word.charAt(j)){
            return false;
        }
        return Polindrome(word, i+1, j-1);
    }
}
