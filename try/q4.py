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
    print(cube)
    start = tuple(map(int, input().split()))
    target = tuple(map(int, input().split()))

    print(shortest_path(cube, start, target, s))


if __name__ == "__main__":
    main()
