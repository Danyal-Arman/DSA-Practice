class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(int i = 0; i < strs.length; i++){
            String str = strs[i];
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String vs = Arrays.toString(chars);

            if(!map.containsKey(vs)){
                map.put(vs, new ArrayList<>());
                map.get(vs).add(str);
            }else{
                map.get(vs).add(str);
            }
        }
        return new ArrayList<>(map.values());
    }
}