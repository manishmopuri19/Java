public class primenumber {
    int n;
    primenumber(int n){
        this.n=n;

        boolean isPrime=false;
        for(int i=2;i<n/2;i++){
            if(n%i==0){
                isPrime=false;
            }
        

        }
if(isPrime){
    System.out.println("it is prime number");
}
else{
    System.out.println("it is not a prime number");
}
    }
}

class Main{
    public static void main(String[] args) {

        primenumber p=new primenumber(3);
        //p.prime(3);
        
    }
}
