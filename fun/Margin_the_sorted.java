import java.util.*;
public class Margin_the_sorted {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int[] arr1=new int[n];

      System.out.println("enter elements");
      for(int i=0;i<arr1.length;i++){
        arr1[i]=sc.nextInt();
      }

      int m=sc.nextInt();
      int[] arr2=new int[m];

      for(int i=0;i<arr2.length;i++){
        arr2[i]=sc.nextInt();
      }
      int res_s=n+m;
      int[] res=new int[res_s];
      //int index=0;

      /*for(int i=0;i<arr1.length;i++){
        res[index++]=arr1[i];
      }
      
      for(int i=0;i<arr2.length;i++){
        res[index++]=arr2[i];
      }*/
      int ind=0;
      int i=0;
      int j=0;
      while (i<arr1.length&&j<arr2.length) {
        if(arr1[i]<=arr2[j] ){
                res[ind++]=arr1[i];
                i++;
            }
        else if(arr1[i]>arr2[j] ){
                res[ind++]=arr2[j];
                j++;
            }
      }      
      while (i<arr1.length) {
        res[ind++]=arr1[i++];
      }
      while (j<arr2.length) {
        res[ind++]=arr2[j++];
      }
      System.out.println(Arrays.toString(res));
   // System.out.println(Arrays.toString(arr1));
   sc.close();
    }

}