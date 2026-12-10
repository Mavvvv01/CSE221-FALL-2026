import java.util.*;
import java.io.*;

public class d{
    static ArrayList<Integer>[] arr;
    static int [] dist;
    static int N;
    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        N = Integer.parseInt(br.readLine());
        arr = new ArrayList[N+1];

        for(int i = 1; i<=N; i++){
            arr[i] = new ArrayList<>();
        }

        for(int i = 0; i<N-1; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }

        int A = bfs(1);
        int B = bfs(A);

        pw.println(dist[B]);

        pw.println(A + " " + B);
        br.close();
        pw.flush();


    }

    static int bfs(int start){
        dist  = new int[N+1];
        Arrays.fill(dist,-1);

        Queue <Integer> q = new ArrayDeque<>();
        dist[start] = 0;
        q.add(start);

        int farthest = start;

        while(!q.isEmpty()){
            int u = q.poll();
            farthest = u;
            for(int v: arr[u]){
                if(dist[v] == -1){
                    dist[v] = dist[u]+1;
                    q.add(v);
                }
            }
        }
        return farthest;
    }
}