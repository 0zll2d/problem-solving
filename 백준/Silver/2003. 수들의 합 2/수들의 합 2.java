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

        // 투포인터의 누적합 [start, end)
        int start = 0;
        int end = 0;
        int sum = 0;
        int answer = 0;

        while(end <= N) {
            if(sum <= M) {
                if(end == N) {  // EdgeCase: ArrayIndexOutOfBoundsException 발생하지 않는 이유, 이 조건문이 없으면 A[N] 값을 더하게 됨.
                    break;
                }
                sum += A[end++];
            } else {
                sum -= A[start++];
            }

            if(sum == M) {
                answer++;
            }

        }

        System.out.println(answer);

    }
}
