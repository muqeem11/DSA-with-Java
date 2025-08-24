package graph;
import java.util.*;
// breath first traversal
// traversal in level wise

public class GraphtraversalBFS {
    static class Edge{
        int src ;
        int dest;
        int wt;
        public Edge(int s,int d, int w){
            this.src=s;
            this.dest=d;
            this.wt=w;
        }
    }
    // connected component \s
    public static void BFSs(ArrayList<Edge> []graph){
        boolean vist[]=new boolean[graph.length];
        for(int i=0; i< graph.length;i++){
            if(!vist[i]){
                BfSutil(graph, vist);
            }
        }

    }
    public static void BfSutil(ArrayList<Edge> []graph, boolean vist[]){

        //// time comlexity of this BFS =O(V+E)
        Queue<Integer> q=new LinkedList<>();
       
        q.add(0);// source -> 0
        while(!q.isEmpty()){
            int curr= q.remove();
            if(!vist[curr]){
                System.out.print(curr+ " ");
                vist[curr]=true;
                for(int i=0; i<graph[curr].size();i++){
                     Edge e=graph[curr].get(i);
                     q.add(e.dest);
                }
            }

        }

    }
    // traversal of graph using BFS technique.
    public static void BfS(ArrayList<Edge> []graph){

        //// time comlexity of this BFS =O(V+E)
        Queue<Integer> q=new LinkedList<>();
        boolean vist[]=new boolean[graph.length];
        q.add(0);// source -> 0
        while(!q.isEmpty()){
            int curr= q.remove();
            if(!vist[curr]){
                System.out.print(curr+ " ");
                vist[curr]=true;
                for(int i=0; i<graph[curr].size();i++){
                     Edge e=graph[curr].get(i);
                     q.add(e.dest);
                }
            }

        }

    }
    @SuppressWarnings("unchecked")
    public static void main(String[] args ){
        int v=7;
        ArrayList<Edge> []graph=new ArrayList[v];
        createGraph(graph);
      //  BfS(graph);
      BFSs(graph);
         
        
    }
    static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0; i<graph.length;i++){
            graph[i]=new ArrayList<>();
        }
        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));

        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));
        

        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));
        
        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));

        graph[5].add(new Edge(1, 3, 1));
        graph[5].add(new Edge(1, 4, 1));
        graph[5].add(new Edge(1, 6, 1));

        graph[6].add(new Edge(6, 5, 1));

    }
    
}
