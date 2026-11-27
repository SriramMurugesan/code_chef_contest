MOD=998244353
t = int(input())
for _ in range(t):
    n,g = map(int,input().split())
    a = list(map(int,input().split()))
    
    tap = 1
    tap_pos = True
    comp=1
    for i in range(n-2):
        if a[i+2]-a[i] < g:
            tap_pos=False
            break
    if not tap_pos:
        print(0)
        continue
    for i in range(1,n):
        if a[i]-a[i-1]>=g:
            comp+=1
    tap=pow(2,comp,MOD)
    print(tap)
        
    
