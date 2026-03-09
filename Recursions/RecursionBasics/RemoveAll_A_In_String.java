import java.util.*;
public class RemoveAll_A_In_String {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String word=sc.nextLine();

        word=Remove_All_A(word,'a',0,word.length(),"");
        System.out.println(word);
    }

     static String Remove_All_A(String word, char c, int i, int length,String res) {
       if(i==length){
        return res;
       }
       char ch=word.charAt(i);
       if(ch!=c){
        res+=ch;
       }
       return Remove_All_A(word, c, i+1, length, res);
    }
}
