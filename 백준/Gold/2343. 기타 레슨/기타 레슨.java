import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        int[] classes = new int[N];
        int maxClass = 0;
        int sum = 0;

        for(int i = 0; i < N; i++) {
            classes[i] = Integer.parseInt(st.nextToken());
            maxClass = Math.max(maxClass, classes[i]);
            sum += classes[i];
        }

        // 파라매트릭 서치: 블루레이 1개 길이
        int left = maxClass;
        int right = sum;

        while(left <= right) {
            int mid = left + (right - left) / 2;

            if(getBlueRayCount(classes, mid) > M) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        System.out.println(left);

    }

    static int getBlueRayCount(int[] classes, int time) {
        int cnt = 1;
        int sum = 0;

        for(int cls : classes) {
            if(sum + cls <= time) {
                sum += cls;
            } else {
                sum = cls;
                cnt++;
            }
        }

        return cnt;
    }
}
