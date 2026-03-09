
import java.util.*;

//graph using adjacency list 
public class Grapf2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int m=sc.nextInt();
        
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<m;i++){
            int u=sc.nextInt();
            int v=sc.nextInt();

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        System.out.println("================printing List================");
        printGraph(adj);

        System.out.println("================bfs traversal=================");
        Bfs(adj, n,0);

    }

    static void printGraph(ArrayList<ArrayList<Integer>> adj){

        for(int i=0;i<adj.size();i++){
            System.out.print(i+"->");
            for(int j=0;j<adj.get(i).size();j++){
                System.out.print(adj.get(i).get(j)+" ");
            }
            System.out.println();
        }
    }

    static void Bfs(ArrayList<ArrayList<Integer>> adj,int n,int start){

        boolean[] visited=new boolean[n];
        Queue<Integer> queue=new LinkedList<>();

        visited[start]=true;
        queue.add(start);

        while(!queue.isEmpty()){

            int node=queue.poll();
            System.out.println(node+" ");

            for(int neighours:adj.get(node)){
                if(!visited[neighours]){
                    visited[neighours]=true;
                    queue.add(neighours);
                }
            }
        }
    }
}
