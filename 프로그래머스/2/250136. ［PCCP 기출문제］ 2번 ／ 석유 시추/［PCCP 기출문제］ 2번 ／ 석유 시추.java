import java.io.*;
import java.util.*;

class Solution {
    static int sizeR;
    static int sizeC;
    static HashMap<Integer, Integer> hash = new HashMap<>();
    static int nowIdx = 2;
    static int[] dr = {0,1,0,-1};
    static int[] dc = {1,0,-1,0};
    static int[][] board;
    
    public int solution(int[][] land) {
        // bfs로 각 영역마다의 크기를 계산하여 HashMap에 저장
        // 시추관 위치를 하나씩 증가시키면서 최대값 계산
        board = land;
        
        sizeR = board.length;
        sizeC = board[0].length;
        
        
        for(int i = 0;i<sizeR;i++) {
            for(int j = 0;j<sizeC;j++) {
                if(board[i][j] == 1) {
                    bfs(i, j);
                    nowIdx++;
                }
            }
        }
        
        int answer = 0;
        
        for(int i = 0;i<sizeC;i++) {
            int total = 0;
            int[] visited = new int[nowIdx];
            for(int j = 0;j<sizeR;j++) {
                if(board[j][i] != 0) {
                    int nowNumber = board[j][i];
                    if(visited[nowNumber] == 1) continue;
                    visited[nowNumber] = 1;
                    total += hash.get(nowNumber);
                }
            }
            answer = Math.max(answer, total);
        }
        
        return answer;
    }
    
    public void bfs(int r, int c) {
        int count = 1;
        Deque<int[]> queue = new ArrayDeque<>();
        queue.addLast(new int[]{r, c});
        board[r][c] = nowIdx;
        while(!queue.isEmpty()) {
            int[] now = queue.pollFirst();
            for(int i = 0;i<4;i++) {
                int nextR = now[0] + dr[i];
                int nextC = now[1] + dc[i];
                if(nextR < 0 || nextC < 0 || nextR >= sizeR || nextC >= sizeC) continue;
                if(board[nextR][nextC] == 1) {
                    count++;
                    board[nextR][nextC] = nowIdx;
                    queue.addLast(new int[]{nextR, nextC});
                }
            }
        }
        
        hash.put(nowIdx, count);
    }
}