// replacing sring character with another character
import java.util.Scanner;
public class practice1 {
    public static void main(String[] args) {
        char temp;
        String reverse="";
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the word");
        String word=sc.nextLine();
    
        for(int i=0;i<word.length();i++){
            char c=word.charAt(i);
            if(c=='a'||c=='z'){
                temp=c;     
                c='h';
            }
            reverse=reverse+c;
        }
        
        System.out.println(reverse);
        sc.close();
    }
}
