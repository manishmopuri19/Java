import java.util.*;
public class Duplicate {
    static boolean findDuplicate(int[] arr){
    Arrays.sort(arr);

        boolean is_duplicate=true;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]==arr[i+1]){
                return false;
            }
        }
        return is_duplicate;
}
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        
        boolean result=findDuplicate(arr);
        System.out.println(result);
        sc.close();
    }
}
