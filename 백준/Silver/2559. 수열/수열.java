import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        int[] arr = new int[N + 1];
        int[] sum = new int[N + 1]; // 누적합

        for(int i = 1; i <= N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            sum[i] = sum[i - 1] + arr[i];
        }

        int answer = sum[K];     // EdgeCase: arr[i]는 -100까지 음수 가능하므로 합이 음수인 경우 고려해 0이 아닌 가장 작은 값으로 설정 or sum[K]까지 합으로 설정

        for(int i = 1; i <= N - K + 1;  i++) {
            int num = sum[i + K - 1] - sum[i - 1];
            answer = Math.max(answer, num);
        }

        System.out.println(answer);

    }
}
