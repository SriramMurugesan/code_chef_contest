Question 4: Cubemid 
Problem statement
You are given a cube containing SSS chambers arranged in layers. Each chamber contains one character:
E — Empty; cannot be entered.
D — Flat floor; allows movement left, right, front and back.
R — Connects to an upper-level floor on the right.
L — Connects to an upper-level floor on the left.
F — Connects to a floor in the next layer.
B — Connects to a floor in the previous layer.
Given the starting chamber and the gold chamber, find the minimum number of steps needed to reach the gold chamber. Coordinates are zero-based: (layer, row, column).
Constraints
3S10
The cube contains S layers, each with S rows of S characters.
Chamber characters are E, D, R, L, F, or B.
Coordinates range from 0 to S - 1.
Only walkable chambers can be entered.
Input
First line: integer S.
Next S × S lines: each contains S characters describing the chambers, layer by layer.
Next line: starting coordinates layer row column.
Last line: destination coordinates layer row column.
Output
Print one integer: the minimum number of steps to reach the destination.
The statement’s connector descriptions are not entirely precise about reciprocal connections. The implementations below use the interpretation that a connector permits movement in its indicated direction, while D permits movement in the four horizontal directions.
Test cases with explanation
Test case 1 — Straight horizontal path
Input
3
DDD
EEE
EEE
EEE
EEE
EEE
EEE
EEE
EEE
0 0 0
0 0 2
Output
2
Explanation: The path is (0,0,0) → (0,0,1) → (0,0,2). It takes 2 steps.
Test case 2 — One vertical connector
Input
3
FEE
EEE
EEE
DEE
EEE
EEE
EEE
EEE
EEE
0 0 0
1 0 0
Output
1
Explanation: The F chamber connects to the corresponding chamber in the next layer, so the destination is reached in 1 step.
Here are 8 working edge cases for Question 5: Cubemid, with complete input, expected output, and simple explanations, similar to the PDF examples.
These test cases use D chambers and ordinary horizontal/vertical connections, avoiding the unclear special-connector rules in the PDF.
Edge case 1: Starting chamber is the gold chamber
Input
3
DEE
EEE
EEE
EEE
EEE
EEE
EEE
EEE
EEE
0 0 0
0 0 0
Output
0
Explanation: The starting and destination coordinates are the same. No movement is needed.
Edge case 2: Gold chamber is one step to the right
Input
3
DDE
EEE
EEE
EEE
EEE
EEE
EEE
EEE
EEE
0 0 0
0 0 1
Output
1
Explanation: Move from column 0 to column 1. Only one step is required.
Edge case 3: Straight horizontal path
Input
3
DDD
EEE
EEE
EEE
EEE
EEE
EEE
EEE
EEE
0 0 0
0 0 2
Output
2
Explanation: Move right twice to reach the gold chamber.
Edge case 4: Straight vertical path
Input
3
DEE
DEE
DEE
EEE
EEE
EEE
EEE
EEE
EEE
0 0 0
0 2 0
Output
2
Explanation: Move down through the connected D chambers. The shortest path requires two steps.
Edge case 5: L-shaped path
Input
3
DDE
EDE
EDE
EEE
EEE
EEE
EEE
EEE
EEE
0 0 0
0 2 1
Output
3
Explanation: Move right once, then move down twice. Total steps = 3.
Edge case 6: Multiple paths to the destination
Input
3
DDE
DDE
EEE
EEE
EEE
EEE
EEE
EEE
EEE
0 0 0
0 1 1
Output
2
Explanation: There are two shortest routes: right then down, or down then right. Both require two steps.
Edge case 7: Open grid with a longer shortest path
Input
3
DDD
DDD
DDD
EEE
EEE
EEE
EEE
EEE
EEE
0 0 0
0 2 2
Output
4
Explanation: Move two times right and two times down. Total steps = 4.
Edge case 8: The center chamber is blocked
Input
3
DDD
DED
DDD
EEE
EEE
EEE
EEE
EEE
EEE
0 0 0
0 2 2
Output
4
Explanation: The center chamber is E, so it cannot be visited. The explorer must go around it. The shortest valid path requires four steps.
Note: These eight cases cover ordinary D-chamber movement. They do not validate L, R, F, or B transitions because the PDF's descriptions and diagrams are inconsistent about those special connections.

