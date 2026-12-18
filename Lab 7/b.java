import java.io.*;
import java.util.*;

public class b {
    static class Edge{
        int to;
        int weight;
        Edge(int to, int weight){
            this.to = to;
            this.weight = weight;
        }
    }
    static class State implements Comparable<State>{
        int node;
        long dist;
        State(int node, long dist){
            this.node = node;
            this.dist = dist;
        }
        public int compareTo(State other){
            return Long.compare(this.dist, other.dist);
        }
    }

    static long[] dijkstra(int start, int N, ArrayList<Edge>[] arr){
        long[] dist = new long[N+1];
        Arrays.fill(dist,Long.MAX_VALUE);

        PriorityQueue<State> pq = new PriorityQueue<>();
        dist[start] = 0;
        pq.add(new State(start,0));

        while(!pq.isEmpty()){
            State curr = pq.poll();
            int u = curr.node;
            long d = curr.dist;

            if(d>dist[u]){
                continue;
            }

            for(Edge e: arr[u]){
                if(dist[u]+ e.weight<dist[e.to]){
                    dist[e.to] = dist[u] + e.weight;
                    pq.add(new State(e.to, dist[e.to]));
                }
            }
        }
        return dist;
    }

    public static void main(String[]args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int T = Integer.parseInt(st.nextToken());

        ArrayList<Edge> [] arr = new ArrayList[N+1];
        for(int i = 1; i<=N; i++){
            arr[i] = new ArrayList<>();
        }

        for(int i = 0 ; i<M; i++){
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            arr[u].add(new Edge(v,w));
        }

        long[] distA = dijkstra(S, N, arr);
        long[] distB = dijkstra(T, N, arr);

        long bestTime = Long.MAX_VALUE;
        int bestNode = -1;

        for(int i = 1; i<=N; i++){
            if(distA[i] !=Long.MAX_VALUE && distB[i]!=Long.MAX_VALUE){
                long meetTime = Math.max(distA[i], distB[i]);
                if(meetTime<bestTime){
                    bestTime = meetTime;
                    bestNode = i;
                }
            }
        }

        if(bestNode == -1){
            pw.println(-1);
        }else{
            pw.println(bestTime + " " + bestNode);
        }
        br.close();
        pw.flush();
    }
    
}
