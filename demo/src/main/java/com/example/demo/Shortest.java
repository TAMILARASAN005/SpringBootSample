package com.example.demo;

import java.util.*;

class Node {
    int row, col, cost;

    Node(int r, int c, int cost) {
        this.row = r;
        this.col = c;
        this.cost = cost;
    }
}

public class Shortest {

    // 8 DIRECTIONS (4 + DIAGONALS)
    static final int[] dr = {-1, 1, 0, 0, -1, -1, 1, 1};
    static final int[] dc = {0, 0, -1, 1, -1, 1, -1, 1};

    public static void dijkstra(int[][] grid, char[][] labels,
                                int sr, int sc, int er, int ec) {

        int n = grid.length, m = grid[0].length;

        int[][] dist = new int[n][m];
        for (int[] row : dist)
            Arrays.fill(row, Integer.MAX_VALUE);

        int[][] parentR = new int[n][m];
        int[][] parentC = new int[n][m];

        for (int i = 0; i < n; i++) {
            Arrays.fill(parentR[i], -1);
            Arrays.fill(parentC[i], -1);
        }

        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> a.cost - b.cost);

        // Start position
        dist[sr][sc] = grid[sr][sc];
        pq.add(new Node(sr, sc, grid[sr][sc]));

        while (!pq.isEmpty()) {
            Node cur = pq.poll();

            // If reached destination
            if (cur.row == er && cur.col == ec)
                break;

            for (int i = 0; i < 8; i++) {

                int nr = cur.row + dr[i];
                int nc = cur.col + dc[i];

                // Boundary check
                if (nr < 0 || nc < 0 || nr >= n || nc >= m)
                    continue;

                int moveCost = grid[nr][nc];

                // Extra cost for diagonal (optional)
                if (i >= 4) {
                    moveCost += 1; // you can change this if needed
                }

                int newCost = cur.cost + moveCost;

                if (newCost > dist[nr][nc]) {
                    dist[nr][nc] = newCost;
                    parentR[nr][nc] = cur.row;
                    parentC[nr][nc] = cur.col;
                    pq.add(new Node(nr, nc, newCost));
                }
            }
        }

        // Reconstruct path
        List<Character> path = new ArrayList<>();

        int r = er, c = ec;
        while (r != -1 && c != -1) {
            path.add(labels[r][c]);
            int pr = parentR[r][c];
            int pc = parentC[r][c];
            r = pr;
            c = pc;
        }

        Collections.reverse(path);

        System.out.println("\nShortest Cost = " + dist[er][ec]);

        System.out.print("Path: ");
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i != path.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char[][] labels = {
                {'A','P','O','N'},
                {'Q','B','X','R'},
                {'H','Y','C','Z'},
                {'G','F','E','D'}
        };

        int[][] grid = {
                {2,3,9,1},
                {2,10,1,4},
                {6,1,2,9},
                {5,4,5,1}
        };



        // Map letters to coordinates
        Map<Character, int[]> map = new HashMap<>();

        for (int i = 0; i < labels.length; i++) {
            for (int j = 0; j < labels[0].length; j++) {
                map.put(labels[i][j], new int[]{i, j});
            }
        }

        // Input
        System.out.print("Enter source: ");
        char start = sc.next().charAt(0);

        System.out.print("Enter destination: ");
        char end = sc.next().charAt(0);

        if (!map.containsKey(start) || !map.containsKey(end)) {
            System.out.println("Invalid input!");
            return;
        }

        int[] s = map.get(start);
        int[] e = map.get(end);

        dijkstra(grid, labels, s[0], s[1], e[0], e[1]);
    }
}