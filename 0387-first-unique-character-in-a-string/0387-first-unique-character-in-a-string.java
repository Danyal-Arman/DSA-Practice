class Solution {
    public int firstUniqChar(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for(int i =0; i<s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for(int j = 0; j < s.length(); j++){
            char ch = s.charAt(j);
            if(map.get(ch) == 1){
                return j;
            }
        }
     return -1;
    }
}