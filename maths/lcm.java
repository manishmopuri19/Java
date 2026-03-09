package maths;

public class lcm {
    public static void main(String[] args) {
         int a=10;
         int b=5;

    for(int i=2;i<=a;i++) {
        while(a%i==0 && b%i==0){
            
            System.out.println(i);
            a=a/i;
            b=b/i;
            i=2;
        }
        
    }
    }
}
