class Solution {
    public int totalFruit(int[] fruits) {
        // code here
         Map<Integer, Integer> map = new HashMap<>();
         
         int maxLength = 0;
         int left = 0;
         
         for(int right = 0; right < fruits.length; right++){
             
            int chr = fruits[right];
             
             map.put(chr, map.getOrDefault(chr, 0) + 1);
             while(map.size() > 2){
             int chl = fruits[left];
                map.put(chl, map.get(chl) - 1);
                if(map.get(chl) == 0){
                    map.remove(chl);
                }
                left++;
             }
             maxLength = Math.max(maxLength, right - left + 1);
         }
         return maxLength;
    }
}