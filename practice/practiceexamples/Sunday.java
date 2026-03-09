import java.util.*;
public class Sunday {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String[] arr={"sun","mon","tue","wed","thu","fri","sat"};
         String day=sc.next();
        // int sun_count=0;
        int days=sc.nextInt();
         int ind=-1;
         for(int i=0;i<arr.length;i++){
            if(day.equals(arr[i])){
                ind=i;
                break;
            }
         }
        int first_sun=7-ind;
        int count=0;

        for(int i=first_sun;i<days;i+=7){
            count++;
        }
        System.out.println(count);
        sc.close();

    }
}
