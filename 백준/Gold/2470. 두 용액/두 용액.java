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
        int[] answer = new int[2];

        while(start < end) {    // 두 용액이기 때문에 start와 end가 같은 경우는 나올 수 없음
            // 두 용액의 절댓값 합이 value 보다 작은 지 확인
            int sum = Math.abs(arr[start] + arr[end]);

            if(value > sum) {
                value = sum;
                answer = new int[]{arr[start], arr[end]};
            }

            // start와 end 다음 값으로 옮기기
            if(Math.abs(arr[start] + arr[end - 1]) >= Math.abs(arr[start + 1] + arr[end])) {
                start++;
            } else {
                end--;
            }
        }

        System.out.println(answer[0] + " " + answer[1]);
    }

}