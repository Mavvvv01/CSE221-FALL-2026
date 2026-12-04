import java.util.*;
import java.io.*;

public class c{
    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] arr = new ArrayList[N+1];
        for(int i = 1; i<=N; i++){
            arr[i] = new ArrayList<Integer>();
        }
        if(M>0){
            StringTokenizer st1 = new StringTokenizer(br.readLine());
            StringTokenizer st2 = new StringTokenizer(br.readLine());
            for(int i = 0; i<M; i++){
                int u = Integer.parseInt(st1.nextToken());
                int v = Integer.parseInt(st2.nextToken());
                arr[u].add(v);
                arr[v].add(u);
            }
        }

        for(int i = 1; i<=N; i++){
            Collections.sort(arr[i]);
        }

        int [] distance = new int[N+1];
        int [] parent = new int[N+1];
        for(int i = 0; i<=N; i++){
            distance[i] = -1;
        }
        
        Queue<Integer> q = new ArrayDeque<>();
        distance[S] = 0;
        q.add(S);

        while(!q.isEmpty()){
            int u = q.poll();
            if(u==D){
                break;
            }
            for(int v : arr[u]){
                if(distance[v]== -1){
                    distance[v] = distance[u] + 1;
                    parent[v] = u;
                    q.add(v);
                }
            }
        }

        if(distance[D]==-1){
            pw.println(-1);
        }else{
            pw.println(distance[D]);
            ArrayList<Integer> path = new ArrayList<>();
            int curr = D;
            while(curr!=0){
                path.add(curr);
                if(curr==S){
                    break;
                }
                curr = parent[curr];

            }
            Collections.reverse(path);

            StringBuilder sb = new StringBuilder();
            for(int v : path){
                sb.append(v).append(' ');
            }
            pw.println(sb);

        }

        br.close();
        pw.flush();
    }

}