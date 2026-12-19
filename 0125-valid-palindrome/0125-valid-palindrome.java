class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while(left < right){

          while(left < right && !Character.isLetterOrDigit(s.charAt(left) )){
            left++;
            // continue;
          } 
          while(left < right && !Character.isLetterOrDigit(s.charAt(right))){
            right--;
            // continue;
          }
          if(Character.toLowerCase(s.charAt(left)) == Character.toLowerCase(s.charAt(right))){
            right--;
            left++;
          }else{
            return false;
          }
        }
        return true;
    }
}