package solved;

import java.io.*;
import java.util.*;

public class p17143 {

    public int[] move(int R, int C, int r, int c, int s, int d){
        int[] pos = {r,c};
        switch (d){
            case 1:
                int ini = (r-s)%R;
                if (ini<0) {
                    pos[0] = -ini;
                }
                return pos;
            case 2:
                int cycle = 2*R-2;
                ini = (r+s)%cycle;
                if (ini>=R) {
                    pos[0] = 2*R-ini-2;
                }
                return pos;
            case 3:
                ini = (c-s)%C;
                if (ini<0) {
                    pos[1] = -ini;
                }
                return pos;
            case 4:
                cycle = 2*C-2;
                ini = (c+s)%cycle;
                if (ini>=C) {
                    pos[1] = 2 * C - ini - 2;
                }
                return pos;
            default:
                return pos;
        }
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int R = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[][] sharks = new int[M+1][5];
        for (int i = 1; i<M+1; i++){
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j<5; j++){
                sharks[i][j] = Integer.parseInt(st.nextToken());
            }
        }

//        r,c,s,d,z
//        d is direction, UDRL
//        r>R means dead or caught

        List<Integer> caught = new ArrayList<>();
        int[][] grid = new int[R+1][C+1];

        for (int i =0; i<C+1;i++){
            for (int j =0;j<R+1;j++){
                if (grid[j][i] != 0){
                    caught.add(grid[j][i]);
                    sharks[grid[j][i]][0] = R+1;
                    grid[j][i] = 0;
                }



            }

            for (int j = 0; j<M; j++){
                if (sharks[j][0] > R){
                    continue;
                }
                int[] pos = move(R,C,sharks[j][0], sharks[j][1], sharks[j][2], sharks[j][3]);
                if (grid)
            }

        }




    }
}
