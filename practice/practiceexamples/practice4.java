import java.util.Scanner;
public class practice4 {
    public static void main(String[] args) {
        int wordcount=1;
        int lettercount=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the sentence");
        String str=sc.nextLine();
        for (int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch==' '){
                wordcount++;
            }
            else{
                lettercount++;
            }
        }
        int total=wordcount+lettercount;
        System.out.println("the number of words in this sentence "+wordcount);
        System.out.println("the number of letters in this sentence "+lettercount);
        System.out.println("the sum of the number of letters "+total);
sc.close();
    }
}
