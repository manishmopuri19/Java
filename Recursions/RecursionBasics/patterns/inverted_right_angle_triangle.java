import java.util.*;
public class inverted_right_angle_triangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        invertedRightAngleTriangle(n,0);
    }

    static void invertedRightAngleTriangle(int r, int c) {
        if(r==0){
            return;
        }
        if(r>c){
            System.out.print("*");
            invertedRightAngleTriangle(r, c+1);
        }
        else{
            System.out.println();
            invertedRightAngleTriangle(r-1, 0);
        }
    }
}
