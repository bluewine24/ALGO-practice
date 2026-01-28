package solved;

import java.io.*;
import java.util.*;


public class p1113 {

    static boolean[][] visited;
    static int[][] mat;
    static int[][] dir = {{1,0},{-1,0},{0,1},{0,-1}};
    static int N, M;
    static int max;

//    static int DFS(int r, int c){
//        visited[r][c] = true;
//        int curmax = 0;
//
//        for (int k = 0; k<4; k++){
//            int nr = r+dir[k][0];
//            int nc = c+dir[k][1];
//
//            if (!inBounds(nr,nc)) continue;
//            if (visited[nr][nc]) continue;
//
//            if (mat[nr][nc] == 0) continue;
//
//
//            curmax = DFS(nr,nc);
//
//            if (curmax > max){
//                max = curmax;
//            }
//
//        }
//    }

    static boolean inBounds(int r, int c){
        return 0<=r && r<(N+2) && 0<=c && c<(M+2);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        mat = new int[N+2][M+2];
        for (int r = 1; r<N+1; r++) {
            String line = br.readLine();
            for (int c = 1; c<M+1; c++) {
                mat[r][c] = line.charAt(c-1)-'0';
            }
        }

        visited = new boolean[N+2][M+2];
        max = 0;




    }
}
