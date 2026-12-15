package GraphAlgorithms;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

/**
 * 
 * Question:
 * There are n pupils in Uolevi's class, and m friendships between them. 
 * Your task is to divide the pupils into two teams in such a way that 
 * no two pupils in a team are friends. 
 * You can freely choose the sizes of the teams.
 * 
 * Input:
 * The first input line has two integers n and m: 
 * the number of pupils and friendships. 
 * The pupils are numbered 1,2,...,n.
 * 
 * Then, there are m lines describing the friendships. 
 * Each line has two integers a and b: pupils a and b are friends.
 * 
 * Every friendship is between two different pupils. 
 * You can assume that there is at most one friendship between any two pupils.
 * 
 * Output:
 * Print an example of how to build the teams. 
 * For each pupil, print "1" or "2" depending on to which team the pupil 
 * will be assigned. You can print any valid team.
 * 
 * If there are no solutions, print "IMPOSSIBLE".
 * 
 * Constraints:
 * 1 <= n <= 10^5
 * 1 <= m <= 2 * 10^5
 * 1 <= a,b <= n
 * 
 * 
 * BuildingTeams
 */
public class BuildingTeams {
    public static void main(String[] args) throws IOException {
        BufferedReader br = 
        new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        List<List<Integer>> adj = new ArrayList<>();
        for (int i=0; i<n; i++)
            adj.add(new ArrayList<>());

        for (int i=0; i<m; i++) {
            st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken()) -1;
            int v = Integer.parseInt(st.nextToken()) -1;

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] set = new int[n];
        Arrays.fill(set, -1);

        /**
         * Queue<Integer> as LinkedList causes TLE for large inputs,
         * because of the higher number of times the object creation,
         * boxing (int -> Integer) and garbage collection running to 
         * clean it up.
         * object allocation and garbage collection add up—especially 
         * on strict CSES time limits for Java
         */
        int[] queue = new int[n];

        for (int curNode=0; curNode<n; curNode++) {
            if (set[curNode] != -1) continue;

            int head = 0, tail = 0;
            queue[tail++] = curNode;
            set[curNode] = 0;

            while (head < tail) {
                int node = queue[head++];

                for (int adjNode: adj.get(node)) {
                    if (set[adjNode] == -1) {
                        queue[tail++] = adjNode;
                        set[adjNode] = 1 - set[node];
                    }
                    else if (set[adjNode] == set[node]) {
                        System.out.println("IMPOSSIBLE");
                        return;
                    }
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int s: set) {
            sb.append(s +1).append(' ');
        }
        System.out.println(sb.toString());
    }
}
