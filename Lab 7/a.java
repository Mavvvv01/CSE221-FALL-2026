import java.io.*;
import java.util.*;
public class a{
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


    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());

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

        long[] dist = new long[N+1];
        Arrays.fill(dist, Long.MAX_VALUE);
        int[] parent = new int[N+1];
        Arrays.fill(parent, -1);

        PriorityQueue<State> pq = new PriorityQueue<>();
        dist[S] = 0;
        pq.add(new State(S, 0));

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

            for(Edge e: arr[u]){
                if(dist[u] + e.weight <dist[e.to]){
                    dist[e.to] = dist[u] + e.weight;
                    parent[e.to] = u;
                    pq.add(new State(e.to, dist[e.to]));
                }
            }
        }

        if(dist[D] == Long.MAX_VALUE){
            pw.println(-1);
        }else{
            pw.println(dist[D]);

            ArrayList<Integer> path = new ArrayList<>();
            for(int curr = D; curr!=-1; curr = parent[curr]){
                path.add(curr);
            }
            Collections.reverse(path);

            StringBuilder sb = new StringBuilder();
            for(int node: path){
                sb.append(node).append(' ');
            }
            pw.println(sb);
        }
        br.close();
        pw.flush();

    }
}