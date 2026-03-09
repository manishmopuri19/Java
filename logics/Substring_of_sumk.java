package logics;

import java.util.*;
class Substring_of_sumk{
  public static void SubString(int k,int[] arr){
    int max_sum=0;
    float current_sum=0;
     ArrayList<Float> al=new ArrayList<>();
    for(int i=0;i<k;i++){
        current_sum+=arr[i];
       
    }
    current_sum/=k;
    al.add(current_sum);
    for(int i=k;i<arr.length;i++){
        current_sum+=arr[i];
        current_sum-=arr[i-k];
       al.add(current_sum);
    }
    System.out.println(al);
    }
    public static void main(String[] args) {
        int k=3;
        int arr[]={1,3,4,5,6,7,6};   
        
        SubString(k,arr);

    }
}