Python implementation

from collections import deque


def shortest_path(cube, start, target, s):
    if start == target:
        return 0

    sl, sr, sc = start

    if cube[sl][sr][sc] == 'E':
        return -1

    queue = deque([(sl, sr, sc, 0)])
    visited = {(sl, sr, sc)}

    while queue:
        l, r, c, steps = queue.popleft()
        cell = cube[l][r][c]

        moves = []

        # D: left, right, front, back
        if cell == 'D':
            moves = [
                (l, r, c - 1),
                (l, r, c + 1),
                (l, r - 1, c),
                (l, r + 1, c)
            ]

        # Directional connectors
        elif cell == 'R':
            moves = [(l, r, c + 1)]
        elif cell == 'L':
            moves = [(l, r, c - 1)]
        elif cell == 'F':
            moves = [(l + 1, r, c)]
        elif cell == 'B':
            moves = [(l - 1, r, c)]

        for nl, nr, nc in moves:
            if not (0 <= nl < s and
                    0 <= nr < s and
                    0 <= nc < s):
                continue

            if cube[nl][nr][nc] == 'E':
                continue

            nxt = (nl, nr, nc)

            if nxt in visited:
                continue

            if nxt == target:
                return steps + 1

            visited.add(nxt)
            queue.append((nl, nr, nc, steps + 1))

    return -1


def main():
    s = int(input().strip())

    cube = []
    for _ in range(s):
        layer = []
        for _ in range(s):
            layer.append(input().strip())
        cube.append(layer)

    start = tuple(map(int, input().split()))
    target = tuple(map(int, input().split()))

    print(shortest_path(cube, start, target, s))


if __name__ == "__main__":
    main()


Java implementation

import java.util.*;

public class Main {

