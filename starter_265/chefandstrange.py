import sys

input_data = sys.stdin.read().split()

if input_data:
    n = int(input_data[0])
    m = int(input_data[1])
    p = int(input_data[2])

    row_mods = {}
    idx = 3
    for _ in range(p):
        r = int(input_data[idx])
        c = int(input_data[idx + 1])
        idx += 2
        if r not in row_mods:
            row_mods[r] = {}
        row_mods[r][c] = row_mods[r].get(c, 0) + 1

    if m == 1:
        for _ in range(n):
            print(0)
    else:
        for i in range(1, n + 1):
            if i not in row_mods:
                print(m - 1)
                continue

            mods = row_mods[i]
            valid = True
            for c, cnt in mods.items():
                if c < m and cnt - mods.get(c + 1, 0) > 1:
                    valid = False
                    break

            if not valid:
                print(-1)
            else:
                cnt_m = mods.get(m, 0)
                cnt_1 = mods.get(1, 0)
                print((m + cnt_m) - (1 + cnt_1))
