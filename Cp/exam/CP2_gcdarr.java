package Cp.exam;

public class CP2_gcdarr {
    public static int Gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    
    public static int Lcm(int a,int b){
        return a*b/Gcd(a,b);
    }
    public static void main(String[] args) {
        
        int[] arr={12,18,24,48};
        
        int val=arr[0];

        for(int i=0;i<arr.length;i++){
            val=Gcd(val,arr[i]);
        }
        System.out.println("Gcd is "+val);
         for(int i=0;i<arr.length;i++){

            val=Lcm(val,arr[i]);

        }
    }
}
