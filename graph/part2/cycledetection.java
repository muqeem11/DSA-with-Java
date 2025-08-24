package graph.part2;

import java.util.ArrayList;

public class cycledetection {
    static class Edge{

        int src;
        int dest;
        public Edge(int s, int d){
            this.src=s;
            this.dest=d;

        }
    }
    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i =0; i< graph.length;i++){
            graph[i]=new ArrayList<>();
        }
        graph[0].add(new Edge(0 ,1));
        graph[0].add(new Edge(0 ,2));
        graph[0].add(new Edge(0 ,3));

        graph[1].add(new Edge(1 ,0));
        graph[1].add(new Edge(1 ,2));

        graph[2].add(new Edge( 2,0));
        graph[2].add(new Edge(2 ,1));

        graph[3].add(new Edge( 3,0));
        graph[3].add(new Edge( 3,4));

        graph[4].add(new Edge( 4,3));
    }
    // O(V+E) 
    public static boolean  cycleDetection( ArrayList<Edge> graph[]){
        boolean vist[]=new boolean[graph.length];
        for(int i=0; i< graph.length;i++){
            if(!vist[i]){
                if(cycleDetectionUtil(graph, vist, i, -1)){ 
                    return true;
                    // cycle exists in one of the part
                }
            }
        }
        return false;
    }
    public static boolean cycleDetectionUtil(ArrayList<Edge> graph[], boolean vist[], int curr, int parent ){
        vist[curr]=true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            // case 3
            if(!vist[e.dest] ){
                if(cycleDetectionUtil(graph, vist, e.dest, curr))
                return true;

            }
            // case 1
             else if(vist[e.dest] && e.dest!=parent){
                return true ;

            }
            // case 2->  do nothing 
            // if(vist[e.dest]){
            //     continue;
            // }
          
        }
        return false;

        

    }
    @SuppressWarnings("unchecked")
    public static void main(String args[]){

        /*                 1----0-----3
                            \  |      |
                               2      4
         */       
         int v=5;
        ArrayList<Edge> graph[]=new ArrayList[v];
        createGraph(graph);
        System.out.println(cycleDetection(graph));
    }
    
}
