package Cp.exam;

import java.util.*;

public class FreeLancingGreedy {

    static class Data{
        String job;
        int time;
        int amount;

        Data(String job,int time,int amount){
            this.job=job;
            this.time=time;
            this.amount=amount;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Data[] arr=new Data[n];
        for(int i=0;i<n;i++){
            String job=sc.nextLine();
            int time=sc.nextInt();
            int amount=sc.nextInt();

            arr[i]=new Data(job, time, amount);
        }

        Arrays.sort(arr,(a,b)->Integer.compare(b.amount, a.amount));

        int max_amount=0;
        int dl=0;
        int jobcount=0;
        for(Data d:arr){
            dl=Math.max(d.time, dl);
        }

        int[] days=new int[dl+1];

        Arrays.fill(days,-1);

        for(Data d:arr){
            for(int j=d.time;j>0;j++){
                if(days[j]==-1){
                    days[j]=0;
                    max_amount+=d.amount;
                    jobcount++;
                    break;
                }
            }
        }
        System.out.print(jobcount+" "+max_amount);
    }
}
