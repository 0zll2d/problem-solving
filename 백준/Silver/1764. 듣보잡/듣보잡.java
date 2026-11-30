import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        Map<String, Integer> notHeardNSeen = new HashMap<>();

        for(int i = 0; i < N; i++) {
            String name = br.readLine();
            notHeardNSeen.put(name, notHeardNSeen.getOrDefault(name, 0) + 1);
        }

        for(int i = 0; i < M; i++) {
            String name = br.readLine();
            notHeardNSeen.put(name, notHeardNSeen.getOrDefault(name, 0) + 1);
        }

        List<String> answer = new ArrayList<>();

        for(String name : notHeardNSeen.keySet()) {
            if(notHeardNSeen.get(name) > 1) {
                answer.add(name);
            }
        }

        System.out.println(answer.size());

        Collections.sort(answer);

        for(int i = 0; i < answer.size(); i++) {
            System.out.println(answer.get(i));
        }

    }
}
