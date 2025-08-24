package graph;

import java.util.ArrayList;


// graphntrversal using DFS //
// keep going to the first neighbor

public class GraphTraversalDFS {
    static class Edge{
        int src;
        int dest;
        int wt;
    public Edge(int s, int d, int w)
    {
        this.dest=d;
        this.src=s;
        this.wt=w;
    
    }
    }
    public static void createGraph(ArrayList<Edge>[] graph){
        for(int i=0;i<graph.length;i++){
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
    // connected components graph
    public static void DFSc(ArrayList<Edge>[]graph ){
        boolean vist[]=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!vist[i]){
                DFSutil(graph, i, vist);
            }
        }
    }
    public static void DFSutil (ArrayList<Edge>[]graph,int curr, boolean vist[]){
        // visted node 
        System.out.print(curr+ " ");
        vist[curr]=true;
        for(int i=0; i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(!vist[e.dest]){
              DFS(graph, e.dest, vist);
            }
        }

    }

    
   

    // graph traversal DFS 
    public static void DFS(ArrayList<Edge>[]graph,int curr, boolean vist[]){
        // visted node 
        System.out.print(curr+ " ");
        vist[curr]=true;
        for(int i=0; i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(!vist[e.dest]){
              DFS(graph, e.dest, vist);
            }
        }

    }
    @SuppressWarnings("unchecked")
    public static void main(String args[]){
        int v=7;
        ArrayList<Edge> graph[]=new ArrayList[v];
        createGraph(graph);
      //  DFS(graph, 0,new boolean[v]);
         DFSc(graph);

    }
    
}
