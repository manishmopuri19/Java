package DSA;
import java.util.Scanner;
///import java.util.Arrays;

class Stack_array{
    private int[] arr;
    private int cap;
    private  int top;
    Stack_array(int size){
        this.cap=size;
        this.top=-1;
        this.arr=new int[size];
        
    }

    public boolean isEmpty(){
        return top==-1;
    }
    public boolean isfull(){
        return top==cap-1;
    }
    public void Add(int val){
        if(!isfull()){
            arr[++top]=val;
            System.out.println("successfully pushed an element");
        }
        else{
            System.out.println("stack is full");
            return;
        }
    }
    public int pop(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }
       return arr[top--];
    }
    public int peek(){
        if(!isEmpty()){
            return arr[top];
        }
        return -1;
    }
    public int size(){
        return top+1;
    }
}

public class StackImplementaion_Array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // System.out.println("enter the size of the stack");
        // int size=sc.nextInt();
        Stack_array st=new Stack_array(5);

        st.Add(1);
        st.Add(2);
        st.Add(3);
        st.Add(4);
        st.Add(5);
        st.Add(6);

        System.out.println("Poped element "+st.pop());
      


    }
}
