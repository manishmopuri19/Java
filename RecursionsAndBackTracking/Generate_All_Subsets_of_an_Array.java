import java.util.*;
public class Generate_All_Subsets_of_an_Array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        ArrayList<Integer> lst=new ArrayList<>();
        ArrayList<ArrayList<Integer>> res=new ArrayList<>();
        subsetGenerater(arr,0,lst,res);

        System.out.println(res);
    }

    static void subsetGenerater(int[] arr, int index, ArrayList<Integer> lst,ArrayList<ArrayList<Integer>> res) {
        if(index==arr.length){
           res.add(new ArrayList<>(lst));
            return;
        }

      
            subsetGenerater(arr, index+1, lst, res);
            lst.add(arr[index]);
            subsetGenerater(arr, index+1,lst, res);
            lst.remove(lst.size()-1);
        

    }
}
