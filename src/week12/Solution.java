import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

class Cell {
    public int r, c;
    public Cell(int i, int j) {
        r = i;
        c = j;
    }
}

public class Solution {

    static int[][] grid;
    static boolean[][] visited;
    static int N, M;
    
    
    static int count_connected(int row, int col) {
        int cnt = 0;
       
        int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};
        
        Queue<Cell> queue = new LinkedList<>();
        queue.add(new Cell(row, col));
        visited[row][col] = true;
        
        while (!queue.isEmpty()) {
            Cell curr = queue.poll();
            cnt++;
            
            for (int k = 0; k < 8; k++) {
                int nr = curr.r + dr[k];
                int nc = curr.c + dc[k];
                
                if (nr >= 0 && nr < N && nc >= 0 && nc < M 
                    && grid[nr][nc] == 1 && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    queue.add(new Cell(nr, nc));
                }
            }
        }
        
        return cnt;
    }
    
    public static void main(String[] args) {
        // Test case mẫu: ma trận 4x4, kết quả đúng sẽ in ra 5
        String testCase = "4 4\n" +
                          "1 1 0 0\n" +
                          "0 1 1 0\n" +
                          "0 0 1 0\n" +
                          "1 0 0 0\n";

        // Đổi testCase thành System.in khi nộp lên HackerRank
        Scanner scanner = new Scanner(testCase);
        
        N = scanner.nextInt();
        M = scanner.nextInt();
        grid = new int[N][M];
        visited = new boolean[N][M];
        for (int i = 0; i < N; ++i) {
            for (int j = 0; j < M; ++j) {
                grid[i][j] = scanner.nextInt();
                visited[i][j] = false;
            }
        }
        int max = 0;
        for (int i = 0; i < N; ++i) {
            for (int j = 0; j < M; ++j) {
                if (grid[i][j] == 0 || visited[i][j]) continue;       
                int cnt = count_connected(i, j);
                if (max < cnt) max = cnt;
            }
        }
        
        System.out.println(max); 
    }
}