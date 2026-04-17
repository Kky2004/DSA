
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;

public class graph2 {

    static class Edge{
        int src;
        int dest;
        int weight;

        public Edge(int s,int d,int w){
            this.src=s;
            this.dest=d;
            this.weight=w;
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph){
        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));

        graph[1].add(new Edge(1, 3, 7));
        graph[1].add(new Edge(1, 2, 1));


        graph[2].add(new Edge(2, 4, 3));


        graph[3].add(new Edge(3, 5, 1));

        graph[4].add(new Edge(4, 5, 5));
        graph[4].add(new Edge(4, 3, 2));


        // graph[5].add(new Edge(5, 0, 1));
        // graph[5].add(new Edge(5, 2, 1));

        // graph[6].add(new Edge(6, 5, 1));
        // graph[6].add(new Edge(6, 4, 1));
    }

    public static void createGraph2(ArrayList<Edge> graph){

        graph.add(new Edge(0, 1, 2));
        graph.add(new Edge(0, 2, 4));

        graph.add(new Edge(1, 3, 7));
        graph.add(new Edge(1, 2, 1));


        graph.add(new Edge(2, 4, 3));


        graph.add(new Edge(3, 5, 1));

        graph.add(new Edge(4, 5, 5));
        graph.add(new Edge(4, 3, 2));
    }

    // bfs search
    public static void bfs(ArrayList<Edge>[] graph){
        boolean[] vis=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                bfsutil(graph,vis);
            }
        }
    }
    public static void bfsutil(ArrayList<Edge>[] graph, boolean[] vis){
        Queue<Integer> q=new LinkedList<>();
        q.add(0);

       while(!q.isEmpty()){
        int curr=q.remove();
        if(!vis[curr]){
            System.err.print(curr);
            vis[curr]=true;

            for(int i=0;i<graph[curr].size();i++){
                Edge e=graph[curr].get(i);
                q.add(e.dest);
            }
        }
       }
    }

    //dfs
    public static void dfs(ArrayList<Edge>[] graph){
        boolean[] vis=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                dfsutil(graph,i,vis);
            }
        }
    }
    public static void dfsutil(ArrayList<Edge>[] graph,int curr,boolean vis[]){
        //visit
        System.err.print(curr);
        vis[curr]=true;

        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(!vis[e.dest]){
                dfsutil(graph, e.dest, vis);
            }
        }
    }

    //has path
    public static boolean hasPath(ArrayList<Edge>[] graph, int src,int dest,boolean[] vis){
        if(src==dest){
            return true;
        }

        vis[src]=true;
        for(int i=0;i<graph[src].size();i++){
            Edge e=graph[src].get(i);
            //e.dest=neighbour
            if(!vis[e.dest] && hasPath(graph, e.dest, dest, vis)){
                return true;
            }

        }
        return false;
    }

    //detect cycle
    public static boolean detectcycle(ArrayList<Edge>[] graph){
        boolean[] vis=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                if(detectcycleutil(graph,vis,i,-1)){
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean detectcycleutil(ArrayList<Edge>[] graph,boolean[] vis,int curr,int par){
        vis[curr]=true;

        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            //case-3
            if(!vis[e.dest]){
                if(detectcycleutil(graph,vis,e.dest,curr)){
                    return true;
                }
            }else if(vis[e.dest] && e.dest!=par){
                return true;
            }
        }
        return false;
    }


    // cycle detection in directed graph
    public static boolean iscycle(ArrayList<Edge>[] graph){
        boolean[] vis=new boolean[graph.length];
        boolean[] stack=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
              if(iscycleutil(graph,i,vis,stack)){
                 return true;
               }
            }
        }
        return false;
    }

    public static boolean iscycleutil(ArrayList<Edge>[] graph,int curr,boolean[] vis,boolean[] stack){
        vis[curr]=true;
        stack[curr]=true;

        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(stack[e.dest]==true){
                return true;
            }

            if(!vis[e.dest] && iscycleutil(graph, e.dest, vis, stack)){
                return true;
            }
        }
        stack[curr]=false;
        return false;

    }

    //topological sorting
    public static void topsort(ArrayList<Edge>[] graph){
        boolean[] vis=new boolean[graph.length];
        Stack<Integer> s=new Stack<>();

        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                topsortutil(graph,i,vis,s);
            }
        }

        while(!s.isEmpty()){
            System.err.println(s.pop());
        }
    }

    public static void topsortutil(ArrayList<Edge>[] graph,int curr,boolean[] vis,Stack<Integer> s){
        vis[curr]=true;

        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(!vis[e.dest]){
                topsortutil(graph, e.dest, vis, s);
            }
        }
        s.push(curr);
    }

    //has path
    public static void printpath(ArrayList<Edge>[] graph,int src,int dest,String path){
        if(src==dest){
            System.err.println(path+dest);
            return;
        }

        for(int i=0;i<graph[src].size();i++){
            Edge e=graph[src].get(i);
            printpath(graph, e.dest, dest, path+src);
        }
    }

    static class pair implements Comparable<pair>{
        int n;
        int path;

        public pair(int n,int path){
            this.n=n;
            this.path=path;
        }

        @Override
        public int compareTo(pair p2){
            return this.path-p2.path;

        }
    }

    public static void dijkstra(ArrayList<Edge>[] graph,int src){
        int[] dist=new int[graph.length];
        for(int i=0;i<dist.length;i++){
            if(src!=i){
                dist[i]=Integer.MAX_VALUE;
            }
        }

        PriorityQueue<pair> pq=new PriorityQueue<>();
        pq.add(new pair(src, 0));

        boolean[] vis=new boolean[graph.length];

        while(!pq.isEmpty()){
            pair curr=pq.remove();
            if(!vis[curr.n]){
                vis[curr.n]=true;
                for(int i=0;i<graph[curr.n].size();i++){
                    Edge e =graph[curr.n].get(i);
                    int u=e.src;
                    int v=e.dest;
                    int wt=e.weight;

                    if(dist[u]+wt<dist[v]){
                        dist[v]=dist[u]+wt;
                        pq.add(new pair(v, dist[v]));
                    }
                }
            }
        }

        for(int i=0;i<dist.length;i++){
            System.out.print(dist[i]+" ");
        }
        System.out.println("");
    }

    //bellmenford algorithm
    public static void bellmenford(ArrayList<Edge> graph, int src, int V){
        int[] dist = new int[V];
        for(int i=0;i<dist.length;i++){
            if(i!=src){
                dist[i]=Integer.MAX_VALUE;
            }
        }

        for(int i=0;i<V-1;i++){
            //edges
            for(int j=0;j<graph.size();j++){
                Edge e=graph.get(j);
                int u=e.src;
                int v=e.dest;
                int wt=e.weight;

                //relaxation
                if(dist[u]!=Integer.MAX_VALUE && dist[u]+wt<dist[v]){
                    dist[v]=dist[u]+wt;
                }
            }
        }

        for(int i=0;i<dist.length;i++){
            System.out.print(dist[i]+" ");
        }

    }

    public static void main(String[] args) {
        /*
             1-----3
             /     | \
            0      |  5--6
            \      |  /
             2-----4
         */
 
         int v=6;
         ArrayList<Edge>[] graph=new ArrayList[v];
         ArrayList<Edge> graph2=new ArrayList<>();
         createGraph(graph);
        //  bfs(graph);
        //  dfs(graph);
        //  System.err.println(hasPath(graph, 0, 5, new boolean[v]));
        //  System.out.println(iscycle(graph));
        //  topsort(graph);

        // int src=5,dest=1;
        // printpath(graph, src, dest, "");
        dijkstra(graph, 0);
    }
    
}
