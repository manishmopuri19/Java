package DSA.Greedy;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class EmergencySupplyDrone {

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

        List<Data>lst=new ArrayList<>();
        for(int i=0;i<n;i++){
            int value=sc.nextInt();
            int weight=sc.nextInt();
            double ratio=(double) value/(double)weight;
            
            lst.add(new Data(value, weight, ratio));
        }
        double maxValue=0;
        Collections.sort(lst,(a,b)->Double.compare(b.ratio, a.ratio));
        for(int i=0;i<n;i++){
            if(cap_weight==0){
                break;
            }
            else if(cap_weight>=lst.get(i).weight){
                maxValue+=lst.get(i).value;
                cap_weight-=lst.get(i).weight;
            }
            else{
                maxValue+=lst.get(i).ratio*cap_weight;
                cap_weight=0;
            }
        }
        System.out.printf("%.2f",maxValue);
    }
}
