package GraphAlgorithms;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/**
 * 
 * CountingRooms
 * 
 * Question: 
 * You are given a map of a building, 
 * and your task is to count the number of its rooms. 
 * The size of the map is n \times m squares, and 
 * each square is either floor or wall. 
 * You can walk left, right, up, and down through 
 * the floor squares.
 * 
 * Input:
 * The first input line has two integers n and m: 
 * the height and width of the map.
 * Then there are n lines of m characters 
 * describing the map. Each character is 
 * either . (floor) or # (wall).
 * 
 * Constraints:
 * 1 <= n,m <= 1000
 * 
 */
public class CountingRooms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int m = sc.nextInt();

        char[][] buildingMap = new char[n][m];
        for (int i=0; i<n; i++) {
            String input = sc.next();

            int j = 0;
            for (char ch: input.toCharArray()) {
                buildingMap[i][j++] = ch;
            }
        }

        System.out.println(countRooms(n, m, buildingMap));
        sc.close();
    }

    /**
     * To count the no. of rooms
     * 
     * @param n             Total rows
     * @param m             Total cols
     * @param buildingMap   Given matrix
     * @return              No. of rooms
     */
    public static int countRooms(
        int n, int m, char[][] buildingMap
    ) {
        boolean[][] vis = new boolean[n][m];
        int rooms = 0;
        
        for (int i=0; i<n; i++) {
            for (int j=0; j<m; j++) {
                if (!vis[i][j] && buildingMap[i][j] == '.') {
                    // dfs(i, j, n, m, buildingMap, vis);
                    bfs(i, j, n, m, buildingMap, vis);
                    rooms++;
                }
            }
        }
        return rooms;
    }

    /**
     * Regular bfs implementation
     * 
     * @param r             Current row
     * @param c             Current col
     * @param n             Total rows
     * @param m             Total cols
     * @param buildingMap   Given matrix
     * @param vis           visited matrix
     */
    private static void bfs(
        int r, int c, int n, int m, 
        char[][] buildingMap, boolean[][] vis
    ) {
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{r, c});
        vis[r][c] = true;

        int[][] DIRS = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
        };

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            for (int[] d: DIRS) {
                int nr = cur[0] + d[0];
                int nc = cur[1] + d[1];

                if (
                    nr < 0 || nr >= n || 
                    nc < 0 || nc >= m || 
                    vis[nr][nc] || 
                    buildingMap[nr][nc] == '#'
                )
                    continue;

                vis[nr][nc] = true;
                q.offer(new int[]{nr, nc});
            }
        }
    }

    /**
     * Regular dfs implementation
     * Not Used because for the test cases like (n, m) = (1000, 1000)
     * the recursive call stack goes beyond the limit and results
     * in StackOverflow. (limit ~5000 to 10,000)
     * 
     * @param r             Current row
     * @param c             Current col
     * @param n             Total rows
     * @param m             Total cols
     * @param buildingMap   Given matrix
     * @param vis           visited matrix
     */
    private static void dfs(
        int r, int c, int n, int m, 
        char[][] buildingMap, boolean[][] vis
    ) {
        vis[r][c] = true;

        int[][] DIRS = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
        };

        for (int[] d: DIRS) {
            int nr = r + d[0];
            int nc = c + d[1];

            if (
                nr < 0 || nr >= n || 
                nc < 0 || nc >= m || 
                vis[nr][nc] || 
                buildingMap[nr][nc] == '#'
            )
                continue;

            dfs(nr, nc, n, m, buildingMap, vis);
        }
    }
}
