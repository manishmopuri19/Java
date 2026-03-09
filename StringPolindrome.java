import java.util.*;
public class StringPolindrome {
    static boolean polindromeCheck(String word,int i,int j){
        if(i>=j){
            return true;
        }
        if(word.charAt(i)!=word.charAt(j)){
            return false;
        }
        return polindromeCheck(word, i+1, j-1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();

        boolean is_polindrome=polindromeCheck(word,0,word.length()-1);

        System.out.println(is_polindrome);
    }
}
