class Solution {
    public boolean validPalindrome(String s) {
        char[] arr=s.toCharArray();
        int left=0;
        int right=s.length()-1;
        while(left<right){
            if(arr[left]==arr[right]){
                left++;
                right--;
            }
            else{
                int i=left+1;
                int j=right;
                while(i<j && arr[i]==arr[j]){
                    i++;
                    j--;
                }
                if(i>=j) return true;
                 i=left;
                 j=right-1;
                while(i<j && arr[i]==arr[j]){
                    i++;
                    j--;
                }
                if(i>=j) return true;
                return false;
            }
        }
        return true;
    }
}