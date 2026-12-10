import java.util.*;
import java.io.*;

public class e{
    public static void main(String[]args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int Q = Integer.parseInt(st.nextToken());

        ArrayList<Integer> [] arr = new ArrayList[N+1];
        for(int i = 1; i<=N; i++){
            arr[i] = new ArrayList<>();
        }
        
        for(int i = 0; i<M; i++){
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }

        int[] dist  = new int[N+1];
        Arrays.fill(dist, -1);

        Queue<Integer> q = new ArrayDeque<>();

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i<S; i++){
            int src = Integer.parseInt(st.nextToken());
            if(dist[src] == -1){
                dist[src] = 0;
                q.add(src);
            }
        }

        while(!q.isEmpty()){
            int u = q.poll();
            for(int v: arr[u]){
                if(dist[v] == -1){
                    dist[v] = dist[u] + 1;
                    q.add(v);
                }
            }
        }

        st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();
        for(int i  = 0; i<Q; i++){
            int dest = Integer.parseInt(st.nextToken());
            sb.append(dist[dest]).append(' ');
        }
        pw.println(sb);

        br.close();
        pw.flush();
    }
}