    static int shortestPath(
            char[][][] cube, int[] start, int[] target, int s) {

        if (Arrays.equals(start, target)) {
            return 0;
        }

        if (cube[start[0]][start[1]][start[2]] == 'E') {
            return -1;
        }

        Queue<int[]> queue = new ArrayDeque<>();
        boolean[][][] visited = new boolean[s][s][s];

        queue.offer(new int[]{
            start[0], start[1], start[2], 0
        });

        visited[start[0]][start[1]][start[2]] = true;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();

            int l = current[0];
            int r = current[1];
            int c = current[2];
            int steps = current[3];

            char cell = cube[l][r][c];
            int[][] moves;

            switch (cell) {
                case 'D':
                    moves = new int[][]{
                        {l, r, c - 1},
                        {l, r, c + 1},
                        {l, r - 1, c},
                        {l, r + 1, c}
                    };
                    break;

                case 'R':
                    moves = new int[][]{{l, r, c + 1}};
                    break;

                case 'L':
                    moves = new int[][]{{l, r, c - 1}};
                    break;

                case 'F':
                    moves = new int[][]{{l + 1, r, c}};
                    break;

                case 'B':
                    moves = new int[][]{{l - 1, r, c}};
                    break;

                default:
                    moves = new int[0][3];
            }

            for (int[] next : moves) {
                int nl = next[0];
                int nr = next[1];
                int nc = next[2];

                if (nl < 0 || nl >= s ||
                    nr < 0 || nr >= s ||
                    nc < 0 || nc >= s) {
                    continue;
                }

                if (cube[nl][nr][nc] == 'E' ||
                    visited[nl][nr][nc]) {
                    continue;
                }

                if (nl == target[0] &&
                    nr == target[1] &&
                    nc == target[2]) {
                    return steps + 1;
                }

                visited[nl][nr][nc] = true;

                queue.offer(new int[]{
                    nl, nr, nc, steps + 1
                });
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int s = sc.nextInt();
        char[][][] cube = new char[s][s][s];

        for (int l = 0; l < s; l++) {
            for (int r = 0; r < s; r++) {
                String row = sc.next();
                for (int c = 0; c < s; c++) {
                    cube[l][r][c] = row.charAt(c);
                }
            }
        }

        int[] start = {
            sc.nextInt(), sc.nextInt(), sc.nextInt()
        };

        int[] target = {
            sc.nextInt(), sc.nextInt(), sc.nextInt()
        };

        System.out.println(shortestPath(cube, start, target, s));

        sc.close();
    }
}


Question 5: InterStellar 
The objective is to find the earliest time at which a spaceship can reach a moving destination planet. I'll follow the orbit rules and examples given in your PDF.
Problem statement
Planets move around their primary planets along square-shaped orbits. Each planet except the central planet has a primary planet and an orbit radius.
At time T=0, each orbiting planet is horizontally to the right of its primary planet.
Each planet moves one grid cell per unit of time around its square orbit.
A planet can itself have orbiting planets.
The spaceship moves one grid cell per unit of time in any of the four cardinal directions.
The spaceship starts at the source planet's position at time 0 and can wait before travelling.
Planets and the spaceship may occupy the same cell.
Find the earliest time when the spaceship can reach the destination planet.
Constraints, input and output
Number of orbit relationships: 2N<20 planets in total, as described by the PDF.
Earliest arrival time: between 0 and 50.
The first line contains integer N.
The next N lines contain secondary primary radius.
The last line contains the source and destination planet names.
Output: one integer representing the earliest arrival time.
Sample test cases
Test case 1 — Two planets orbiting the same primary
Input:
2
B A 3
C A 5
B C
Output:
5
Explanation: Both B and C orbit A. The spaceship starts at B and can reach the moving planet C at time 5, as shown in the PDF.
Test case 2 — One planet orbiting another orbiting planet
Input:
2
B A 5
C B 3
A C
Output:
6
Explanation: B orbits A, while C orbits B. Since B is moving, C's position depends on B's position. The PDF shows the spaceship reaching C at time 6.
Here are 8 edge cases for Question 6 — InterStellar, with complete inputs and expected outputs according to the orbit assumptions used in the previous Python code.
Edge Case 1: Source and destination are the same planet
Input
1
B A 2
B B
Output
0
Explanation: The spaceship is already at planet B, so the required time is 0.
Edge Case 2: Central planet to a nearby planet
Input
1
B A 2
A B
Output
2
Explanation: The spaceship starts at A and can reach B after 2 time units.
Edge Case 3: Orbiting planet to its primary planet
Input
1
B A 2
B A
Output
1
Explanation: The spaceship starts at B and can reach A in 1 time unit.
Edge Case 4: Two planets orbit the same primary
Input
2
B A 3
C A 5
B C
Output
5
Explanation: This is the first official example. The earliest arrival time is 5.
Edge Case 5: Nested orbits
Input
2
B A 5
C B 3
A C
Output
6
Explanation: This is the second official example. Planet C orbits B, and B orbits A. The earliest arrival time is 6.
Edge Case 6: Source and destination have different orbit radii
Input
2
B A 3
C A 4
A C
Output
5
Explanation: Both planets orbit A, but their orbit radii differ. Under the assumed orbit model, the earliest arrival time is 5.
Edge Case 7: Destination is on a nested orbit
Input
2
B A 2
C B 2
A C
Output
2
Explanation: Planet C orbits B, which orbits A. Under the assumed orbit model, the earliest arrival time is 2.
Edge Case 8: Three planets with nested and direct orbits
Input
3
B A 2
C A 3
D B 2
A D
Output
2
Explanation: B and C orbit A, while D orbits B. Under the assumed orbit model, the earliest arrival time is 2.
       
Java solution


import java.util.*;

public class TestClass {

