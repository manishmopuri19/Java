import java.util.Arrays;
import java.util.Scanner;
public class fun8 {
   public static boolean is_num(String word){
    try {
        Integer.parseInt(word);
        return true;
    } catch (NumberFormatException e) {
        return false;
    }
   }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        str=str.replaceAll("\\s+", " ").trim();
        String[] arr=str.split("\\s");
        System.out.println(Arrays.toString(arr));
        System.out.println(str);
        double decimal=0;
        int digit=0;
        double sum=0;
        for (String word : arr) {
            if(word.contains(".")){
                try {
                    double deci=Double.parseDouble(word);
                    decimal=deci;
                } catch (NumberFormatException e) {
                    continue;
                }
            }
            else if(is_num(word)){
                int num=Integer.parseInt(word);
                digit=num;
            }
            else{
                if(decimal>0 || digit>0){
                    sum=sum+decimal;
                    sum+=digit;
                    decimal=0;
                    digit=0;
                }
                else{
                    continue;
                }
            }
        }
        System.out.println(sum);
        sc.close();
    }
}
