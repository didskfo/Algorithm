import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int k;
    static int cnt = 0;
    static int answer = -1;
    static int[] temp;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        int[] arr = new int[n];
        temp = new int[n];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        merge_sort(arr, 0, n-1);
        System.out.println(answer);
    }

    static void merge_sort(int[] arr, int p, int r) {
        if (p >= r) return;

        int q = (p+r)/2;
        merge_sort(arr, p, q);
        merge_sort(arr, q+1, r);

        merge(arr, p, q, r);
    }

    static void merge(int[] arr, int p, int q, int r) {
        int i = p;
        int j = q+1;
        int t = p;

        while (i <= q && j <= r) {
            if (arr[i] <= arr[j]) {
                temp[t++] = arr[i++];
            } else {
                temp[t++] = arr[j++];
            }
        }

        while (i <= q) {
            temp[t++] = arr[i++];
        }
        while (j <= r) {
            temp[t++] = arr[j++];
        }

        for (int a = p; a <= r; a++) {
            arr[a] = temp[a];
            cnt++;
            if (cnt == k) answer = arr[a];
        }
    }
}
