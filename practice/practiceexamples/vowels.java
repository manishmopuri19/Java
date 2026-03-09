//Count the number of vowels and consonants in a given string.
import java.util.Scanner;
public class vowels {
    public static void main(String[] args) {
        int vowels=0;
        int consonants=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the word");
        String word=sc.nextLine();
        for(int i=0;i<word.length();i++){
            char c=word.charAt(i);
            if(c=='a' || c=='e'|| c=='i'|| c=='o'|| c=='u'){
                vowels++;
            }
            else{
                consonants++;
            }
        }
        System.out.println(vowels);
        System.out.println(consonants);
        

sc.close();
    }
    
}
