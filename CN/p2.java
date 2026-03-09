import java.util.*;
public class p2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String str="{[{()}]}";
        Stack<Character> st=new Stack<>();

        for(int i=0;i<str.length();i++){
            if(st.isEmpty() || str.charAt(i)=='[' || str.charAt(i)=='{' ||str.charAt(i)=='('){
                st.push(str.charAt(i));
            }
            if(str.charAt(i)=='}'||str.charAt(i)==')'||str.charAt(i)==']'){
                if(st.peek()!=str.charAt(i)){
                    System.out.println("order missed");
                    return;
                }
                st.pop();
            }
        }
        System.out.println("order is good");
    }
}
