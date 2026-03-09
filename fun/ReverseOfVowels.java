//IceCreAm
import java.util.*;
public class ReverseOfVowels {

    public static boolean  is_vowel(char c){

        c=Character.toLowerCase(c);
        if( c=='a'|| c=='e'||c=='i'||c=='o'||c=='u'){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        String word="IceCreAm";
        int a=0;
        int b=word.length()-1;

        char[] arr=word.toCharArray();

        while (a<b) {
            if(!is_vowel(arr[a])){
                a++;
            }
            else if(!is_vowel(arr[b])){
                b--;
            }
            else{
                char temp=arr[a];
                arr[a]=arr[b];
                arr[b]=temp;
                a++;
                b--;
            }
        }
        String str="";
for (char c : arr) {
    str+=c;
}
System.out.println(str);
    }
}
