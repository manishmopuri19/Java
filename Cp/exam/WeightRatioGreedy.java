package Cp.exam;

import java.util.Arrays;
import java.util.Scanner;

public class WeightRatioGreedy {

    static class Data{
        int value;
        int weight;
        double ratio;
        Data(int value,int weight,double ratio){
            this.value=value;
            this.weight=weight;
            this.ratio=ratio;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
         int cap_weight=sc.nextInt();
        Data[] arr=new Data[n];
        for(int i=0;i<n;i++){
            int value=sc.nextInt();
            int weight=sc.nextInt();
            double ratio= (double)(value/weight);
            arr[i]=new Data(value, weight, ratio);
        }

        Arrays.sort(arr,(a,b)->Double.compare(b.ratio, a.ratio));
        double Max_weight=0;

        for(int i=0;i<n;i++){
            if(cap_weight==0){
                break;
            }
            else if(cap_weight>=arr[i].weight){
                Max_weight+=arr[i].weight;
                cap_weight-=arr[i].weight;
            }
            else {
                Max_weight+=cap_weight*arr[i].ratio;
                cap_weight=0;
            }
        }
        System.out.printf("%.2f",Max_weight);
    }
}
