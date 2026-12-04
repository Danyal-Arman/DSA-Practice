class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while(left < right){
            char chl = s.charAt(left);
            char chr = s.charAt(right);
            if(!Character.isLetterOrDigit(chl)){
                left++;
                continue;
            }

            if (!Character.isLetterOrDigit(chr)) {
                 right--;
                 continue;
            }
            char vl = Character.toLowerCase(chl);
            char vr = Character.toLowerCase(chr);

            if(vl != vr){
                return false;
            }
            left++;
            right--;
        }
        return true;
        
    }
}