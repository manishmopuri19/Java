public class Fun4 {
    public static void main(String[] args) {
        int n=9;
        int s=3;
        int e=6;
        int sum=0;

        int index=0;
        int[] arr=new int[n];
        for(int i=1;i<=n;i++){
            if(i%2==1){
                arr[index++]=i;
               
            }
        }
        for(int i=1;i<=n;i++){
            if(i%2==0){
                arr[index++]=i;
                
            } 
        }
       for(int i=s-1;i<e;i++){
        
        sum+=arr[i];
      
       }
         System.out.println(sum);

    }
}
