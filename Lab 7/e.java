import java.io.*;
import java.util.*;

public class e {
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
        int lastParity;
        long dist;
        State(int node, int lastParity, long dist){
            this.lastParity = lastParity;
            this.node = node;
            this.dist = dist;
        }
        public int compareTo(State other){
            return Long.compare(this.dist, other.dist);
        }
    }

    public static void main(String[]args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] uArr = new int[M];
        int[] vArr = new int[M];
        int[] wArr = new int[M];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i<M; i++){
            uArr[i] = Integer.parseInt(st.nextToken());
        }
        
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i<M; i++){
            vArr[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i<M; i++){
            wArr[i] = Integer.parseInt(st.nextToken());
        }

        ArrayList<Edge>[] arr = new ArrayList[N+1];
        for(int i = 1; i<=N; i++){
            arr[i] = new ArrayList<>();
        }
        for(int i = 0; i<M; i++){
            arr[uArr[i]].add(new Edge(vArr[i], wArr[i]));
        }

        long[][] dist = new long[N+1][2];
        for(int i =1 ; i<=N; i++){
            dist[i][0] = Long.MAX_VALUE;
            dist[i][1] = Long.MAX_VALUE;
        }

        PriorityQueue<State> pq = new PriorityQueue<>();
        dist[1][0] = 0;
        dist[1][1] = 0;
        pq.add(new State(1, 0, 0));
        pq.add(new State(1, 1, 0));

        while(!pq.isEmpty()){
            State curr = pq.poll();
            int u = curr.node;
            int lastParity = curr.lastParity;
            long d = curr.dist;

            if(d>dist[u][lastParity]){
                continue;
            }
            if(u==N){
                break;
            }

            for(Edge e: arr[u]){
                int edgeParity = e.weight%2;

                if(edgeParity==lastParity){
                    continue;
                }

                if(dist[u][lastParity] + e.weight <dist[e.to][edgeParity]){
                    dist[e.to][edgeParity] =dist[u][lastParity] + e.weight;
                    pq.add(new State(e.to, edgeParity, dist[e.to][edgeParity]));
                }
            }
        }

        long ans = Math.min(dist[N][0],dist[N][1]);
        if(ans==Long.MAX_VALUE){
            pw.println(-1);
        }else{
            pw.println(ans);
        }
       
        br.close();
        pw.flush();
    }
    
}
