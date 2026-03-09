import java.util.*;
public class Count_permutaion {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String word=sc.nextLine();

        ArrayList<String> lst=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        boolean[] arr=new boolean[word.length()];

        int count=Permutation(word,0,word.length(),lst,sb,arr);
        System.out.println(lst);
        System.out.println(count);
    }

   static int Permutation(String word,int index,int length, ArrayList<String> lst, StringBuilder sb,boolean [] used) {
       if(index==length){
        lst.add(sb.toString());
        return 1;
       }
       int count=0;
       for(int i=0;i<length;i++){
        if(used[i]==true) continue;

        sb.append(word.charAt(i));
        used[i]=true;

       count+= Permutation(word, index+1, length, lst, sb, used);
        sb.deleteCharAt(sb.length()-1);
        used[i]=false;
       }
       return count;
    }
}
