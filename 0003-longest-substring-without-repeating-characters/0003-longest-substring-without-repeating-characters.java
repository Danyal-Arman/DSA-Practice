class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int left = 0;
        int maxLength = 0;

        for(int right = 0; right < s.length(); right++){
            char chr = s.charAt(right);

            map.put(chr, map.getOrDefault(chr, 0) + 1);

            while(map.get(chr) > 1){
              char chl = s.charAt(left);
              map.put(chl, map.get(chl) - 1);
              left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}