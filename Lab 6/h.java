import java.io.*;
import java.util.*;

public class h{
    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int S = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        int n = Integer.parseInt(br.readLine());
        boolean[]forbidden = new boolean[10000];
        for(int i = 0; i<n; i++){
            int bad = Integer.parseInt(br.readLine());
            forbidden[bad] = true;
        }

        int[] dist = new int[10000];
        Arrays.fill(dist, -1);

        int [] pow10 = {1, 10, 100, 1000};
        Queue<Integer> q = new ArrayDeque<>();
        dist[S] = 0;
        q.add(S);

        while(!q.isEmpty()){
            int u = q.poll();
            if(u==C){
                break;
            }

            for(int i = 0; i<4; i++){
                int digit = (u/pow10[i] %10);
                int base = u-digit*pow10[i];

                int up = base+((digit+1)%10) * pow10[i];
                int down = base + ((digit+9)%10)*pow10[i];

                if(!forbidden[up] && dist[up] == -1){
                    dist[up] = dist[u] + 1;
                    q.add(up);
                }
                if(!forbidden[down] && dist[down] == -1){
                    dist[down] = dist[u] + 1;
                    q.add(down);
                }
            }
        }

        pw.println(dist[C]);
        br.close();
        pw.flush();
    }
}