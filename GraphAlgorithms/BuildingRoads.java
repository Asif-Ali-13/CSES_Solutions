package GraphAlgorithms;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

/***
 * 
 * Question: 
 * Byteland has n cities, and m roads between them. 
 * The goal is to construct new roads so that 
 * there is a route between any two cities.
 * 
 * Input:
 * The first input line has two integers n and m: 
 * the number of cities and roads. 
 * The cities are numbered 1,2,...,n.
 * 
 * After that, there are m lines describing the roads. 
 * Each line has two integers a and b: 
 * there is a road between those cities.
 * 
 * A road always connects two different cities, 
 * and there is at most one road between any two cities.
 * 
 * Output:
 * First print an integer k: the number of required roads.
 * Then, print k lines that describe the new roads. 
 * You can print any valid solution.
 * 
 * Constraints:
 * 1 <= n <= 10^5
 * 1 <= m <= 2 * 10^5
 * 1 <= a, b <= n
 * 
 * 
 * BuildingRoads
 */
public class BuildingRoads {
    
    static class DisjointSet {
        int[] parent;
        int[] size;

        DisjointSet(int n) {
            this.parent = new int[n];
            this.size = new int[n];

            for (int i=0; i<n; i++) {
                this.parent[i] = i;
                this.size[i] = 1;
            }
        }

        public int findParent(int node) {
            if (parent[node] == node) 
                return node;
            return parent[node] = findParent(parent[node]);
        }

        public void union(int u, int v) {
            int pu = findParent(u);
            int pv = findParent(v);

            if (pu == pv) return;
            else if (size[pu] > size[pv]) {
                size[pu] += size[pv];
                parent[pv] = pu;
            }
            else {
                size[pv] += size[pu];
                parent[pu] = pv;
            }
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = 
        new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        DisjointSet ds = new DisjointSet(n);

        for (int i=0; i<m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken()) -1;
            int v = Integer.parseInt(st.nextToken()) -1;

            ds.union(u, v);
        }

        ArrayList<Integer> components = new ArrayList<>();
        for (int node=0; node<n; node++) {
            if (ds.findParent(node) == node)
                components.add(node +1);
        }

        System.out.println(components.size() -1);    
        for (int i=1; i<components.size(); i++) {
            int u = components.get(i -1);
            int v = components.get(i);
            System.out.println(u + " " + v);
        }
    }
}
