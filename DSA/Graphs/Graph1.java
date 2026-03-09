//graph implementation using adjcency matrix
import java.util.*;
public class Graph1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int m=sc.nextInt();

        int[][] graph=new int[n+1][n+1];

        for(int i=0;i<m;i++){
            int u=sc.nextInt();
            int v=sc.nextInt();

            graph[u][v]=1;
            graph[v][u]=1;
        }

        printGraph(graph);
    }

    static void printGraph(int[][] graph){

        for(int i=1;i<graph.length;i++){
            for(int j=0;j<graph.length;j++){
                System.out.print(graph[i][j]+" ");
            }
            System.out.println();
        }
    }
}
