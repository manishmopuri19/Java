package Cp.exam;

import java.util.*;

public class ConferenceGreedy {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[][] arr=new int[n][2];

        for(int i=0;i<n;i++){
            arr[i][0]=sc.nextInt();
            arr[i][1]=sc.nextInt();
        }

        Arrays.sort(arr,(a,b)->Integer.compare(a[1], b[1]));

        int sta=arr[0][0],end=arr[0][1];
        int count=0;
        for(int i=1;i<arr.length;i++){
            int nexst=arr[i][0];
            int nexend=arr[i][1];

            if(nexst>=end){
                count++;
                sta=nexst;
                end=nexend;
            }
        }
        System.out.println(count);
    }
}
