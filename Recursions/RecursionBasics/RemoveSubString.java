import java.util.*;
public class RemoveSubString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String word=sc.nextLine();

        String sub=sc.nextLine();

        word=Remove_SubString(word,sub,0,word.length());

        System.out.println(word);

    }

    static String Remove_SubString(String word, String sub, int i, int length) {
       if (word.length() == 0) {
            return "";
        }

        if(word.startsWith(sub)){
            return Remove_SubString(word.substring(sub.length()), sub, i, length);
        }
        else{
            return word.charAt(0)+Remove_SubString(word.substring(1), sub, i, length);
        }
    }
}
