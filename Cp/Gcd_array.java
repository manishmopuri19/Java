package Cp;

import java.util.Scanner;
public class Gcd_array {
    public static int gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] arr={6,12,18,48};
        int result=arr[0];
        
    }
}
