
import java.util.*;
public class Permutations_Start_with_Consonants{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();

        ArrayList<Character> lst=new ArrayList<>();
        boolean[] used=new boolean[word.length()];

        Permutations(word,0,word.length(),lst,used);
    }

    static void Permutations(String word, int index, int length, ArrayList<Character> lst, boolean[] used) {
        if(index==length){
            System.out.println(lst);
            return;
        }
        for(int i=0;i<length;i++){
            if(used[i]==true) continue;

            if(index==0 && "aeiou".contains(word.charAt(i)+"")){
                continue;
            }
            lst.add(word.charAt(i));
            used[i]=true;
            Permutations(word, index+1, length, lst, used);
            lst.remove(lst.size()-1);
            used[i]=false;

        }
    }
}