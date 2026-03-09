import java.util.*;
public class evenAndOdd {

    static int even_count(int num,int count){
        if(num==0){
            return count;
        }
        if((num%10)%2==0){
            return even_count(num/10, count+1);
        }

        return even_count(num/10, count);
    }

    static int odd_count(int num,int count){
        if(num==0){
            return count;
        }
        if((num%10)%2!=0){
            return odd_count(num/10, count+1);
        }
        return odd_count(num/10, count);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

       int num=sc.nextInt();
       int org=num;
       int even_count=even_count(num,0);
       int odd_count=odd_count(org,0);

       System.out.println("even_count is "+even_count);
       System.out.println("odd_count is "+odd_count
       );
    }
}
