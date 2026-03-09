package logics;



public class gcd1 {
    public static void main(String[] args) {
      
        int x=5;
        int y=27;
        for(int i=12; i>=1;i--){
            if(x%i==0 && y%i==0 ){
                System.out.println("highest common factor is: "+i);
                
            break;

            }
        }
      
    }
}
                


