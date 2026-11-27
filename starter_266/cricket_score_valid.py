# cook your dish here
N = int(input())

prev_r = 0
prev_w = 0
valid = True

for _ in range(N):
    r, w = map(int, input().split())

    if r < prev_r or w < prev_w or w > 10 or prev_w == 10:
        valid = False

    prev_r = r
    prev_w = w

if valid:
    print("YES")
else:
    print("NO")