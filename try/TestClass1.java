import java.util.*;

public class TestClass1 {

    public static void main(String[] args) {

        int n = Integer.parseInt(args[0]);
        int m = Integer.parseInt(args[1]);

        // Parse grid
        String gridStr = args[2]
                .replace("[[", "")
                .replace("]]", "");

        String[] rows = gridStr.split("\\],\\s*\\[");

        String[][] grid = new String[n][m];

        for (int i = 0; i < n; i++) {
            String row = rows[i]
                    .replace("[", "")
                    .replace("]", "")
                    .replace("\"", "")
                    .replace("'", "")
                    .trim();

            String[] values = row.split("\\s*,\\s*");

            for (int j = 0; j < m; j++) {
                grid[i][j] = values[j].trim();
            }
        }

        // Parse clues
        String cluesStr = args[3]
                .replace("[[", "")
                .replace("]]", "");

        String[] clueRows = cluesStr.split("\\],\\s*\\[");

        int[][] clues = new int[clueRows.length][5];

        for (int i = 0; i < clueRows.length; i++) {

            String row = clueRows[i]
                    .replace("[", "")
                    .replace("]", "")
                    .trim();

            String[] values = row.split("\\s*,\\s*");

            for (int j = 0; j < 5; j++) {
                clues[i][j] = Integer.parseInt(values[j].trim());
            }
        }

        // Parse word
        String word = args.length > 4 ? args[4].trim() : "";

        word = word.replace("\"", "");
        word = word.replace("'", "");

        Solution s = new Solution();

        System.out.print(s.solve(n, m, grid, clues, word));
    }
}

class Solution {

    int n, m;
    String[][] grid;
    int[][] clues;
    String word;
    boolean[][] visited;
    int best;

    int[] dr = { 1, -1, 0, 0 };
    int[] dc = { 0, 0, 1, -1 };

    void dfs(int r, int c, int index, int cost) {

        if (cost >= best) {
            return;
        }

        visited[r][c] = true;

        int time = index + 1;
        int newCost = cost;

        for (int[] clue : clues) {
            if (clue.length >= 5 &&
                    clue[0] == time &&
                    r + 1 >= clue[1] && r + 1 <= clue[3] &&
                    c + 1 >= clue[2] && c + 1 <= clue[4]) {

                newCost++;
            }
        }

        if (newCost < best) {

            if (index == word.length() - 1) {
                best = newCost;
            } else {

                for (int d = 0; d < 4; d++) {

                    int nr = r + dr[d];
                    int nc = c + dc[d];

                    if (nr >= 0 && nr < n &&
                            nc >= 0 && nc < m &&
                            !visited[nr][nc] &&
                            grid[nr][nc] != null &&
                            grid[nr][nc].length() > 0 &&
                            grid[nr][nc].charAt(0) == word.charAt(index + 1)) {

                        dfs(nr, nc, index + 1, newCost);
                    }
                }
            }
        }

        visited[r][c] = false;
    }

    public String solve(int n, int m, String[][] grid,
            int[][] clues, String word) {

        this.n = n;
        this.m = m;
        this.grid = grid;
        this.clues = clues;

        if (word == null) {
            return "Impossible";
        }

        word = word.trim();
        word = word.replace("\"", "");
        word = word.replace("'", "");

        this.word = word;

        if (word.length() == 0 || word.length() > n * m) {
            return "Impossible";
        }

        visited = new boolean[n][m];
        best = Integer.MAX_VALUE;

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {

                if (grid[r][c] != null &&
                        grid[r][c].length() > 0 &&
                        grid[r][c].charAt(0) == word.charAt(0)) {

                    dfs(r, c, 0, 0);
                }
            }
        }

        if (best == Integer.MAX_VALUE) {
            return "Impossible";
        }

        if (best == 0) {
            return "All clues are correct";
        }

        return String.valueOf(best);
    }
}
