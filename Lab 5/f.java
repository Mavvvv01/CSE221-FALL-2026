import java.util.*;
import java.io.*;

public class f{
    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int Q = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] arr = new ArrayList[N+1];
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

        int group [] = new int[N+1];
        int id = 0;
        Queue<Integer> q = new ArrayDeque<>();

        for(int i = 1; i<=N; i++){
            if(group[i]== 0){
                id++;
                group[i] = id;
                q.add(i);

                while(!q.isEmpty()){
                    int u = q.poll();
                    for(int v :arr[u]){
                        if(group[v]==0){
                            group[v] = id;
                            q.add(v);
                        }
                    }
                }
            }
        }

        for(int i = 0; i<Q; i++){
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            if(group[x] == group [y]){
                pw.println("YES");
            }else{
                pw.println("NO");
            }
        }

        br.close();
        pw.flush();
    }

}