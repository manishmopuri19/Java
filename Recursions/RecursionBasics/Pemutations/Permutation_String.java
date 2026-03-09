import java.util.*;

public class Permutation_String{
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

       String word=sc.nextLine();

       char[] arr=word.toCharArray();

       boolean[] used = new boolean[arr.length];
       List<Character> lst=new ArrayList<>();
        
       Permutation(arr,0,lst,used);
    }
    static void Permutation(char[] arr,int index,List<Character> lst,boolean [] used){

        if(lst.size()==arr.length){
            System.out.println(lst);
            return;
        }

        for(int i=0;i<arr.length;i++){
            if(used[i]==true) continue;
            used[i]=true;
            lst.add(arr[i]);
            
            Permutation(arr, index+1, lst, used);

            lst.remove(lst.size()-1);
            used[i] = false;
        }
    }
}
