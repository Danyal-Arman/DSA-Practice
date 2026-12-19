class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left =  0;
        int maxLength = 0;
        Map<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            char chr = s.charAt(i);
            map.put(chr, map.getOrDefault(chr, 0) + 1);

            while(map.get(chr) > 1){
                char chl = s.charAt(left);
                map.put(chl, map.get(chl) - 1);
                left++;
            }
        maxLength = Math.max(maxLength, i - left + 1);
        }
        return maxLength;
    }
}