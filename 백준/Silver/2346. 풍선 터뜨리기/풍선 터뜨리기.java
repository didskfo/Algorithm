import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        Deque<int[]> que = new ArrayDeque<>();

        for (int i = 1; i <= n; i++) {
            int a = Integer.parseInt(st.nextToken());
            que.add(new int[]{i, a});
        }

        StringBuilder sb = new StringBuilder();
        
        while (!que.isEmpty()) {
            int[] arr = que.pollFirst();
            sb.append(arr[0]).append(" ");

            if (que.isEmpty()) break;

            int cnt = arr[1];
            if (cnt > 0) {
                for (int j = 0; j < cnt-1; j++) {
                    que.add(que.pollFirst());
                }
            } else {
                for (int j = 0; j < -cnt; j++) {
                    que.addFirst(que.pollLast());
                }
            }
        }

        System.out.println(sb);
    }
}
