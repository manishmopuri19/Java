package DSA.Greedy;

import java.util.Scanner;

public class AtmWithdraw {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int amount=sc.nextInt();
        int[] arr={2000,500,200,100,50,20,10,5,2,1};

        int sum=0;
        int count=0;

        for(int i=0;i<arr.length;i++){

           
          if(amount>=arr[i]){
            count=amount/arr[i];
            amount=amount%arr[i];
            sum+=count;
          }

        }
    }
}
