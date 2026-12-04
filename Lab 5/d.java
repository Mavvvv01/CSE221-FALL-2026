import java.util.*;
import java.io.*;

public class d{
    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] arr = new ArrayList[N+1];
        for(int i = 1; i<=N; i++){
            arr[i] = new ArrayList<Integer>();
        }
        
        
        for(int i = 0; i<M; i++){
            StringTokenizer st1 = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st1.nextToken());
            int v = Integer.parseInt(st1.nextToken());
            arr[u].add(v);
        }

        //S to K

        int [] dist1 = new int[N+1];
        int [] par1 = new int[N+1];
        for(int i = 1; i<=N; i++){
            dist1[i] = -1;
        }

        Queue<Integer> q1 = new ArrayDeque<>();
        dist1[s] = 0;
        q1.add(s);

        while(!q1.isEmpty()){
            int u = q1.poll();
            if(u==k){
                break;
            }
            for(int v: arr[u]){
                if(dist1[v]==-1){
                    dist1[v] = dist1[u]+1;
                    q1.add(v);
                    par1[v] = u;
                }
            }
        }

        //K to D

        int [] dist2 = new int[N+1];
        int[] par2 = new int[N+1];
        for(int i = 1; i<=N; i++){
            dist2[i] = -1;
        }

        Queue<Integer> q2 = new ArrayDeque<>();
        dist2[k] = 0;
        q2.add(k);

        while(!q2.isEmpty()){
            int u = q2.poll();
            if(u==d){
                break;
            }
            for(int v : arr[u]){
                if(dist2[v]==-1){
                    dist2[v] = dist2[u] + 1;
                    q2.add(v);
                    par2[v] = u; 
                }
            }
        }

        if(dist1[k] ==-1 || dist2[d] == -1){
            pw.println(-1);
        }else{
            pw.println(dist1[k] + dist2[d]);

            ArrayList<Integer> one = new ArrayList<>();
            int curr = k;
            while(curr!=0){
                one.add(curr);
                if(curr==s){
                    break;
                }
                curr = par1[curr];
            }
            Collections.reverse(one);

            ArrayList<Integer> two = new ArrayList<>();
            curr = d;
            while(curr!=0){
                two.add(curr);
                if(curr == k){
                    break;
                }
                curr = par2[curr];
            }
            Collections.reverse(two);

            StringBuilder sb = new StringBuilder();
            for(int h: one){
                sb.append(h).append(' ');
            }
            for(int i = 1; i<two.size(); i++){
                sb.append(two.get(i)).append(' ');
            }
            pw.println(sb);
            
        }

        br.close();
        pw.flush();
    }

}
