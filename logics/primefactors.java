package logics;

public class primefactors {
    public static void main(String[] args) {
        int num=200;
       
        for(int i=2;i<=num;i++){
            
            while(num%i==0){
                System.out.println(i);
                
                num=num/i;
            }
        }
    }

       
    
}
