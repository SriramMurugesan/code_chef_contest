# cook your dish here
T = int(input())
for _ in range(T):
    N = int(input())
    A = list(map(int,input().split()))
    xor_v=0
    for i in A:
        xor_v^=i
    

    print(2*xor_v)
