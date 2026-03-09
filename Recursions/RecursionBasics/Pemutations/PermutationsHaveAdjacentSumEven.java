import java.util.*;
public class PermutationsHaveAdjacentSumEven {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

        int[] arr=new int[n];
       for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
       }
       
       boolean[] used=new boolean[n];
       List<List<Integer>> res=new ArrayList<>();
       List<Integer> lst=new ArrayList<>();

       permutation(arr,0,n,res,lst,used);
       System.out.println(res);
       
    }

    static void permutation(int[] arr, int index, int length, List<List<Integer>> res, List<Integer> lst, boolean[] used) {
        if(index==length){
         if(lst.get(0)%2==0 && lst.get(1)%2==0){
               res.add(new ArrayList<>(lst));
         }
            return;
        }

        for(int i=0;i<length;i++){
            if(used[i]==true) continue;
            
            lst.add(arr[i]);
            used[i]=true;

            permutation(arr, index+1, length, res, lst, used);
            lst.remove(lst.size()-1);
            used[i]=false;
        }
    }
}
