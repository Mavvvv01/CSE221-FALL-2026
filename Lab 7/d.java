import java.io.*;
import java.util.*;

public class d {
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

        int[] w = new int[N+1];
        st = new StringTokenizer(br.readLine());
        for(int i = 1; i<=N; i++){
            w[i] = Integer.parseInt(st.nextToken());
        }

        ArrayList<Integer>[] arr = new ArrayList[N+1];
        for(int i = 1; i<=N; i++){
            arr[i] = new ArrayList<>();
        }

        for(int i = 0; i<M; i++){
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
        }

        long[] dist = new long[N+1];
        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<State> pq = new PriorityQueue<>();
        dist[S] = w[S];
        pq.add(new State(S, w[S]));

        while(!pq.isEmpty()){
            State curr = pq.poll();
            int u = curr.node;
            long d = curr.dist;
            if(d>dist[u]){
                continue;
            }
            if(u==D){
                break;
            }
            for(int v: arr[u]){
                if(dist[u]+w[v]<dist[v]){
                    dist[v] = dist[u] + w[v];
                    pq.add(new State(v, dist[v]));
                }
            }
        }
        if(dist[D] == Long.MAX_VALUE){
            pw.println(-1);
        }else{
            pw.println(dist[D]);
        }
        br.close();
        pw.flush();
    }
    
}
