package logics;

public class gcd {
    public static int process(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public static void main(String[] args) {
        int[] nums={5,27};
       
        for(int i=0;i<nums.length-1;i++){
         int result= process(nums[i], nums[i+1]);
          System.out.println("Gcd :- "+result);
        }
        
        

       /*System.out.print("All common divisors :- ");
        for(int i=1;i<=result;i++){
            if(result%i==0){
                System.out.print( i+ " ");
            }
        } */
    }
    
}

