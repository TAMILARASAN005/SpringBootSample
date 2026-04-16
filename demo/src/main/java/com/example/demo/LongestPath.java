package com.example.demo;

import java.util.*;

public class LongestPath {

    // 8 DIRECTIONS (INCLUDING DIAGONALS)
    static final int[] dr = {-1, 1, 0, 0, -1, -1, 1, 1};
    static final int[] dc = {0, 0, -1, 1, -1, 1, -1, 1};

    static int maxCost = Integer.MIN_VALUE;
    static List<Character> longestPath = new ArrayList<>();

    public static void dfs(int[][] grid, char[][] labels,
                           int r, int c, int er, int ec,
                           boolean[][] visited,
                           int cost,
                           List<Character> path) {

        int n = grid.length, m = grid[0].length;

        visited[r][c] = true;
        path.add(labels[r][c]);

        // ✅ Destination reached
        if (r == er && c == ec) {

            // 🔹 Print current path
            System.out.print("Path: ");
            for (int i = 0; i < path.size(); i++) {
                System.out.print(path.get(i));
                if (i != path.size() - 1) System.out.print(" -> ");
            }
            System.out.println(" | Cost = " + cost);

            // 🔥 Track LONGEST PATH
            if (cost > maxCost) {
                maxCost = cost;
                longestPath = new ArrayList<>(path);
            }

        } else {

            for (int i = 0; i < 8; i++) { // 🔥 changed from 4 → 8

                int nr = r + dr[i];
                int nc = c + dc[i];

                if (nr >= 0 && nc >= 0 && nr < n && nc < m && !visited[nr][nc]) {

                    int moveCost = grid[nr][nc];

                    // 🔥 Optional: extra cost for diagonal
                    if (i >= 4) {
                        moveCost += 1;
                    }

                    dfs(grid, labels, nr, nc, er, ec,
                            visited, cost + moveCost, path);
                }
            }
        }

        // 🔙 BACKTRACK
        visited[r][c] = false;
        path.remove(path.size() - 1);
    }

    public static void findAllPaths(int[][] grid, char[][] labels,
                                    int sr, int sc, int er, int ec) {

        int n = grid.length, m = grid[0].length;

        boolean[][] visited = new boolean[n][m];
        List<Character> path = new ArrayList<>();

        dfs(grid, labels, sr, sc, er, ec,
                visited, grid[sr][sc], path);

        // 🔥 Print longest path
        System.out.println("\n===== LONGEST PATH =====");
        System.out.println("Longest Cost = " + maxCost);

        System.out.print("Path: ");
        for (int i = 0; i < longestPath.size(); i++) {
            System.out.print(longestPath.get(i));
            if (i != longestPath.size() - 1) System.out.print(" -> ");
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

        Map<Character, int[]> map = new HashMap<>();

        for (int i = 0; i < labels.length; i++) {
            for (int j = 0; j < labels[0].length; j++) {
                map.put(labels[i][j], new int[]{i, j});
            }
        }

        System.out.print("Enter source: ");
        char start = sc.next().charAt(0);

        System.out.print("Enter destination: ");
        char end = sc.next().charAt(0);

        if (!map.containsKey(start) || !map.containsKey(end)) {
            System.out.println("Invalid input!");
            return;
        }

        if (start == end) {
            System.out.println("Source and destination cannot be the same!");
            return;
        }

        int[] s = map.get(start);
        int[] e = map.get(end);

        findAllPaths(grid, labels, s[0], s[1], e[0], e[1]);
    }
}