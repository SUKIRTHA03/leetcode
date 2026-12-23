class Solution {
    public int[] sortedSquares(int[] nums) {
        int n=nums.length;
        int i;
        int[] temp = new int[n];
        for(i=0;i<n;i++){
            temp[i]=nums[i]*nums[i];
        }
        Arrays.sort(temp);
        return temp;
    }
}