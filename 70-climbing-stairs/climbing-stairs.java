class Solution {
    public int climbStairs(int n) {
        int first=1;
        int second=2;
        int i=0,curr;
        if(n==1) return 1;
        for(i=3;i<=n;i++){
            curr=first+second;
            first=second;
            second=curr;
        }
        return second;
    }
}