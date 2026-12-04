import java.util.*;
import java.io.*;

public class h{
    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int R = Integer.parseInt(st.nextToken());
        int H = Integer.parseInt(st.nextToken());

        char[][]grid = new char[R][H];

        for(int i = 0; i<R; i++){
            String line = br.readLine();
            for(int j = 0; j<H; j++){
                grid[i][j] = line.charAt(j);
            }
        }

        boolean [][] visited = new boolean [R][H];
        int [] dr = {-1, 1, 0, 0};
        int [] dc = {0, 0, -1, 1};

        Queue<Integer> qR = new ArrayDeque<>();
        Queue<Integer> qC = new ArrayDeque<>();
        int max = 0;

        for(int i = 0; i<R; i++){
            for(int j = 0; j<H; j++){
                if(grid[i][j] != '#' && !visited[i][j]){
                    int current = 0;
                    visited[i][j] = true;
                    qR.add(i);
                    qC.add(j);

                    while(!qR.isEmpty()){
                        int r = qR.poll();
                        int c = qC.poll();

                        if(grid[r][c] == 'D'){
                            current++;
                        }
                        for(int k = 0; k<4; k++){
                            int nr = r + dr[k];
                            int nc = c + dc[k];

                            if(nr>=0 && nr<R && nc>=0 && nc<H && !visited[nr][nc] && grid[nr][nc]!='#'){
                                visited[nr][nc] = true;
                                qR.add(nr);
                                qC.add(nc);
                            }
                        }
                    }
                    max = Math.max(max,current);
                }
            }
        }
        pw.println(max);
        br.close();
        pw.flush();
    }

}