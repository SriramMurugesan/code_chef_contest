# cook your dish here
T= int(input())
for _ in range(T):
    s = list(input())
    l = 0
    r = len(s)-1
    palin=True
    while l <= r:
        if s[l] == "." and s[r] == ".":
            s[l] = s[r] = "a"
        if s[l]==s[r]:
            l,r=l+1,r-1
            continue
        if s[l]==".":
            s[l]=s[r]
            l,r=l+1,r-1

        elif s[r]==".":
            s[r]=s[l]
            l,r=l+1,r-1
        else:
            print(-1)
            palin=False
            break
    if palin:
        print("".join(s))
            
            
        
