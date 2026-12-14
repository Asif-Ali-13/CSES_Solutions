package GraphAlgorithms;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

/**
 * 
 * Question: 
 * Syrjälä's network has n computers and m connections. 
 * Your task is to find out if Uolevi can send a message to Maija, 
 * and if it is possible, what is the minimum 
 * number of computers on such a route.
 * 
 * Input:
 * The first input line has two integers n and m: 
 * the number of computers and connections. The computers are 
 * numbered 1,2, ...,n. Uolevi's computer is 1 and Maija's computer is n.
 * 
 * Then, there are m lines describing the connections. 
 * Each line has two integers a and b: 
 * there is a connection between those computers.
 * 
 * Every connection is between two different computers, 
 * and there is at most one connection between any two computers.
 * 
 * Output: 
 * If it is possible to send a message, first print k: 
 * the minimum number of computers on a valid route. 
 * After this, print an example of such a route. 
 * You can print any valid solution.
 * If there are no routes, print "IMPOSSIBLE".
 * 
 * Constraints:
 * 2 <= n <= 10^5
 * 2 <= m <= 2 * 10^5
 * 1 <= a, b <= n
 * 
 * 
 * MessageRoute
 */
public class MessageRoute {
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = 
        new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i=0; i<n; i++)
            adj.add(new ArrayList<>());
        
        for (int i=0; i<m; i++) {
            st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken()) -1;
            int v = Integer.parseInt(st.nextToken()) -1;

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] parent  = new int[n];
        for (int i=0; i<n; i++) {
            parent[i] = i;
        }
        
        boolean[] vis = new boolean[n];
        vis[0] = true;

        Queue<Integer> q = new LinkedList<>();
        q.offer(0);

        boolean found = false;
        while (!q.isEmpty()) {
            int node = q.poll();

            for (int adjNode: adj.get(node)) {
                if (!vis[adjNode]) {
                    vis[adjNode] = true;
                    parent[adjNode] = node;

                    if (adjNode == n -1) {
                        found = true;
                        break;
                    }
                    q.offer(adjNode);
                }
            }
            if (found) break;
        }

        if (!found) {
            System.out.println("IMPOSSIBLE");
            return;
        }

        ArrayList<Integer> list = new ArrayList<>();
        int node = n -1;

        while (node != 0) {
            list.add(node +1);
            node = parent[node];
        }

        list.add(1);
        Collections.reverse(list);
        System.out.println(list.size());
        for (Integer l: list) {
            System.out.print(l + " ");
        }
    }
}
