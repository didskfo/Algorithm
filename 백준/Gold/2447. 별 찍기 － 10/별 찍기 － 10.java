import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    static char[][] graph;
    static int n;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        graph = new char[n][n];
        drawStar(0, 0, n, false);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sb.append(graph[i][j]);
            }
            sb.append("\n");
        }

        System.out.println(sb);
    }

    static void drawStar(int x, int y, int len, boolean check) {
        if (check) {
            for (int i = x; i < x+len; i++) {
                for (int j = y; j < y+len; j++) {
                    graph[i][j] = ' ';
                }
            }
            return;
        }

        if (len <= 1) {
            graph[x][y] = '*';
            return;
        }

        int size = len/3;
        int cnt = 0;

        for (int i = x; i < x+len; i+=size) {
            for (int j = y; j < y+len; j+=size) {
                cnt++;
                if (cnt == 5) drawStar(i, j, size, true);
                else drawStar(i, j, size, false);
            }
        }
    }
}
