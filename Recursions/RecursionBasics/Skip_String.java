import java.util.*;
public class Skip_String {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String str=sc.nextLine();
        String word=sc.nextLine();

       String res= SkipWord(str,word);
       System.out.println(res);
    }

    static String SkipWord(String str, String word) {
        if(str.isEmpty()){
            return "";
        }
        if(str.startsWith(word)){
            return SkipWord(str.substring(word.length()), word);
        }
        else{
            return str.charAt(0)+SkipWord(str.substring(1), word);
        }
    }
}
