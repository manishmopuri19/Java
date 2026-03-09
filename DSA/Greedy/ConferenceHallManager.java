package DSA.Greedy;
import java.util.*;
public class ConferenceHallManager {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[][] arr=new int[n][2];

        for(int i=0;i<n;i++){
            arr[i][0]=sc.nextInt();
            arr[i][1]=sc.nextInt();
        }

        Arrays.sort(arr,(a,b)->Integer.compare(a[1], b[1]));

        int inSt=arr[0][0];
        int inEn=arr[0][1];
        int count=1;

        for(int i=1;i<n;i++){
            int nexSt=arr[i][0];
            int nexEn=arr[i][1];
            if(nexSt>=inEn){
                count++;
                inSt=nexSt;
                inEn=nexEn;
            }
        }
        System.out.println(count);
    }
}
