package DSA;

import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

public class NextGreaterNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Stack<Integer> stack=new Stack<>();

        int[] arr=new int[5];
        int[] new_a=new int[5];
        for(int i=arr.length- 1; i >= 0; i--){
            arr[i]=sc.nextInt();
        }

        for(int i=0;i<arr.length;i++){
            while(!stack.isEmpty()&&stack.peek()<=arr[i]){
                stack.pop();
            }
            
            if(stack.isEmpty()){
                new_a[i]=-1;
            }
            else{
                new_a[i]=stack.peek();
            }
            stack.push(arr[i]);
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(new_a));
    }
}
