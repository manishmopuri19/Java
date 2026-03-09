package logics;
public class Zero_last {
    public static void main(String[] args) {
        int[] arr={1,0,0,4,5,0,8};

int i=0;
for(int j=0;j<arr.length;){
   if(arr[i]==0 && arr[j]>arr[i]){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        i++;
     }
   if(arr[i]!=0){
    i++;
   }
   j++;
}
for (int n : arr) {
    System.out.println(n+" ");
}
    }
}
