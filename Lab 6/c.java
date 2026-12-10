import java.util.*;
import java.io.*;
public class c{
    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int N = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int x1 = Integer.parseInt(st.nextToken());
        int y1 = Integer.parseInt(st.nextToken());
        int x2 = Integer.parseInt(st.nextToken());
        int y2 = Integer.parseInt(st.nextToken());

        int[][] dist = new int[N+1][N+1];
        for(int i = 1; i<=N; i++){
            for(int j = 1; j<=N; j++){
                dist[i][j] = -1;
            }
        }

        int []dx = {-2,-2,-1,-1,1,1,2,2};
        int []dy = {-1,1,-2,2,-2,2,-1,1};

        Queue<Integer> qX = new ArrayDeque<>();
        Queue<Integer> qY = new ArrayDeque<>();

        dist[x1][y1] = 0;
        qX.add(x1);
        qY.add(y1);

        while(!qX.isEmpty()){
            int x = qX.poll();
            int y = qY.poll();

            if(x==x2 && y == y2){
                break;
            }
            for(int k = 0; k<8; k++){
                int nx = x+dx[k];
                int ny = y+dy[k];

                if(nx>=1 && nx<=N && ny>=1 && ny<=N && dist[nx][ny] == -1){
                    dist[nx][ny] = dist[x][y]+1;
                    qX.add(nx);
                    qY.add(ny);

                }
            }
        }
        pw.println(dist[x2][y2]);
        br.close();
        pw.flush();
    }
}