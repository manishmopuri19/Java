import java.util.*;
public class PermutationPolindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String word=sc.nextLine();

        char[] arr=word.toCharArray();

        Arrays.sort(arr);

        List<List<Character>> res=new ArrayList<>();
        List<Character> lst=new ArrayList<>();
        boolean[] used=new boolean[word.length()];

        PermutationsPolindromeCheck(arr,0,word.length(),res,lst,used);

        System.out.println(res);
    }

    static void PermutationsPolindromeCheck(char[] arr, int index, int length, List<List<Character>> res, List<Character> lst, boolean[] used) {
       if(index==length){
        int i=0;
        int j=lst.size()-1;
        while(i<j){
            if(lst.get(i)!=lst.get(j)){
                return;
            }
            i++;j--;
        }
        res.add(new ArrayList<>(lst));
        return;
       }

       for(int i=0;i<length;i++){
        if(used[i]==true) continue;
        
        if(i>0 && arr[i]==arr[i-1] && !used[i-1]) continue;

        lst.add(arr[i]);
        used[i]=true;

        PermutationsPolindromeCheck(arr, index+1, length, res, lst, used);

        lst.remove(lst.size()-1);
        used[i]=false;
       }


    }
}
