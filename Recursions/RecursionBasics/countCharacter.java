import java.util.*;
public class countCharacter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();

        char ch=sc.nextLine().charAt(0);

        int count=countCharacter(word,ch,0,word.length()-1,0);
        System.out.println(count);
        
    }

    static int countCharacter(String word, char ch,int i, int j,int count) {
        if(i>j){
            return count;
        }
        if(word.charAt(i)==ch){
            count++;
        }
        return countCharacter(word, ch, i+1, j, count);
    }
}
