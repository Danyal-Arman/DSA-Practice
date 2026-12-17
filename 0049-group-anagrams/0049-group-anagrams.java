class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        
        for(int i = 0; i < strs.length; i++){
            String str = strs[i];

           char[] arr = str.toCharArray();
           Arrays.sort(arr);
           String sorted = Arrays.toString(arr);


           if(!map.containsKey(sorted)){
              map.put(sorted, new ArrayList<>());
              map.get(sorted).add(str);
           }else{
            map.get(sorted).add(str);
           }
        }
        return new ArrayList<>(map.values());
    }
}