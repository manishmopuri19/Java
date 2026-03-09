import java.util.*;
public class Storing_Permutations_List {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        
        ArrayList<Character> curr=new ArrayList<>();
        ArrayList<List<Character>> res=new ArrayList<>();
        boolean[] arr=new boolean[word.length()];

        Permutations(word,0,word.length(),arr,curr,res);

        System.out.println(res);
    }

    static void Permutations(String word,int index,int length,boolean[] used,ArrayList<Character> curr,ArrayList<List<Character>>res){
        if(index==length){
           res.add(new ArrayList<>(curr));
           return;
        }

        for(int i=0;i<length;i++){
            if(used[i]==true) continue;

            curr.add(word.charAt(i));
            used[i]=true;

            Permutations(word, index+1, length, used, curr,res);
            curr.remove(curr.size()-1);
            used[i]=false;
        }

    }
}
