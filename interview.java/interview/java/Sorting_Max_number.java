package interview.java;

public class Sorting_Max_number {
    public static void main(String[] args) {
        int[] arr={3,5,2,7,3,4,7,1,2};

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        
        int count=0;
        int max=Integer.MIN_VALUE;
        for(int i=arr.length-1;i>=0;i--){
            if(max<arr[i]){
                count++;
                max=arr[i];
            }
            if(count==3){
                break;
            }
        }
        System.out.println(max);
    }
}
