package DSA;


import java.util.Scanner;
import java.util.Stack;

public class Paranthesis {
    public static void main(String[] args) {
        Stack<Character> stack=new Stack<>();
        Scanner sc=new Scanner(System.in);

        String str=sc.nextLine();
        boolean is_balance=true;

        if(str.length()<=1){
            System.out.println("not balanced");
            sc.close();
            return ;
        }
        
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            
           
                if(ch=='('||ch=='{'|| ch=='['){
                    stack.add(ch);
                }
                
            else{
                if (stack.isEmpty()) {
                    is_balance = false;
                    break;
                }
                if((stack.peek()=='(' && ch==')') ||(stack.peek()=='[' && ch==']')||(stack.peek()=='{' && ch=='}')){
                    stack.pop();
                    continue;
                }
                else{
                    is_balance=false;
                    break;
                }
            }
        }
        if(is_balance && stack.isEmpty()) System.out.println("balanced");
        else System.out.println("not balanced");
        sc.close();
    }
}
