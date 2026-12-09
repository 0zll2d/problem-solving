import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        int[] arr = new int[N];

        for(int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int start = 0;
        int end = 0;
        int sum = arr[0];
        int answer = N + 1; // 부분합이 S 이상을 만족하는 수열의 최소 길이

        while(end < N) {
            int dist = end - start + 1;

            if(sum >= S && answer > dist) {
                answer = dist;
            }

            if(sum < S) {
                if (end == N - 1) {  // 해당 조건문이 없으면 ArrayIndexOutOfBoundsException 남. arr[N]이 될 수 있기 때문에 break 필요!
                    break;
                }
                sum += arr[++end];
            } else {    // sum >= S면 길이를 더 짧게 이동 시킴 = 가장 짧은 길이를 구해야 하기 때문
                sum -= arr[start++];
            }
        }

        System.out.println(answer == N + 1 ? 0  : answer);

    }
}
