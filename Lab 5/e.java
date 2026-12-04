import java.util.*;
import java.io.*;

public class e{

    static ArrayList<Integer>[] arr;
    static boolean[] visited;
    static int[] subSize;
    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int R = Integer.parseInt(st.nextToken());

        arr = new ArrayList[N+1];
        visited = new boolean[N+1];
        subSize = new int[N+1];

        for(int i = 1;i<=N; i++){
            arr[i] = new ArrayList<>();
        }

        for(int i = 0;i<N-1; i++){
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }

        dfs(R);

        int Q = Integer.parseInt(br.readLine());
        for(int i = 0; i<Q;i++){
            int X = Integer.parseInt(br.readLine());
            pw.println(subSize[X]);
        }

        br.close();
        pw.flush();
    }

    static void dfs(int u){
        visited[u] = true;
        subSize [u] = 1;
        for(int v: arr[u]){
            if(!visited[v]){
                dfs(v);
                subSize[u] += subSize[v];
            }
        }
    }
        

}