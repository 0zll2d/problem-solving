import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        int[] x = new int[N];

        for(int i = 0; i < N; i++) {
            x[i] = Integer.parseInt(br.readLine());
        }

        Arrays.sort(x);

        // 파라메트릭 서치: 인접한 공유기 사이 최소 거리의 최댓값 구하기
        int left = 1;
        int right = x[N - 1] - x[0];

        while(left  <= right) {
            int mid = left + (right - left) / 2;

            if(getRouterCount(N, x, mid) >= C) {  // 거리가 mid 이상일 때 설치할 수 있는 공유기의 개수
                left = mid + 1;
            } else {
                right = mid - 1;
            }

        }

        System.out.println(left - 1);   // '최대' 거리 이기 때문에 UPPER BOUND 로 구함 따라서 최대 거리는 left - 1 값

    }

    static int getRouterCount(int N, int[] x, int distance) {
        int result = 1; // 설치할 수 있는 공유기 개수
        int xi = x[0];   // 이전 공유기 설치 좌표값

        for(int i = 1; i < N; i++) {
            if(xi + distance <= x[i]) {
                xi = x[i];
                result++;
            }
        }

        return result;
    }

}
