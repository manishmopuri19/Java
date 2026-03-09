package maths;

class PrimeInRange {
    int start;
    int end;
     
    PrimeInRange(int start,int end){
        this.start=start;
        this.end=end;

    }
    void display(){
        
        for(int i=start;i<=end;i++){
            boolean isPrime=true;
            for(int j=2;j<=i/2;j++){
                if(i%j==0){
                    isPrime=false;
                }
                             
            }
            if(isPrime==true){
                System.out.println(i);
            }   
            
        }
        System.out.println("excuted sucessfully");

    }
    
}
class Main{
    public static void main(String[] args) {
        PrimeInRange p=new PrimeInRange(1, 10);
        p.display();
    }
}