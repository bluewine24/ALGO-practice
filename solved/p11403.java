package solved;//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
import java.io.*;
import java.util.*;


public class p11403 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[][] mat = new int[N][N];
        for (int r = 0; r<N; r++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            for (int c = 0; c<N; c++) {
                mat[r][c] = Integer.parseInt(st.nextToken());
            }
        }


        for (int r = 0; r<N; r++) {
            for (int c = 0; c<N; c++) {
                for (int q = 0; q<N; q++) {
                    if (mat[c][r] == 1 && mat[r][q] == 1) {
                        mat[c][q] = 1;
                    }
                }
            }
        }

        for (int r = 0; r<N; r++) {
            for (int c = 0; c<N; c++) {
                System.out.print(mat[r][c]+" ");
            }
            System.out.println();
        }
    }
}
