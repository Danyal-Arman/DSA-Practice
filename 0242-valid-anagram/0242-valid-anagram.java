class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> map = new HashMap<>();

        for(int i = 0; i<s.length(); i++){
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        for(int j = 0; j < t.length(); j++){
           char cht = t.charAt(j);

           if(!map.containsKey(cht)){
            return false;
           }
           map.put(cht, map.get(cht) - 1);
           if(map.get(cht) == 0){
            map.remove(cht);
           }
        }
        return map.isEmpty();
    }
}