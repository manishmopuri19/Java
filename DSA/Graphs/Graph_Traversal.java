import java.util.*;

public class Graph_Traversal{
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

        System.out.println("===============BFS=======================");
        BFS_Traversal(adj,n,0);

        System.out.println();

        System.out.println("===============DFS=======================");
        DFS_Traversal(adj,n,0);

    }

    static void BFS_Traversal(ArrayList<ArrayList<Integer>> adj, int n, int start) {
        boolean[] visited=new boolean[n];

        Queue<Integer> queue=new LinkedList<>();

        visited[start]=true;
        queue.add(start);

        while(!queue.isEmpty()){
            
            int node=queue.poll();
            System.out.print(node+" ");

            for(int neighbour:adj.get(node)){
                if(!visited[neighbour]){
                    visited[neighbour]=true;
                    queue.add(neighbour);
                }
            }
        }
    }

    static void DFS_Traversal(ArrayList<ArrayList<Integer>> adj, int n, int start) {
        boolean[] visited=new boolean[n];

        Stack<Integer> stack=new Stack<>();

        stack.push(start);

        while(!stack.isEmpty()){
            int node=stack.pop();

            if(!visited[node]){
                visited[node]=true;
                System.out.println(node+" ");

                for(int neighbour:adj.get(node)){
                    if(!visited[neighbour]){
                        
                        stack.push(neighbour);
                    }
                }
            }

        }
    }
}