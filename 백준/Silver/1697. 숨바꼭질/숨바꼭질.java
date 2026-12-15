import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        if(N >= K) {    // 시간 단축 키: N이 K보다 크거나 같으면 N에서 K로 이동할 수 있는 방법은 X-1 밖에 없으므로 (N - K)가 정답
            System.out.println(N - K);
            return;
        }

        Deque<Integer> q = new ArrayDeque<>();
        int[] dp = new int[2 * K + 1];  // 배열의 크기는 K 크기보다 2배 이상 크게 잡음

        Arrays.fill(dp, -1);

        q.offer(K);
        dp[K] = 0;

        while(!q.isEmpty()) {
            int x = q.poll();

            if(x == N) {
                break;
            }

            if(x % 2 == 0 && dp[x / 2] == -1) {
                q.offer(x / 2);
                dp[x / 2] = dp[x] + 1;
            }

            if(x > 0 && dp[x - 1] == -1) {
                q.offer(x - 1);
                dp[x - 1] = dp[x] + 1;
            }

            if(x < dp.length - 1 && dp[x + 1] == -1) {
                q.offer(x + 1);
                dp[x + 1] = dp[x] + 1;
            }
        }

        System.out.println(dp[N]);

    }
}
