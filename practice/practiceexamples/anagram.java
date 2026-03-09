import java.util.Scanner;
public class anagram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
int count=0;
        System.out.println("enter the word");
        String word1=sc.nextLine();
        System.out.println("enter the second word");
        String word2=sc.nextLine();
        sc.close();
        if(word1.length() != word2.length()){
            System.out.println("it is not an anagram");
           // System.exit(1);
            return;
        }
       
        for(int i=0;i<word1.length();i++){
            for(int j=0;j<word2.length();j++){
                char ch1=word1.charAt(i);
                char ch2=word2.charAt(j);                  
                  if(ch1==ch2){
                    count++;
                  break;
                  }
                }
            }
        
        if(count==word1.length()){
            System.out.println("they are anagram");
        }
        else{
            System.out.println("they are not anagram");
        }
     
    }
}
