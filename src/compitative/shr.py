nums=list(map(int,input().split()))
res=0
for i range(32):
    s=sum((n>>i)&1 for n in nums)
    if s%3:res |=1<<i
if res>=2**31:res-=2**32
print res