package Cp;

//import java.util.Arrays;

 public class removeduplicate {
    public static void main(String[] args) {
        int A[]={1,2,4,5,5,6,8,9,6,2,1,4,8,9};
      //  Arrays.sort(A);  
       // int index=0;
       boolean found=false;
        for(int i=0; i<A.length;i++){
             boolean unique=true;
            for(int j=0;j<A.length;j++){
               // int x;
               
                if(i!=j && A[i]==A[j]){
                    unique=false;
                    break;
                }
                
            }if(unique){
                
             System.out.print(A[i]+" ");
             found=true;
            }
               /*  if( A[i]!=A[i-1]){
                   A[index]=A[i];
                   index++;
                } */
            
        }/* for(int i=0;i<index;i++){
            System.out.print(A[i]+(i<index-1?",":""));
        } */ 
       
       /*  int uniquearray[]=Arrays.copyOfRange(A,0,index);
        System.out.print(Arrays.toString(uniquearray));*/
         
       if(!found)System.out.println("No unique elements found.");
    }
}