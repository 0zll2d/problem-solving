import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] T = new int[N];
        int minTime = Integer.MAX_VALUE;

        for(int i = 0; i < N; i++) {
            T[i] = Integer.parseInt(br.readLine());
            minTime = Math.min(minTime, T[i]);
        }

        // 파라메트릭 서치: 입국심사를 전체 마치는 최소 시간 = lower_bound
        long left = 1;
        long right = (long) minTime * M;    // EdgeCase(Overflow): int 자료형 2개를 곱하기 때문에 곱셈의 결과가 int로 오버플로우 주의
        while(left <= right) {
            long mid = left + (right - left) / 2;

            // 입국심사대 별 해당 시간(mid) 안에 받을 수 있는 인원의 합 구하기
            long sum = 0;

            for(int i = 0; i < N; i++) {
                sum += mid / T[i];
            }

            if(sum < M) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        System.out.println(left);

    }

}
