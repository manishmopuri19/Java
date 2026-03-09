package logics;

public class PrimeNumber {
   public static void main(String[] args) {
  int n=5;
  int start=11;

  int count=0;

 
    for(int i=start;;i++){
        boolean isPrime=true;
        for(int j=2;j<=i/2;j++){
            if(i%j==0){
                isPrime=false;
                break;
            }
        }
        if(isPrime){
            System.out.println(i);
            count++;
        }
        if(count==n){
            break;
        }
        
    }
   
  } 
   } 

