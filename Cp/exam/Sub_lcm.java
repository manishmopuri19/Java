package Cp.exam;

import java.util.Scanner;

public class Sub_lcm {
    public static int gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public static int Lcm(int a,int b){
        return a*b/gcd(a,b);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();

        int[] arr=new int[n];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
int lcm=0;
int count=0;
        for(int i=0;i<arr.length;i++){
            lcm=arr[i];
            if(lcm==k){
                count++;
            }
            for(int j=i+1;j<arr.length;j++){
                lcm=Lcm(lcm,arr[j]);
                if(lcm==k){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
