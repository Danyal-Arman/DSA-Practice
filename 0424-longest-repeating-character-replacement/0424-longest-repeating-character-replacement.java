class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        int left = 0;
        int maxLength = 0;
        int validWindow = 0;
        int maxFreq = 0;
        
        for(int right = 0; right < s.length(); right++){
            char chr = s.charAt(right);
            map.put(chr, map.getOrDefault(chr, 0) + 1);
            maxFreq = Math.max(maxFreq, map.get(chr));
            validWindow = (right - left + 1) - maxFreq;

            while(validWindow > k){
                char chl = s.charAt(left);
                map.put(chl, map.get(chl) - 1);
                left++;
                validWindow = (right - left + 1) - maxFreq;
            }
          maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}