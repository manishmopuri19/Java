import java.util.*;
public class Remove_Occurence {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        char c=sc.next().charAt(0);
        String mod="";
        String res=OccurenceRemove(word,c,0,word.length(),mod);
        System.out.println(res);
    }

    private static String OccurenceRemove(String word, char c, int i, int j, String mod) {
        if(i==j){
            return mod;
        }
        if(word.charAt(i)!=c){
            mod+=word.charAt(i);
            return OccurenceRemove(word, c, i+1, j, mod);
        }
        return OccurenceRemove(word, c, i+1, j, mod);
       
    }
}
