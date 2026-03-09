import java.util.*;
public class checkingAllNodesAreReachableFromNode {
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

        boolean[] visisted=new boolean[n];
        boolean is_reachble=BFS(adj,0,visisted);
        System.out.println(is_reachble? "connected":"not connected");

    }

    static boolean BFS(ArrayList<ArrayList<Integer>> adj, int start, boolean[] visisted) {
        

        Queue<Integer> queue=new LinkedList<>();
        visisted[start]=true;

        queue.add(start);
        
        while(!queue.isEmpty()){ 

            int node=queue.poll();

            for(int neighbour:adj.get(node)){
                if(!visisted[neighbour]){
                    visisted[neighbour]=true;
                    queue.add(neighbour);
                }
            }
        }

        for(int i=0;i<visisted.length;i++){
            if(!visisted[i]){
                return false;
            }
        }
        return true;
    }
}
