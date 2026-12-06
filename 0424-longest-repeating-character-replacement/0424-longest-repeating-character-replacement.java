class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int maxFreq = 0;
        int maxLength = 0;
        int validWindow = 0;
        Map<Character, Integer> map = new HashMap<>();

        for(int right = 0; right<s.length(); right++){
            char chr = s.charAt(right);
            int windowLength = right - left + 1;
            map.put(chr, map.getOrDefault(chr, 0) + 1);
            maxFreq = Math.max(maxFreq, map.get(chr));
            validWindow = windowLength - maxFreq;

            if(validWindow > k){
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