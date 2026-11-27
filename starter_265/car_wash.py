
t = int(input())

for _ in range(t):
    n, m, k = map(int, input().split())

    pairs = []

    for _ in range(k):
        x, y = map(int, input().split())
        pairs.append((x, y))

    # Sort by car number, then station number
    pairs.sort()

    tails = []

    for x, y in pairs:

        # Manual binary search (bisect_right)
        left = 0
        right = len(tails)

        while left < right:
            mid = (left + right) // 2

            if tails[mid] <= y:
                left = mid + 1
            else:
                right = mid

        pos = left

        # Update the LIS array
        if pos == len(tails):
            tails.append(y)
        else:
            tails[pos] = y

    # Calculate final answer
    ans = n + m - 1 + len(tails)

    print(ans)
