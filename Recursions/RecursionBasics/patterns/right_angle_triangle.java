import java.util.*;
public class right_angle_triangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

        rightAngleTriangle(n,0);
    }

    static void rightAngleTriangle(int r,int c) {
       if(r==0){
        return;
       }
       if(r>c){
       rightAngleTriangle(r, c+1);
       System.out.print("*");
       }
       else{        
        rightAngleTriangle(r-1, 0);
        System.out.println();
       }
    }
}
