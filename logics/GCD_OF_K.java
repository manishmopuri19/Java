package logics;

public class GCD_OF_K{

    public static int process(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public static void main(String[] args) {
        int k=3;

        int[] nums={48,12,18,6,30};
        for(int i=0;i<=nums.length-k;i++){
            int result=nums[i];
            for(int j=i;j<i+k;j++){
                 result=process(result,nums[j]);
               
            }
            System.out.println(result);

        }
    }
}
