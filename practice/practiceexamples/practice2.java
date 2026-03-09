import java.util.Arrays;
import java.util.Scanner;
public class practice2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the word");
        String word=sc.nextLine();
        char[] ch=new char[word.length()];
        for(int i=0;i<word.length();i++){
            ch[i]=word.charAt(i);
        }
        System.out.println(Arrays.toString(ch));
        for(int i=0;i<ch.length;i++){
            if(ch[i]=='m'|| ch[i]=='a'){
                char temp=ch[i];
                ch[i]='k';
            }
            
        }
        System.out.println(Arrays.toString(ch));
        String ref="";
        for(int i=0;i<ch.length;i++){
            ref=ref+ch[i];
        }
        System.out.println(ref);
        sc.close();
    }
}
