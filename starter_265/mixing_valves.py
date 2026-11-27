import sys

input_data = sys.stdin.read().split()

if input_data:
    T = int(input_data[0])
    idx = 1

    for _ in range(T):
        n = int(input_data[idx])
        idx += 1
        S = input_data[idx:idx + n]
        idx += n

        L = [0] * (n + 1)
        R = [0] * (n + 1)
        possible = True

        for i in range(1, n + 1):
            s = S[i - 1]
            first = -1
            last = -1
            cnt = 0
            for j in range(n):
                if s[j] == '1':
                    if first == -1:
                        first = j + 1
                    last = j + 1
                    cnt += 1
            if cnt == 0 or first > i or last < i or (last - first + 1) != cnt:
                possible = False
                break
            L[i] = first
            R[i] = last

        if not possible:
            print("NO")
            continue

        orig_L = list(L)
        orig_R = list(R)
        order = []

        # Stack for divide-and-conquer: (l, r, visited_flag, chosen_k)
        stack = [(1, n, False, -1)]
        valid = True

        while stack:
            l, r, visited, k = stack.pop()
            if l == r:
                continue
            if visited:
                order.append(k)
                continue

            pref_max = [0] * (r - l + 2)
            cur = 0
            for j in range(l, r + 1):
                cur = max(cur, R[j])
                pref_max[j - l + 1] = cur

            suff_min = [10**9] * (r - l + 2)
            cur = 10**9
            for j in range(r, l - 1, -1):
                cur = min(cur, L[j])
                suff_min[j - l] = cur

            chosen_k = -1
            for cand in range(l, r):
                if L[cand] == L[cand + 1] and R[cand] == R[cand + 1]:
                    if (cand == l or pref_max[cand - l] <= cand) and (cand + 1 == r or suff_min[cand + 1 - l + 1] >= cand + 1):
                        chosen_k = cand
                        break

            if chosen_k == -1:
                valid = False
                break

            R[chosen_k] = chosen_k
            L[chosen_k + 1] = chosen_k + 1

            stack.append((l, r, True, chosen_k))
            stack.append((chosen_k + 1, r, False, -1))
            stack.append((l, chosen_k, False, -1))

        if not valid:
            print("NO")
            continue

        # Simulation verification
        cur_L = list(range(n + 1))
        cur_R = list(range(n + 1))
        for v in order:
            nl = min(cur_L[v], cur_L[v + 1])
            nr = max(cur_R[v], cur_R[v + 1])
            cur_L[v] = cur_L[v + 1] = nl
            cur_R[v] = cur_R[v + 1] = nr

        for i in range(1, n + 1):
            if cur_L[i] != orig_L[i] or cur_R[i] != orig_R[i]:
                valid = False
                break

        if valid:
            print("YES")
            print(*(order))
        else:
            print("NO")
