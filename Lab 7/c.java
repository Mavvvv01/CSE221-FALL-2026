import java.io.*;
import java.util.*;

public class c {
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

    public static void main(String[]args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());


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
            arr[v].add(new Edge(u,w));
        }

        long[] dist = new long[N+1];
        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<State> pq = new PriorityQueue<>();
        dist[1] = 0;
        pq.add(new State(1, 0));

        while(!pq.isEmpty()){
            State curr = pq.poll();
            int u = curr.node;
            long d = curr.dist;

            if(d>dist[u]){
                continue;
            }
            for(Edge e: arr[u]){
                long newDanger = Math.max(dist[u], e.weight);
                if(newDanger<dist[e.to]){
                    dist[e.to] = newDanger;
                    pq.add(new State(e.to, newDanger));
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 1; i<=N; i++){
            if(dist[i] == Long.MAX_VALUE){
                sb.append(-1).append(' ');
            }else{
                sb.append(dist[i]).append(' ');
            }
        }
        pw.println(sb);
        br.close();
        pw.flush();
    }
    
}
