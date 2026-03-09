package Cp;

public class Range {
    public static void main(String[] args) {
        int arr[]={1,3,2,4,5};
        int start=3;
        int end=5;
        int pin1=0;
        int pin2=0;
        for(int i=0;i<arr.length;i++){
           if(arr[i]>start &&arr[i]<end){
           System.out.println(arr[i]);
           }
        }
    }
}
