class Solution {
    public int rob(int[] nums) {
        int i=0;
        int n=nums.length;
        int prev1=0;
        int prev2=0;
        int take,notake;
        for(i=0;i<n;i++){
            take=nums[i]+prev2;
            notake=prev1;
            int curr=Math.max(take,notake);
            prev2=prev1;
            prev1=curr;;
        }
        return prev1;
    }
}