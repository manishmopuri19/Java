import java.util.*;
public class SubSetSum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();

        ArrayList<Integer>lst=new ArrayList<>();

        subset(arr,0,lst,0,target);

    }

    static void subset(int[] arr, int index, ArrayList<Integer> lst,int sum,int target) {
    if(sum==target)  {
        System.out.println(lst);
        return;
    }

    for(int i=index;i<arr.length;i++){
        if((sum+arr[i])<=target){
            lst.add(arr[i]);
            subset(arr, i+1, lst, sum+arr[i], target);
            lst.remove(lst.size()-1);
        }
    }

    }

}
