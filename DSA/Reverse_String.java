package DSA;
import java.util.*;
public class Reverse_String {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String word=sc.nextLine();

        Stack<Character> stack=new Stack<>();

        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            stack.add(ch);
        }
        // String new_word="";
        // while (!stack.isEmpty()){
        //     new_word+=stack.pop();

        // }
        // System.out.println(new_word);
        StringBuilder sb=new StringBuilder();

        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        System.out.println(sb.toString());
    }
}
