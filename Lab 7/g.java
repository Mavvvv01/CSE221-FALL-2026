import java.io.*;
import java.util.*;

public class g {
    static class Edge{
        int u;
        int v;
        int w;
        Edge(int u, int v, int w){
            this.u = u;
            this.v = v;
            this.w = w;
        }
    }
    public static void main(String[]args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int T = Integer.parseInt(br.readLine());

        for(int t = 0; t<T; t++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            Edge[]edges = new Edge[M];
            for(int i = 0; i<M; i++){
                st = new StringTokenizer(br.readLine());
                int u = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                int w = Integer.parseInt(st.nextToken());
                edges[i] = new Edge(u, v, w);
            }

            long[] dist = new long[N+1];
            Arrays.fill(dist, Long.MAX_VALUE);
            dist[1] = 0;

            for(int i = 1; i<=N-1; i++){
                boolean updated = false;

                for(int j = 0; j<M; j++){
                    Edge e = edges[j];
                    if(dist[e.u] != Long.MAX_VALUE && dist[e.u]+e.w<dist[e.v]){
                        dist[e.v] = dist[e.u] + e.w;
                        updated = true;
                    }
                }

                if(!updated){
                    break;
                }
            }
            pw.println(dist[N]);
        }
        br.close();
        pw.flush();
    }
    
}
