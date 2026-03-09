package DSA.Greedy;

import java.util.Scanner;

public class StackGame {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int s1=0,s2=0,s3=0;
        int n=sc.nextInt();

        int[] arr1=new int[n];
        for(int i=0;i<n;i++){
            arr1[i]=sc.nextInt();
            s1+=arr1[i];
        }

        int m=sc.nextInt();
         int[] arr2=new int[m];
        for(int i=0;i<m;i++){
            arr2[i]=sc.nextInt();
            s2+=arr2[i];
        }

        int o=sc.nextInt();
         int[] arr3=new int[o];
        for(int i=0;i<o;i++){
            arr3[i]=sc.nextInt();
            s3+=arr3[i];
        }

        String str="manish";
        char a[]=str.toCharArray();
        int i=0,j=0,k=0;
        int total=0;
        while(i<n && j<m && k<o){
            if(s1==0 || s2==0 || s3==0){
                break;
            }
            if(s1==s2 && s2==s3){
                total=s1;
                break;
            }

            if(s1>s2 && s1>s3){
                s1-=arr1[i++];
            }
            else if(s2>s3){
                s2-=arr2[j++];
            }
            else{
                s3-=arr3[k++];
            }
        }
System.out.println(total);

    }
}
