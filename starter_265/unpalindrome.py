t = int(input())

for _ in range(t):
    n = int(input())
    a = list(map(int, input().split()))

    l, r = 0, n - 1

    while l < r and a[l] == a[r]:
        l += 1
        r -= 1

    if l >= r:
        print("NO")
    else:
        x = 1

        while x == a[l] or x == a[r]:
            x += 1

        print("YES", x)