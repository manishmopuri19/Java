import java.util.*;
public class countComponents {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int m=sc.nextInt();
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<m;i++){
            int u=sc.nextInt();
            int v=sc.nextInt();

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited=new boolean[n];
        int count=0;

        for(int i=0;i<visited.length;i++){
            if(visited[i]!=true){
                Bfs(adj,visited,i);
                count++;
            }
        }
        System.out.println(count);
    }

    static void Bfs(ArrayList<ArrayList<Integer>> adj, boolean[] visited, int start) {
        
        Queue<Integer> queue=new LinkedList<>();
        visited[start]=true;
        queue.add(start);

        while(!queue.isEmpty()){
            int node=queue.poll();

            for(int neighbour:adj.get(node)){
                if(!visited[neighbour]){
                    visited[neighbour]=true;
                    queue.add(neighbour);

                }
            }

        }

    }
}
