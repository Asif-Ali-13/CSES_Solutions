package GraphAlgorithms;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/***
 * 
 * Question: 
 * You are given a map of a labyrinth, 
 * and your task is to find a path from start to end. 
 * You can walk left, right, up and down.
 * 
 * Input:
 * The first input line has two integers n and m: 
 * the height and width of the map.
 * Then there are n lines of m characters describing the labyrinth.
 * Each character is . (floor), # (wall), A (start), or B (end).
 * There is exactly one A and one B in the input.
 * 
 * Output:
 * First print "YES", if there is a path, and "NO" otherwise.
 * If there is a path, print the length of the shortest such path 
 * and its description as a string consisting of characters 
 * L (left), R (right), U (up), and D (down). 
 * You can print any valid solution.
 * 
 * Constraints:
 * 1 <= n, m <= 1000
 * 
 * 
 * Labyrinth
 */
public class Labyrinth {
    private static  final char[] DIRS = {
        'L', 'R', 'U', 'D'
    };

    private static final int[][] DEL = {
        {0, -1}, {0, 1}, {-1, 0}, {1, 0}
    };

    public static void main(String[] args) throws IOException {
        BufferedReader br = 
        new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        char[][] grid = new char[n][m];
        int sr = -1, sc = -1;
        int er = -1, ec = -1;

        for (int i=0; i<n; i++) {
            String line = br.readLine();

            for (int j=0; j<m; j++) {
                char ch = line.charAt(j);
                grid[i][j] = ch;

                if (ch == 'A') {
                    sr = i;
                    sc = j;
                }
                else if (ch == 'B') {
                    er = i;
                    ec = j;
                }
            }
        }

        boolean[][] vis = new boolean[n][m];
        char[][] move = new char[n][m];
        
        int[] queue = new int[n * m];
        int head = 0, tail = 0;

        queue[tail++] = sr * m + sc;
        vis[sr][sc] = true;

        boolean found = false;
        while (head < tail) {
            
            int cur = queue[head++];
            int row = cur / m;
            int col = cur % m;

            if (er == row && ec == col) {
                found = true;
                break;
            }

            for (int i=0; i<DEL.length; i++) {
                int nr = row + DEL[i][0];
                int nc = col + DEL[i][1];

                if (
                    nr < 0 || nr >= n || 
                    nc < 0 || nc >= m || 
                    vis[nr][nc] || 
                    grid[nr][nc] == '#'
                )
                    continue;

                vis[nr][nc] = true;
                move[nr][nc] = DIRS[i];
                queue[tail++] = nr * m + nc;
            }
        }

        if (!found) {
            System.out.println("NO");
            return;
        }

        StringBuilder path = new StringBuilder();
        int cr = er, cc = ec;

        while (cr != sr || cc != sc) {
            char mDIR = move[cr][cc];
            path.append(mDIR);

            if (mDIR == 'L') cc += 1;
            else if (mDIR == 'R') cc -= 1;
            else if (mDIR == 'U') cr += 1;
            else if (mDIR == 'D') cr -= 1;
        }
        path.reverse();

        System.out.println("YES");
        System.out.println(path.length());
        System.out.println(path.toString());
    }
}
