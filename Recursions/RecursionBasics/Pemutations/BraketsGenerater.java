import java.util.ArrayList;
import java.util.Scanner;

public class BraketsGenerater{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

        ArrayList<String> lst=new ArrayList<>();

        Generate(n,0,0,"",lst);

        System.out.println(lst);

    }
    public static void Generate(int n,int open,int close,String str,ArrayList<String> lst){
        if(str.length()==2*n){
            lst.add(str);
            return;
        }

        if(open<n){
            Generate(n, open+1, close, str, lst);
        }
        if(close<open){
            Generate(n, open, close+1, str, lst);
        }
    }
}