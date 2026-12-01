T = int(input())

for _ in range(T):
    N, M = map(int, input().split())

    grid = [['.' for _ in range(M)] for _ in range(N)]

    rows = list(range(N))
    cols = list(range(M))

    while rows and cols:

        if len(rows) == 1 and len(cols) == 1:
            grid[rows[0]][cols[0]] = 'R'
            rows.pop()
            cols.pop()
            break

        if len(rows) > len(cols):
            # Place 2 rooks vertically
            r1 = rows.pop()
            r2 = rows.pop()
            c = cols.pop()

            grid[r1][c] = 'R'
            grid[r2][c] = 'R'

        else:
            # Place 2 rooks horizontally
            r = rows.pop()
            c1 = cols.pop()
            c2 = cols.pop()

            grid[r][c1] = 'R'
            grid[r][c2] = 'R'

    K = sum(row.count('R') for row in grid)

    print(K)

    for row in grid:
        print(''.join(row))