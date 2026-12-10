import java.util.*;
import java.io.*;

public class f{
    public static void main(String[]args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int N = Integer.parseInt(br.readLine());
        String[] words=  new String[N];
        boolean [] present = new boolean[26];

        for(int i = 0; i<N; i++){
            words[i] = br.readLine();
            for(int j = 0; j<words[i].length(); j++){
                present[words[i].charAt(j)-'a'] = true;
            }
        }

        ArrayList<Integer>[] arr = new ArrayList[26];
        for(int i = 0; i<26; i++){
            arr[i] = new ArrayList<>();
        }

        int[] inDegree = new int[26];


        for(int i = 0; i<N-1; i++){
            String w1 = words[i];
            String w2 = words[i+1];
            int len = Math.min(w1.length(), w2.length());
            boolean foundDiff = false;

            for(int j = 0; j<len; j++){
                if(w1.charAt(j)!=w2.charAt(j)){
                    int u = w1.charAt(j) - 'a';
                    int v = w2.charAt(j) - 'a';
                    arr[u].add(v);
                    inDegree[v]++;
                    foundDiff = true;
                    break;
                }
            }

            if(!foundDiff && w1.length()>w2.length()){
                pw.println(-1);
                br.close();
                pw.flush();
                return;
            }
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int totalChars = 0;

        for(int i = 0; i<26; i++){
            if(present[i]){
                totalChars++;
                if(inDegree[i] == 0){
                    pq.add(i);
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        while(!pq.isEmpty()){
            int u = pq.poll();
            sb.append((char)(u + 'a'));

            for(int v : arr[u]){
                inDegree[v]--;
                if(inDegree[v] == 0){
                    pq.add(v);
                }
            }
        }

        if(sb.length()<totalChars){
            pw.println(-1);
        }else{
            pw.println(sb);
        }

        br.close();
        pw.flush();
    }
}