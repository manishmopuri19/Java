import java.util.Scanner;
import java.util.ArrayList;

public class list {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> list=new ArrayList<>();

        System.out.println("enter the number of values you want to enter in the list");
        int n=sc.nextInt();
        System.out.println("enter the values");
        for(int i=0;i<n;i++){
            list.add(sc.nextInt());
        }

        System.out.println("the list contains");
        System.out.println(list);
        list.add(1,100);
        System.out.println(list);
        list.remove(0);
        
        sc.close();
    }
}
