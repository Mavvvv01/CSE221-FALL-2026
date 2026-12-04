import java.util.*;
import java.io.*;

public class a{
    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] arr = new ArrayList[N+1];
        for(int i = 1; i<=N; i++){
            arr[i] = new ArrayList<Integer>();
        }

        for(int i = 0; i<M; i++){
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
            arr[v].add(u);
        }

        boolean [] visited = new boolean[N+1];
        visited[1] = true;

        Queue<Integer> q = new ArrayDeque<>();

        q.add(1);

        while(!q.isEmpty()){
            int u = q.poll();
            pw.print(u + " ");
            for(int v : arr[u]){
                if(!visited[v]){
                    visited[v] = true;
                    q.add(v);
                }
            }
        }

        br.close();
        pw.flush();
    }

}