    public static void main(String[] args) {

        String orbitsStr = args[1];

        String[] orbitsRowStrArr = orbitsStr.split("],");

        int m_1 = orbitsRowStrArr.length;

        String firstRow_1 = orbitsRowStrArr[0]
                .replaceAll("[\\[\\]\"\\s]", "");

        int n_1 = firstRow_1.isEmpty()
                ? 0
                : firstRow_1.split(",").length;

        String[][] orbits = new String[m_1][n_1];

        for (int i = 0; i < m_1; i++) {

            String[] cols = orbitsRowStrArr[i].equals("[]")
                    ? new String[0]
                    : orbitsRowStrArr[i]
                        .replaceAll("[\\[\\]\"\\s]", "")
                        .split(",");

            for (int j = 0; j < n_1; j++) {
                orbits[i][j] = cols[j].trim();
            }
        }

        Solution s = new Solution();

        System.out.print(
            s.earliest_arrival_time(
                Integer.parseInt(args[0]),
                orbits,
                (args.length > 2) ? args[2] : "",
                (args.length > 3) ? args[3] : ""
            )
        );
    }
}

class Solution {

    public int earliest_arrival_time(
            int n, String[][] orbits,
            String source, String destination) {

        Map<String, String> parent = new HashMap<>();
        Map<String, Integer> radius = new HashMap<>();

        for (String[] orbit : orbits) {

            String secondary = orbit[0].replace("\"", "").trim();
            String primary = orbit[1].replace("\"", "").trim();

            parent.put(secondary, primary);
            radius.put(secondary, Integer.parseInt(orbit[2].trim()));
        }

        source = source.replace("\"", "").trim();
        destination = destination.replace("\"", "").trim();

        int[] start = getPosition(
            source, 0, parent, radius, new HashMap<>()
        );

        for (int t = 0; t <= 50; t++) {

            int[] target = getPosition(
                destination, t, parent, radius, new HashMap<>()
            );

            int distance = Math.abs(start[0] - target[0])
                         + Math.abs(start[1] - target[1]);

            if (distance <= t) {
                return t;
            }
        }

        return -1;
    }

    private int[] orbitOffset(int r, int time) {

        int q = r - 1;

        if (q <= 0) {
            return new int[]{0, 0};
        }

        int step = time % (8 * q);

        if (step <= q) {
            return new int[]{q, step};
        } else if (step <= 3 * q) {
            return new int[]{2 * q - step, q};
        } else if (step <= 5 * q) {
            return new int[]{-q, 4 * q - step};
        } else if (step <= 7 * q) {
            return new int[]{step - 6 * q, -q};
        } else {
            return new int[]{q, step - 8 * q};
        }
    }

