class Solution {
    public boolean isPalindrome(String s) {
        int n=s.length();
        char ch1,ch2;
        int left=0;
        int right=n-1;
        while(left<right){
            ch1=Character.toLowerCase(s.charAt(left));
            ch2=Character.toLowerCase(s.charAt(right));
            if(!(Character.isLetterOrDigit(s.charAt(left)))){
                left++;
            }
            else if(!(Character.isLetterOrDigit(s.charAt(right)))){
                right--;
            }
            else{
                if(ch1!=ch2){
                    return false;
                }
                left++;
            right--;
            }
        }            
            return true;

    }
}