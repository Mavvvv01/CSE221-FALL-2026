import java.util.*;
import java.io.*;

public class b{

    static ArrayList<Integer>[] arr;
    static boolean[] visited;
    static StringBuilder sb = new StringBuilder();
    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        arr = new ArrayList[N+1];
        visited = new boolean[N+1];

        for(int i = 1;i<=N; i++){
            arr[i] = new ArrayList<>();
        }

        StringTokenizer st1 = new StringTokenizer(br.readLine());
        StringTokenizer st2 = new StringTokenizer(br.readLine());

        for(int i = 0; i<M; i++){
            int u = Integer.parseInt(st1.nextToken());
            int v = Integer.parseInt(st2.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }

        dfs(1);
        pw.println(sb);

        br.close();
        pw.flush();
    }




    static void dfs(int u){
        visited[u] = true;
        sb.append(u).append(' ');

        for(int v: arr[u]){
            if (!visited[v]){
                dfs(v);
            }
        }
    }

}