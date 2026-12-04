import java.util.*;
import java.io.*;

public class g{
    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] arr = new ArrayList[N+1];
        for(int i = 1; i<=N;i++){
            arr[i] = new ArrayList<>();
        }

        int[] inDegree = new int[N+1];

        for(int i = 0; i<M; i++){
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            arr[u].add(v);
            inDegree[v]++;
        }

        Queue<Integer> q = new ArrayDeque<>();
        for(int i = 1; i<=N; i++){
            if(inDegree[i] == 0){
                q.add(i);
            }
        }

        int count = 0;
        while(!q.isEmpty()){
            int u = q.poll();
            count++;
            for(int v: arr[u]){
                inDegree[v]--;
                if(inDegree[v]==0){
                    q.add(v);
                }
            }
        }
        if(count<N){
            pw.println("YES");
        }else{
            pw.println("NO");
        }

        
        br.close();
        pw.flush();
    }

}