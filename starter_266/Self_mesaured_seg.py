MOD = 998244353

T = int(input())

for _ in range(T):
    N = int(input())
    A = list(map(int, input().split()))

    # Nearest greater-or-equal element on the left
    left = [-1] * N
    stack = []

    for i in range(N):
        while stack and A[stack[-1]] < A[i]:
            stack.pop()

        if stack:
            left[i] = stack[-1]

        stack.append(i)

    # Nearest strictly greater element on the right
    right = [N] * N
    stack = []

    for i in range(N - 1, -1, -1):
        while stack and A[stack[-1]] <= A[i]:
            stack.pop()

        if stack:
            right[i] = stack[-1]

        stack.append(i)

    # transitions[end] contains starting prefixes
    transitions = [[] for _ in range(N + 1)]

    for i in range(N):
        length = A[i]

        # Valid starting positions
        L = max(left[i] + 1, i - length + 1)

        for start in range(L, i + 1):
            end = start + length

            if end > right[i]:
                break

            if end <= N:
                transitions[end].append(start)

    # DP
    dp = [0] * (N + 1)
    dp[0] = 1

    for end in range(1, N + 1):
        for start in transitions[end]:
            dp[end] += dp[start]
            dp[end] %= MOD

    print(dp[N])