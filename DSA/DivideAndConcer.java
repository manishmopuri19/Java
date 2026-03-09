package DSA;
import java.util.*;
public class DivideAndConcer {

  static void Merge(int[] arr,int low,int high){
    if(low>=high){
      return;
    }
    int mid=low + (high - low) / 2;
    Merge(arr, low,mid);
    Merge(arr, mid+1, high);

    sort(arr,low,mid,high);
  }
  static void sort(int[] arr,int low ,int mid,int high){

    List<Integer>lst=new ArrayList<>();
    int i=low;
    int j=mid+1;
    while(i<=mid && j<=high){
      if(arr[i]<=arr[j]){
        lst.add(arr[i]);
        i++;
      }
      else{
        lst.add(arr[j]);
        j++;
      }

    }
     while(i<=mid){
      lst.add(arr[i]);
      i++;
    }
    while(j<=high){
      lst.add(arr[j]);
      j++;
    }

    for(int k=low;k<=high;k++){
      arr[k]=lst.get(k-low);
    }
  }
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();

    int[] arr=new int[n];
    for(int i=0;i<arr.length;i++){
      arr[i]=sc.nextInt();
    }
    Merge(arr,0,n-1);

    for(int i=0;i<n;i++){
      System.out.println(arr[i]+" ");
    }
  }
}