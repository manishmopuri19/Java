import java.util.*;
public class Occurances {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        ArrayList<Integer>lst=new ArrayList<>();
        
        lst=Occurances(arr,target,0,n-1,lst);
        System.out.println(lst);
    }

    static ArrayList Occurances(int[] arr,int target, int i, int j, ArrayList<Integer> lst) {
        if(i>j){
            return lst;
        }
        if(target==arr[i]){
            lst.add(i);
        }
        return Occurances(arr, target, i+1, j, lst);
    }
}
