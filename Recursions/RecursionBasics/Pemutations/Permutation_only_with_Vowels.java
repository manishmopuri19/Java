import  java.util.*;
public class Permutation_only_with_Vowels {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String word=sc.nextLine();
        char[] arr=word.toCharArray();

        ArrayList<String> lst=new ArrayList<>();
        boolean[]  used=new boolean[arr.length];
        StringBuilder sb=new StringBuilder();
        int count=permutation(arr,0,arr.length,lst,used,sb);
        System.out.println(lst);
        System.out.println(count);

    }

    static int permutation(char[] arr, int index, int length, ArrayList<String> lst, boolean[] used, StringBuilder sb) {
        if(index==length){           
                lst.add(sb.toString());
                return 1;
        }
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(used[i]==true) continue;

            if(index==0 && !"aeiou".contains(arr[i]+"")) continue;

            sb.append(arr[i]);
            used[i]=true;

            count+=permutation(arr, index+1, length, lst, used, sb);
            
            sb.deleteCharAt(sb.length()-1);
            used[i]=false;
        }
        return count;
    }
}
