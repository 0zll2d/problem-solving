import java.io.*;
import java.util.*;

public class Main {

    static int N, M;
    static int[][] miro;
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        miro = new int[N][M];

        for(int i = 0; i < N; i++) {
            String s = br.readLine();

            for(int j = 0; j < M; j++) {
                miro[i][j] = s.charAt(j) - '0';
            }
        }

        System.out.println(bfs());

    }

    static int bfs() {
        Deque<int[]> q = new ArrayDeque<>();

        q.offer(new int[]{0, 0});

        while(!q.isEmpty()) {
            int[] now = q.poll();
            int x = now[0];
            int y = now[1];

            if(x == N - 1 && y == M - 1) {
                break;
            }

            for(int i = 0; i < 4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];

                if(!isOutOfBounds(nx, ny) && miro[nx][ny] == 1) {
                    q.offer(new int[]{nx, ny});
                    miro[nx][ny] += miro[x][y];
                }
            }

        }

        return miro[N - 1][M - 1];
    }

    static boolean isOutOfBounds(int x, int y) {
        return (x < 0 || x >= N || y < 0 || y >= M);
    }

}
