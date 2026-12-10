import java.util.*;
import java.io.*;

public class b{
    public static void main(String[]args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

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
        
        int[] color = new int[N+1];
        Queue<Integer> q = new ArrayDeque<>();
        int ans = 0;

        for(int i = 1; i<=N; i++){
            if(color[i] == 0){
                int team1 = 0;
                int team2 = 0;

                color[i] = 1;
                team1++;
                q.add(i);

                while(!q.isEmpty()){
                    int u = q.poll();
                    for(int v: arr[u]){
                        if(color[v] == 0){
                            if(color[u] == 1){
                                color[v] = 2;
                                team2++;
                            }else{
                                color[v] = 1;
                                team1++;
                            }
                            q.add(v);
                        }
                    }
                }
                ans +=Math.max(team1,team2);
            }
        }
        pw.println(ans);
        br.close();
        pw.flush();
    }
}