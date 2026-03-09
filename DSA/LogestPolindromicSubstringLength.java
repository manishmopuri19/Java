package DSA;

import java.util.Scanner;

//Manachers Alogorithm 
public class LogestPolindromicSubstringLength {
    static void Manacher(String word){
        String Ma_word=change(word);
        int len=Ma_word.length();
        int[] arr=new int[len];
        int max=0;
        int ci=-1;
        int count=0;
        for(int i=1;i<len-1;i++){

            while(Ma_word.charAt(i+(arr[i]+1))==Ma_word.charAt(i-(arr[i]+1))){
                arr[i]++;
            }
            count+=(arr[i]+1)/2;
            if(arr[i]>max){
                max=arr[i];
                ci=i;
            }
           
        }
        int st=(ci-max)/2;
        System.out.println("the longest polindromic substring is "+word.substring(st,st+max));
        System.err.println("Length of the string "+max);
        System.out.println("the count of possible polindromic substrings "+count);
        
    }
    static String change(String s){
        StringBuilder sb=new StringBuilder("^");
        int len=s.length();
        for(int i=0;i<len;i++){
            char c=s.charAt(i);
            sb.append("#"+c);
        }
        sb.append("#$");
        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        Manacher(word);
        sc.close();
    }
}
