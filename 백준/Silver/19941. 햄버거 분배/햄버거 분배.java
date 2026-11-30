import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException{
        // 첫째줄 입력값 처리
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        // 둘째줄 입력값 처리
        String input = br.readLine();
        int totalLength = input.length();
        char[] table = new char[totalLength];
        int[] visited = new int[totalLength];

        for(int i = 0;i<totalLength;i++) {
            char now = input.charAt(i);
            table[i] = now;
        }

        // 풀이
        int answer = 0;
        
        for(int i = 0;i<totalLength;i++) {
            if(table[i] == 'P') {
                int start = i-K;
                int end = i+K+1;
                if(start < 0) start = 0;
                if(end > totalLength) end = totalLength;
                for(int j = start;j<end;j++) {
                    if(table[j] == 'H' && visited[j] == 0) {
                        visited[j] = 1;
                        answer++;
                        break;
                    }
                }
            }
        }
        
        System.out.println(answer);
    }
}