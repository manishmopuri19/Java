public class febonacci {
    public static void main(String[] args) {
int i=1;
        int n=0;
        int a=1;
        
        while(i<10){
         int fabi=n+a;
         System.out.println(fabi);
         n=a;
         a=fabi;
         i++;

        }
         
           }
    
}
