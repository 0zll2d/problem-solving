import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[N];

        for(int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(arr);

        int start = 0;
        int end = N - 1;

        int value = Integer.MAX_VALUE;  // 두 용액을 혼합한 값
        int sol1 = 0;
        int sol2 = 0;

        while(start < end) {    // 두 용액이기 때문에 start와 end가 같은 경우는 나올 수 없음

            // 두 용액의 절댓값 합이 value 보다 작은 지 확인
            int sum = arr[start] + arr[end];
            int dist = Math.abs(sum);

            if(value > dist) {
                value = dist;
                sol1 = arr[start];
                sol2 = arr[end];
            }

            if(sum < 0) {   // 두 용액의 합이 0보다 작으면, 양수로 이동해야 0에 더 가까워지므로 start 이동
                start++;
            } else {
                end--;
            }
        }

        System.out.println(sol1 + " " + sol2);
    }

}