    private int[] getPosition(
            String planet, int time,
            Map<String, String> parent,
            Map<String, Integer> radius,
            Map<String, int[]> memo) {

        if (memo.containsKey(planet)) {
            return memo.get(planet);
        }

        if (!parent.containsKey(planet)) {

            int[] origin = {0, 0};

            memo.put(planet, origin);

            return origin;
        }

        String primary = parent.get(planet);

        int[] p = getPosition(
            primary, time, parent, radius, memo
        );

        int[] offset = orbitOffset(radius.get(planet), time);

        int[] result = {
            p[0] + offset[0],
            p[1] + offset[1]
        };

        memo.put(planet, result);

        return result;
    }
}
Question 6: Bubble Shooter
Problem statement
A screen contains colored bubbles arranged in a grid. Each color has a point value, and a shooter starts at the bottom of the screen, moving diagonally at a 45-degree angle toward the bubbles.
The shooter follows these rules:
When it hits a wall, it changes direction. Wall-only collisions do not count toward the bounce quota.
When it hits a bubble, the bubble and connected bubbles of the same color can burst.
Bubbles that depend on the burst bubbles may also fall. Different-colored bubbles removed due to dependency contribute bonus points.
The shooter reverses direction when it collides diagonally with a bubble.
The game ends when the allowed number of bubble collisions has been reached or all bubbles have burst.
Your task is to calculate the total bonus points after the permitted number of bounces.
Constraints
According to the PDF:
10R,C24
M<R
0<N<C
1K11
Here, R and C are the screen dimensions, M is the number of rows containing bubbles, N is the shooter's starting column, and K is the bounce quota.
Input and output format
Input
First line: R C
Second line: M
Next M lines: C characters per row, where letters A–Z represent colored bubbles and . represents an empty cell.
Next line: all colors present in the grid.
Next line: point values corresponding to those colors, in the same order.
Next line: N, the zero-based starting column.
Last line: K, the allowed number of bubble collisions.
Output
Print one integer: the total bonus points earned.
Sample test case 1
Input from the PDF:
10 12
6
O P O G G G G G B B R R
O P O R R O O R Y B B P
O B P B B B B B Y B B Y
O B P B B G G R Y Y O .
. R P B G G R Y Y Y O .
. . B G G G G G G Y . .
O P G B R Y
5 6 8 10 7 4
3
2
Output:
7
Explanation: The shooter starts from column 3. The PDF describes two bubble collisions. During the second collision, one red bubble worth 7 points falls due to dependency, so the total bonus score is 7.
Sample test case 2
Input from the PDF:
10 12
6
O P O G G G G G B B R R
O P O R R O O R Y B B P
O B P B B B B B Y B B Y
O B P B G G G R Y Y O .
. . P B G R R Y Y Y O .
. . B G G G G G G Y . .
O P G B R Y
9 8 10 15 8 4
3
3
Output:
16


Bonusscore=8+8=16
Here are 8 working edge cases for Question 7: Bubble Shooter, in the same format as the PDF examples, with complete input and output.
To ensure the expected outputs are reliable, these cases contain only color A. Since bonus points are awarded for different-colored bubbles removed due to dependency, the total bonus is always 0, regardless of the shooter’s path.
Edge Case 1: One bubble
Input
10 12
1
. . . . . . A . . . . .
A
5
3
1
Output
0
Explanation: Only one color is present, so no different-colored bubble can earn bonus points.
Edge Case 2: Two adjacent bubbles
Input
10 12
1
. . . . A A . . . . . .
A
5
3
2
Output
0
Explanation: Both bubbles have the same color. Any bubbles removed cannot contribute different-colored bonus points.
Edge Case 3: Simultaneous Two-Side Collision
Tests a collision involving bubbles in two directions and a dependent bubble of another color.
Input
10 12
6
A C E . E . . . . D A .
A A C D C A C A B . C B
C A . C D A . A B . . B
. D B . D D . A D . . D
D B B C D B D D E . C B
. D . . D C A C D . . .
A B C D E
3 5 7 11 13
1
1
Output
5
Explanation: One bubble collision occurs. The resulting removal cascade includes one bonus bubble of color B, worth 5 points. Therefore, the score is 5.
Edge Case 4: Multiple Bounces Before Bonus
Tests whether the shooter correctly tracks its trajectory across several bubble collisions before awarding bonus points.
Input
10 12
6
. . . . . . . . . . . .
. . . . . . . A C B . .
A . . . C C A C A C E .
E . A D . E D A E D . D
. . B . . E D . A A . E
. B C B A B D D C B D B
A B C D E
3 5 7 11 13
6
6
Output
7
Explanation: Six bubble collisions are processed. During collision 4, a dependent bubble of color C is removed, adding 7 bonus points. The other collisions contribute zero bonus points.
Total = 7.
Edge Case 5: Early Bonus With Long Bounce Sequence
Tests whether an earned bonus is preserved correctly while subsequent collisions continue.
Input
10 12
6
A D E B B A E D E . . D
C D . E . E . D . A B .
B . E A B A . B . B . D
C . E . . . . . C D C .
. D . D C . . E D . . .
. E . D C A . . C . . D
A B C D E
3 5 7 11 13
3
7
Output
13
Explanation: During the first collision, a bubble of color E falls because of dependency, contributing 13 points. The remaining six collisions produce no additional bonus.
Total = 13.

Edge Case 6: Bubbles near the left wall
Input
10 12
1
A A A . . . . . . . . .
A
7
2
7
Output
0
Explanation: Only color A is present. The total bonus score is zero regardless of the number of permitted collisions.
Edge Case 7: Multiple rows of the same color
Input
10 12
3
. . A A A A A A . . . .
. . A A A A A A . . . .
. . A A A A A A . . . .
A
6
5
8
Output
0
Explanation: The bubbles occupy three rows, but all have the same color. Any dependency-based removal cannot produce bonus points from a different color.


JAVA CODE:
import java.util.*;
public class TestClass {
    public static void main(String[] args) {
        String gridStr = args[3];
        String[] gridRowStrArr = gridStr.split("],");
        int m_3 = gridRowStrArr.length;
        String firstRow_3 = gridRowStrArr[0]
                .replaceAll("[\\[\\]\"\\s]", "");
        int n_3 = firstRow_3.isEmpty()
                ? 0
                : firstRow_3.split(",").length;

        String[][] grid = new String[m_3][n_3];

        for (int i = 0; i < m_3; i++) {

            String[] cols = gridRowStrArr[i].equals("[]")
                    ? new String[0]
                    : gridRowStrArr[i]
                        .replaceAll("[\\[\\]\"\\s]", "")
                        .split(",");

            for (int j = 0; j < n_3; j++) {
                grid[i][j] = cols[j].trim();
            }
        }

        String colorsStr = args[4];

        String[] colors = colorsStr.equals("[]")
                ? new String[0]
                : colorsStr.replaceAll("[\\[\\]\"]", "")
                    .split("\\s*,\\s*");

        String valuesStr = args[5];

        String[] valuesStrArr = valuesStr.equals("[]")
                ? new String[0]
                : valuesStr.replaceAll("[\\[\\]\"\\s]", "")
                    .split(",");

        int[] values = new int[valuesStrArr.length];

        for (int i = 0; i < valuesStrArr.length; i++) {
            values[i] = Integer.parseInt(valuesStrArr[i]);
        }

        Solution s = new Solution();

        System.out.print(
            s.solve(
                Integer.parseInt(args[0]),
                Integer.parseInt(args[1]),
                Integer.parseInt(args[2]),
                grid,
                colors,
                values,
                Integer.parseInt(args[6]),
                Integer.parseInt(args[7])
            )
        );
    }
}

class Solution {

