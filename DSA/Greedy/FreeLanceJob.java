package DSA.Greedy;

import java.util.*;




public class FreeLanceJob {
   static class Data{
    String Job;
    int time;
    int Amount;

    Data(String Job,int time,int Amount){
        this.Job=Job;
        this.time=time;
        this.Amount=Amount;
    }
}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      List<Data> lst=new ArrayList<>();
      for(int i=0;i<n;i++){
        String Job=sc.nextLine();
        int time=sc.nextInt();
        int amount=sc.nextInt();
        lst.add(new Data(Job, time, amount));
      }
      Collections.sort(lst,(a,b)->Integer.compare(b.Amount,a.Amount));
    
      int Dl=0;
      for(int i=0;i<n;i++){
        Dl=Math.max(Dl, lst.get(i).time);
      }
      int[] Days=new int[Dl+1];
      Arrays.fill(Days,-1);

      int Jobcount=0,MaxAmount=0;
     for(Data data:lst){
      for(int j=data.time;j>0;j--){
        if(Days[j]==-1){
          Days[j]=1;
          Jobcount++;
          MaxAmount+=data.Amount;
          break;
        }
      }
     }
      System.out.println(Jobcount+" "+MaxAmount );
    }
}
