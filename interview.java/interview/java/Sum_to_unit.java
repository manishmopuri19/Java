package interview.java;

public class Sum_to_unit {
    public static void main(String[] args) {
        int num=12343254;
        int val=Integer.MAX_VALUE;
        int sum=0;
        while (val>=10) {
            sum=0;
            while (num>0) {
                int n=num%10;
                num=num/10;
                sum+=n;  
            }
            num=sum;
            val=sum;
        }       
        System.out.println(num); 
    }
}
