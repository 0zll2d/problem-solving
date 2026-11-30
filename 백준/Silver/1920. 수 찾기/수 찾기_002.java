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

        Arrays.sort(arr);   // 정렬

        int M = Integer.parseInt(br.readLine());
        st = new StringTokenizer(br.readLine());

        for(int i = 0; i < M; i++) {
            int target = Integer.parseInt(st.nextToken());

            // 이분탐색: O(logN)
            int left = 0;
            int right = N - 1;
            boolean existed = false;

            while(left <= right) {
                int mid = left + (right - left) / 2;

                if(arr[mid] == target) {
                    existed = true;
                    break;
                } else if(arr[mid] < target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            System.out.println(existed ? 1 : 0);
        }

    }
}
