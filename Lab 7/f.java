import java.io.*;
import java.util.*;

public class f {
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
        int S = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());

        ArrayList<Edge>[] arr = new ArrayList[N+1];
        for(int i = 1; i<=N; i++){
            arr[i] = new ArrayList<>();
        }

        for(int i = 0; i<M; i++){
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            arr[u].add(new Edge(v, w));
            arr[v].add(new Edge(u, w));
        }

        long[] dist1 = new long[N+1];
        long[] dist2 = new long[N+1];
        Arrays.fill(dist1, Long.MAX_VALUE);
        Arrays.fill(dist2, Long.MAX_VALUE);

        PriorityQueue<State> pq = new PriorityQueue<>();
        dist1[S] = 0;
        pq.add(new State(S, 0));

        while(!pq.isEmpty()){
            State curr = pq.poll();
            int u = curr.node;
            long d = curr.dist;

            if(d>dist2[u]){
                continue;
            }
            for(Edge e: arr[u]){
                long newDist = d+e.weight;

                if(newDist<dist1[e.to]){
                    dist2[e.to] = dist1[e.to];
                    dist1[e.to] = newDist;
                    pq.add(new State(e.to, newDist));
                }else if(newDist>dist1[e.to]&& newDist<dist2[e.to]){
                    dist2[e.to] = newDist;
                    pq.add(new State(e.to, newDist));
                }
            }
        }

        if(dist2[D] == Long.MAX_VALUE){
            pw.println(-1);
        }else{
            pw.println(dist2[D]);
        }
        br.close();
        pw.flush();
    }
    
}
