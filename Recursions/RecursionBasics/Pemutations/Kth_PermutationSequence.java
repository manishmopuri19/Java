//K-th permutation sequence
import java.util.*;
public class Kth_PermutationSequence {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int k=sc.nextInt();
        List<Integer> lst=new ArrayList<>();

        for(int i=1;i<=n;i++){
            lst.add(i);
        }
        ArrayList<String> res=new ArrayList<>();
        boolean[] used=new boolean[n];
        StringBuilder sb=new StringBuilder();
        int[] arr=new int[]{k};
       System.out.println(Arrays.toString(arr));
       String permu = Permutation(lst,0,lst.size(),used,arr,res,sb);
       
       System.out.println(res);
       System.out.println(permu);

    }

    static String Permutation(List<Integer> lst, int index, int length, boolean[] used,int[] arr ,ArrayList<String> res,StringBuilder sb) {
     if(index==length){
        arr[0]--;
        res.add(sb.toString());
        if(arr[0]==0){
            return res.get(res.size()-1);
        }

     }  
     for(int i=0;i<length;i++){
        if(used[i]==true) continue;

        sb.append(lst.get(i));
        used[i]=true;

      String perm= Permutation(lst, index+1, length, used, arr, res, sb);
       if (perm != null) return perm;
        sb.deleteCharAt(sb.length()-1);
        used[i]=false;
     }
     return null;
    }
}
