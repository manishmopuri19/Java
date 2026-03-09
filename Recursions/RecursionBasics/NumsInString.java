import java.util.*;
public class NumsInString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        
        int num=NumSearch(word,0,word.length()-1,0);
        if(word.charAt(0)=='-'){
            num=num*-1;
        }
        System.out.println(num);

    }
    static int NumSearch(String word,int i,int j,int num){
        if(i>j){
            return num;
        }
        if((word.charAt(i)=='-' || word.charAt(i)=='+') && (i==0)){
            return NumSearch(word, i+1, j, num);
        }
        if((word.charAt(i)<'0' || word.charAt(i)>'9' )){
            return num;
        }
        char ch=word.charAt(i);
        if(ch>='0' && ch<='9'){
            int val=ch-'0';
            num=num*10+val;
        }

        return NumSearch(word, i+1, j, num);
    }
}
