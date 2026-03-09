package practice.practiceexamples;
import java.util.Scanner;
public class SentenceCounter {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    StringBuilder sb=new StringBuilder();
    //String str="";
    while (sc.hasNextLine()) {
    sb.append(sc.nextLine()).append("\n");  
    }
    
    //System.out.println(str);
    String word=sb.toString();
    System.out.println(word);
    int count=0;
    for(int i=0;i<word.length();i++){
         
        if(word.charAt(i)=='\n'){
            count++;
        }
    }
    System.out.println(count);
    sc.close();
}
    
}