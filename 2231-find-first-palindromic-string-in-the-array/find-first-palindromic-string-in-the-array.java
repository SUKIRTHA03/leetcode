class Solution {
    public String firstPalindrome(String[] words) {
        int n=words.length;
        int i=0;
        int left;
        int right;
        boolean isPalindrome=true;
        for(i=0;i<n;i++){
            left=0;
            right=words[i].length()-1;
            isPalindrome=true;
            while(left<=right){
                if(words[i].charAt(left)!=words[i].charAt(right)){
                    isPalindrome=false;
                    break;
                }
                left++;
                right--;
            }
            if(isPalindrome==true) return words[i];
        }
        return "";
    }
}