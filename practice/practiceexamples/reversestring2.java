import java.util.Scanner;
public class reversestring2 {
    public static void main(String[] args) {
        String reverse="";
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the name");
        String word=sc.nextLine();
        String org=word;
        for(int i=word.length()-1;i>=0;i--){
            char c=word.charAt(i);
   reverse=reverse+c;
        }
        System.out.println(reverse);
        System.out.println(org);
        if(org==reverse){
            System.out.println("yes");
        }
        sc.close();
    }
}
