package DSA;
import java.util.Scanner;
public class ZigZagString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String word=sc.nextLine();
       // sc.nextLine();
        int n=sc.nextInt(); 

        if (n <= 1 || n >= word.length()) {
            System.out.println(word);
            return;
        }
        StringBuilder[] arr=new StringBuilder[n];
        for(int i=0;i<n;i++){
            arr[i]=new StringBuilder();
        }
        boolean is_down=true;
        int ind=0;

        for(int i=0;i<word.length();i++){
            arr[ind].append(word.charAt(i));
            if(ind==0){
                is_down=true;
            }
            else if(ind==n-1){
                is_down=false;
            }
            if(is_down){
                ind++;
            }
            else{
                ind--;
            }
        }
        StringBuilder result = new StringBuilder();
        for (StringBuilder sb : arr) {
            result.append(sb);
        }
        System.out.println(result.toString());
    }
}
