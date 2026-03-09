package Cp;

import java.util.Scanner;
public class String_to_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        word=word+" ";
        int dig;
        int current=0;
        int sum=0;
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            if(ch>='0' && ch<='9'){
                dig=ch-'0';
                current=current*10+dig;
            }
            else{
                sum=sum+current;
                current=0;
            }
        }
        System.out.println(sum);
        sc.close();
    }
}