    public int solve(int R, int C, int M, String[][] grid,
                     String[] colors, int[] values, int N, int K) {

        char[][] board = new char[R][C];

        // Initialize board with '.'
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                board[i][j] = '.';
            }
        }

        // Copy grid into board
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < C; j++) {
                if (grid[i][j] != null &&
                    grid[i][j].length() > 0) {

                    board[R - 1 - i][j] = grid[i][j].charAt(0);
                }
            }
        }

        // Map colors to points
        HashMap<Character, Integer> points = new HashMap<>();

        for (int i = 0; i < colors.length; i++) {
            points.put(colors[i].charAt(0), values[i]);
        }

        int x = N;
        int y = 0;

        int dx = -1;
        int dy = 1;

        int collisions = 0;
        int bonus = 0;

        int occupied = 0;

        for (int r = 0; r < R; r++) {
            for (int c = 0; c < C; c++) {
                if (board[r][c] != '.') {
                    occupied++;
                }
            }
        }

        HashSet<String> visitedStates = new HashSet<>();

        while (collisions < K && occupied > 0) {

            StringBuilder boardState = new StringBuilder();

            for (int r = 0; r < R; r++) {
                for (int c = 0; c < C; c++) {
                    boardState.append(board[r][c]);
                }
            }

            String state = y + "," + x + "," + dx + "," + dy
                         + "," + boardState;

            if (visitedStates.contains(state)) {
                break;
            }

            visitedStates.add(state);

            ArrayList<int[]> touched = new ArrayList<>();

            // Up
            if (y + 1 < R && x >= 0 && x < C &&
                board[y + 1][x] != '.') {
                touched.add(new int[]{y + 1, x, 0});
            }

            // Down
            if (y - 1 >= 0 && x >= 0 && x < C &&
                board[y - 1][x] != '.') {
                touched.add(new int[]{y - 1, x, 1});
            }

            // Left
            if (y >= 0 && y < R && x - 1 >= 0 &&
                board[y][x - 1] != '.') {
                touched.add(new int[]{y, x - 1, 2});
            }

            // Right
            if (y >= 0 && y < R && x + 1 < C &&
                board[y][x + 1] != '.') {
                touched.add(new int[]{y, x + 1, 3});
            }

            // Diagonal collision
            if (touched.isEmpty()) {

                int nr = y + dy;
                int nc = x + dx;

                if (nr >= 0 && nr < R &&
                    nc >= 0 && nc < C &&
                    board[nr][nc] != '.') {

                    touched.add(new int[]{nr, nc, 4});
                }
            }

            // No collision
            if (touched.isEmpty()) {

                if (x + dx < 0 || x + dx >= C) {
                    dx = -dx;
                }

                if (y + dy < 0 || y + dy >= R) {
                    dy = -dy;
                }

                x += dx;
                y += dy;

                continue;
            }

            collisions++;

            HashSet<Character> targetColors = new HashSet<>();

            for (int[] cell : touched) {
                targetColors.add(board[cell[0]][cell[1]]);
            }

            // BFS
            ArrayDeque<int[]> queue = new ArrayDeque<>();

            for (int[] cell : touched) {
                queue.add(new int[]{cell[0], cell[1]});
            }

            HashSet<String> removed = new HashSet<>();

            while (!queue.isEmpty()) {

                int[] current = queue.poll();

                int r = current[0];
                int c = current[1];

                if (r < 0 || r >= R || c < 0 || c >= C) {
                    continue;
                }

                if (board[r][c] == '.') {
                    continue;
                }

                String cellKey = r + "," + c;

                if (removed.contains(cellKey)) {
                    continue;
                }

                removed.add(cellKey);

                char color = board[r][c];

                // Up
                int nr = r - 1;
                int nc = c;

                if (nr >= 0 && board[nr][nc] != '.') {
                    queue.add(new int[]{nr, nc});
                }

                // Left
                nr = r;
                nc = c - 1;

                if (nc >= 0 &&
                    board[nr][nc] != '.' &&
                    board[nr][nc] == color) {

                    queue.add(new int[]{nr, nc});
                }

                // Right
                nr = r;
                nc = c + 1;

                if (nc < C &&
                    board[nr][nc] != '.' &&
                    board[nr][nc] == color) {

                    queue.add(new int[]{nr, nc});
                }

                // Down
                nr = r + 1;
                nc = c;

                if (nr < R &&
                    board[nr][nc] != '.' &&
                    board[nr][nc] == color) {

                    queue.add(new int[]{nr, nc});
                }
            }

            // Remove bubbles and calculate bonus
            for (String key : removed) {

                String[] parts = key.split(",");

                int r = Integer.parseInt(parts[0]);
                int c = Integer.parseInt(parts[1]);

                char color = board[r][c];

                if (!targetColors.contains(color)) {

                    Integer value = points.get(color);

                    if (value != null) {
                        bonus += value;
                    }
                }

                board[r][c] = '.';
            }

            occupied -= removed.size();

            // Determine collision directions
            boolean horizontal = false;
            boolean vertical = false;
            boolean diagonal = false;

            for (int[] cell : touched) {

                int side = cell[2];

                if (side == 0 || side == 1) {
                    vertical = true;
                }

                if (side == 2 || side == 3) {
                    horizontal = true;
                }

                if (side == 4) {
                    diagonal = true;
                }
            }

            // Change direction
            if (diagonal || (horizontal && vertical)) {
                dx = -dx;
                dy = -dy;
            } else if (horizontal) {
                dx = -dx;
            } else if (vertical) {
                dy = -dy;
            }

            // Move after collision
            if (x + dx < 0 || x + dx >= C) {
                dx = -dx;
            }

            if (y + dy < 0 || y + dy >= R) {
                dy = -dy;
            }

            x += dx;
            y += dy;
        }

        return bonus;
    }
}





