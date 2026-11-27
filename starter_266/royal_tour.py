from itertools import permutations

T = int(input())

for _ in range(T):
    N, M = map(int, input().split())
    r, c = map(int, input().split())

    corners = [(1, 1), (1, M), (N, 1), (N, M)]

    ans = float('inf')

    for order in permutations(corners):
        moves = max(abs(r - order[0][0]), abs(c - order[0][1]))

        for i in range(3):
            moves += max(
                abs(order[i][0] - order[i + 1][0]),
                abs(order[i][1] - order[i + 1][1])
            )

        ans = min(ans, moves)

    print(ans)