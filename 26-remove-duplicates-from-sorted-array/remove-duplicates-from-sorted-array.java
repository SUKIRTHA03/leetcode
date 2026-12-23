class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        int i,j=1;
        for(i=0;i<n;i++){
            if(nums[i]!=nums[j-1]){
                nums[j]=nums[i];
                j++;
            }
        }
        return j;
    }
}
