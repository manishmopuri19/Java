import java.util.*;
public class Average_of_subArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[] arr=new int[n];
        List<Integer> lst=new ArrayList<>();

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        int k=sc.nextInt();

        int sum=0;
        int avarage=0;

        for(int i=0;i<k;i++){
            sum+=arr[i];
            avarage=sum/k;
            
        }
        lst.add(avarage);

        for(int i=k;i<arr.length;i++){
            sum=sum-arr[i-k]+arr[i];
            avarage=sum/k;
            lst.add(avarage);
        }

        System.out.println(lst);
    }
}
