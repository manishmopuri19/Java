import java.util.*;
public class characterCount {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        char c=sc.next().charAt(0);

       int count=Frequency(word,c,0,word.length()-1,0);
       System.out.println(count);
    }

    private static int Frequency(String word, char c, int i, int j,int count) {
       if(i==j){
        return count;
       }
       if(word.charAt(i)==c){
       return Frequency(word, c, i+1, j, count+1);
       }
       return Frequency(word, c, i+1, j, count);

    }
}
