import java.io.*;
import java.util.*;

public class g{
    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer (br.readLine());

        int N = Integer.parseInt(st.nextToken());
        String A = st.nextToken();
        String B = st.nextToken();

        ArrayList<Integer> [] arr = new ArrayList[26];
        for(int i = 0; i<26; i++){
            arr[i] = new ArrayList<>();
        }

        for(int i = 0; i<N; i++){
            String w = br.readLine();
            int first = w.charAt(0) - 'A';
            int last = w.charAt(w.length()-1) - 'A';
            arr[first].add(last);
        }

        if(A.equals(B)){
            pw.println("YES");
            br.close();
            pw.flush();
            return;
        }

        int start = A.charAt(A.length()-1) - 'A';
        int target = B.charAt(0) - 'A';

        boolean[] visited = new boolean[26];
        Queue<Integer> q = new ArrayDeque<>();
        visited[start] = true;
        q.add(start);

        while(!q.isEmpty()){
            int u = q.poll();
            for(int v : arr[u]){
                if(!visited[v]){
                    visited[v] = true;
                    q.add(v);
                }
            }
        }
        if(visited[target]){
            pw.println("YES");
        }else{
            pw.println("NO");
        }
        br.close();
        pw.flush();
    }
}