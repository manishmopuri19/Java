import java.util.*;
public class Permutation_Whose_Some_is_k {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();

        List<List<Integer>> res=new ArrayList<>();
        List<Integer> lst=new ArrayList<>();
        boolean[] used=new boolean[n];

        Permutation(arr,0,n,res,lst,used,k);
        System.out.println(res);
    }

    static void Permutation(int[] arr, int index, int length, List<List<Integer>> res, List<Integer> lst, boolean[] used, int k) {
        if(index==length){
            int max=0;
            for(int i=0;i<lst.size();i++){
                max+=lst.get(i);
            }
            if(max==k){
                res.add(new ArrayList<>(lst));
            }
            return;
        }

        for(int i=0;i<length;i++){
            if(used[i]==true) continue;

            lst.add(arr[i]);
            used[i]=true;

            Permutation(arr,index+1,length,res,lst,used,k);

            lst.remove(lst.size()-1);
            used[i]=false;
        }
    }
}
