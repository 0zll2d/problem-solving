import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());

        int[] A = new int[N];

        for(int i = 0; i < N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }

        // 투포인터의 누적합 [start, end]
        int start = 0;
        int end = 0;
        int sum = A[0];
        int answer = 0;

        while(end < N) {
            if(sum <= M) {
                if(sum == M) {
                    answer++;
                }
                if(end == N - 1) {
                    break;
                }
                sum += A[++end];
            } else {
                sum -= A[start++];
            }

        }

        System.out.println(answer);

    }
}
